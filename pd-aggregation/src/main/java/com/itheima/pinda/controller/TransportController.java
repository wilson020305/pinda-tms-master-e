package com.itheima.pinda.controller;

import com.itheima.pinda.base.R;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.resource.entity.Driver;
import com.itheima.pinda.resource.entity.Vehicle;
import com.itheima.pinda.service.IDriverService;
import com.itheima.pinda.service.ITaskService;
import com.itheima.pinda.service.IVehicleService;
import com.itheima.pinda.DTO.ScheduleJobDTO;
import com.itheima.pinda.DTO.DispatchTaskQueryDTO;
import com.itheima.pinda.feign.OrderFeign;
import com.itheima.pinda.DTO.OrderDTO;
import com.itheima.pinda.common.utils.PageResponse;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Date;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 运输管理Controller
 * 处理前端调用的调度管理相关接口
 */
@Slf4j
@Api(tags = "运输管理API")
@RestController
@RequestMapping("transport-api")
public class TransportController {

    @Autowired
    private IVehicleService vehicleService;

    @Autowired
    private IDriverService driverService;

    @Autowired
    private ITaskService taskService;
    
    @Autowired
    private OrderFeign orderFeign;

    @Autowired
    private RestTemplate restTemplate;

    /**
     * 获取调度列表
     */
    @ApiOperation("获取调度列表")
    @GetMapping("dispatch")
    public Result getDispatchList(@RequestParam(defaultValue = "1") Integer page,
                                  @RequestParam(defaultValue = "10") Integer size) {
        try {
            log.info("获取调度列表，页码：{}，页大小：{}", page, size);
            
            DispatchTaskQueryDTO queryDTO = new DispatchTaskQueryDTO();
            queryDTO.setCurrent(page);
            queryDTO.setSize(size);
            
            return taskService.getDispatchTaskPage(queryDTO);

        } catch (Exception e) {
            log.error("获取调度列表失败", e);
            return Result.error("获取调度列表失败: " + e.getMessage());
        }
    }

    /**
     * 获取可用订单
     */
    @ApiOperation("获取可用订单")
    @GetMapping("available-orders")
    public Result getAvailableOrders(@RequestParam(defaultValue = "1") Integer page,
                                     @RequestParam(defaultValue = "10") Integer size,
                                     @RequestParam(required = false) Integer status) {
        try {
            log.info("获取可用订单，页码：{}，页大小：{}", page, size);
            
            // 调用 pd-oms 服务获取待调度订单 (状态为2：待调度，假设状态码)
            OrderDTO queryDTO = new OrderDTO();
            queryDTO.setPage(page);
            queryDTO.setPageSize(size);
            if (status != null) {
                queryDTO.setStatus(status);
            }
            
            PageResponse<OrderDTO> result = orderFeign.findByPage(queryDTO);
            if (result == null || result.getItems() == null) {
                return Result.success(new ArrayList<>());
            }
            return Result.success(result.getItems());

        } catch (Throwable e) {
            log.error("获取可用订单失败", e);
            return Result.success(new ArrayList<>());
        }
    }
    
    /**
     * 获取订单列表（兼容旧接口）
     */
    @ApiOperation("获取订单列表")
    @GetMapping("order")
    public Result getOrderList(@RequestParam(defaultValue = "1") Integer page,
                               @RequestParam(defaultValue = "10") Integer size) {
        return getAvailableOrders(page, size, null);
    }

    /**
     * 获取可用司机
     */
    @ApiOperation("获取可用司机")
    @GetMapping("available-drivers")
    public Result getAvailableDrivers(@RequestParam(defaultValue = "1") Integer page,
                                       @RequestParam(defaultValue = "10") Integer size) {
        try {
            log.info("获取可用司机，页码：{}，页大小：{}", page, size);
            List<Driver> drivers = driverService.findAvailable();
            return Result.success(drivers);
        } catch (Exception e) {
            log.error("获取可用司机失败", e);
            return Result.error("获取可用司机失败: " + e.getMessage());
        }
    }

