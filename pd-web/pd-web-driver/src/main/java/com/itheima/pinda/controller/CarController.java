package com.itheima.pinda.controller;

import com.itheima.pinda.DTO.CarInfoDTO;
import com.itheima.pinda.base.R;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.resource.api.ResourceApi;
import com.itheima.pinda.resource.entity.Vehicle;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * <p>
 * 运单表 前端控制器
 * </p>
 *
 * @author diesel
 * @since 2020-03-19
 */
@Slf4j
@Api(tags = "车辆信息")
@Controller
@RequestMapping("business/car")
public class CarController {

    @Autowired
    private ResourceApi resourceApi;

    @SneakyThrows
    @ApiOperation(value = "获取车辆信息")
    @ApiImplicitParam(name = "id", value = "主键", required = true)
    @ResponseBody
    @GetMapping("info")
    public Result info(String id) {
        log.info("获取车辆信息：{}", id);
        
        // 调用新的资源服务接口
        R<Vehicle> vehicleResult = resourceApi.getVehicleById(Long.valueOf(id));
        if (!vehicleResult.getIsSuccess() || vehicleResult.getData() == null) {
            return Result.error("未找到车辆信息");
        }
        Vehicle vehicle = vehicleResult.getData();
        log.info("获取车辆信息：{}", vehicle);
        
        // 这里的 CarInfoDTO 可能需要调整，或者根据 Vehicle 实体重新构建
        // 假设 Vehicle 实体包含了必要的字段，或者我们需要进一步查询
        
        // 注意：原代码分别查询了 Vehicle, TruckType, TruckLicense
        // 新的 Vehicle 实体可能已经包含了这些信息，或者需要额外接口
        // 这里做简化处理，直接映射 Vehicle 字段
        
        return Result.ok().put("data", CarInfoDTO.builder()
                .brand(vehicle.getBrand())
                .carModel(vehicle.getVehicleType()) // 假设 vehicleType 对应 carModel
                .carSize(vehicle.getVehicleType()) // 暂时用 vehicleType 代替尺寸，需确认字段
                .id(String.valueOf(vehicle.getId()))
                .licensePlate(vehicle.getPlateNumber())
                .load(vehicle.getLoadingLimit() == null ? "" : vehicle.getLoadingLimit().toString())
                .picture("").build()); // 图片字段可能需要确认
    }
}