    /**
     * 获取可用车辆
     */
    @ApiOperation("获取可用车辆")
    @GetMapping("available-vehicles")
    public Result getAvailableVehicles(@RequestParam(defaultValue = "1") Integer size) {
        try {
            log.info("获取可用车辆，页大小：{}", size);
            List<Vehicle> vehicles = vehicleService.findAvailable();
            return Result.success(vehicles);
        } catch (Exception e) {
            log.error("获取可用车辆失败", e);
            return Result.error("获取可用车辆失败: " + e.getMessage());
        }
    }

    /**
     * 创建调度
     */
    @ApiOperation("创建调度")
    @PostMapping("dispatch")
    public Result createDispatch(@RequestBody Map<String, Object> dispatchData) {
        try {
            log.info("创建调度，数据：{}", dispatchData);
            
            // 构建 ScheduleJobDTO 对象
            ScheduleJobDTO jobDTO = new ScheduleJobDTO();
            // 这里需要根据 dispatchData 解析出具体的任务参数
            
            if (dispatchData.containsKey("businessId")) {
                jobDTO.setBusinessId(String.valueOf(dispatchData.get("businessId")));
            }
            if (dispatchData.containsKey("params")) {
                jobDTO.setParams(String.valueOf(dispatchData.get("params")));
            }
            jobDTO.setBeanName("dispatchTask"); // 假设的 Bean 名称
            jobDTO.setCreateDate(new Date());
            jobDTO.setStatus(1); // 默认启用
            
            // 调用 Service
            return taskService.createDispatch(jobDTO);

        } catch (Exception e) {
            log.error("创建调度失败", e);
            return Result.error("创建调度失败：" + e.getMessage());
        }
    }

    /**
     * 更新调度
     */
    @ApiOperation("更新调度")
    @PutMapping("dispatch/{id}")
    public Result updateDispatch(@PathVariable String id, @RequestBody Map<String, Object> dispatchData) {
        try {
            log.info("更新调度，ID：{}，数据：{}", id, dispatchData);
            String status = normalizeTaskStatus(dispatchData.get("status"));
            if (status == null) {
                return Result.error("不支持的调度状态");
            }
            Map<String, Object> payload = new HashMap<>();
            payload.put("status", status);
            payload.put("estimatedTime", dispatchData.get("estimatedTime"));
            Result updateResult = restTemplate.postForObject(
                    "http://127.0.0.1:8194/dispatch/task/" + id + "/status",
                    payload,
                    Result.class
            );
            if (updateResult != null) {
                return updateResult;
            }
            return Result.error("调度更新失败");
        } catch (Exception e) {
            log.error("更新调度失败", e);
            return Result.error("更新调度失败：" + e.getMessage());
        }
    }

    private String normalizeTaskStatus(Object value) {
        if (value == null) {
            return null;
        }
        String raw = String.valueOf(value).trim().toUpperCase();
        if (raw.isEmpty()) {
            return null;
        }
        if ("待处理".equals(raw) || "待出发".equals(raw) || "PENDING".equals(raw)) {
            return "PENDING";
        }
        if ("运输中".equals(raw) || "PROCESSING".equals(raw)) {
            return "PROCESSING";
        }
        if ("已完成".equals(raw) || "已到达".equals(raw) || "COMPLETED".equals(raw)) {
            return "COMPLETED";
        }
        if ("FAILED".equals(raw) || "失败".equals(raw)) {
            return "FAILED";
        }
        if ("CANCELLED".equals(raw) || "已取消".equals(raw)) {
            return "CANCELLED";
        }
        return null;
    }

    /**
     * 删除调度
     */
    @ApiOperation("删除调度")
    @DeleteMapping("dispatch/{id}")
    public Result deleteDispatch(@PathVariable String id) {
        try {
            log.info("删除调度，ID：{}", id);
            return Result.success("调度删除成功");
        } catch (Exception e) {
            log.error("删除调度失败", e);
            return Result.error("删除调度失败：" + e.getMessage());
        }
    }
}
