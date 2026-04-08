package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.DTO.DispatchTaskCreateDTO;
import com.itheima.pinda.DTO.DispatchTaskQueryDTO;
import com.itheima.pinda.entity.DispatchTask;
import com.itheima.pinda.enums.TaskStatus;
import com.itheima.pinda.service.DispatchService;
import com.itheima.pinda.vo.DispatchResultVO;
import com.itheima.pinda.vo.DispatchTaskDetailVO;
import com.itheima.pinda.vo.DispatchTaskVO;
import com.itheima.pinda.vo.DispatchStatisticsVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * 智能调度控制器
 *
 * @author itheima
 * @since 2025-01-14
 */
@Slf4j
@Api(tags = "智能调度管理")
@RestController
@RequestMapping("/dispatch")
@Validated
public class DispatchController {

    @Autowired
    private DispatchService dispatchService;

    /**
     * 创建调度任务
     */
    @ApiOperation("创建调度任务")
    @PostMapping("/task")
    public Result createDispatchTask(@Valid @RequestBody DispatchTaskCreateDTO createDTO) {
        try {
            log.info("创建调度任务，参数：{}", createDTO);
            Long taskId = dispatchService.createDispatchTask(createDTO);
            return Result.ok("调度任务创建成功").put("data", taskId);
        } catch (Exception e) {
            log.error("创建调度任务失败", e);
            return Result.error("创建失败：" + e.getMessage());
        }
    }

    /**
     * 创建并立即执行调度任务
     */
    @ApiOperation("创建并立即执行调度任务")
    @PostMapping("/task/execute")
    public Result createAndExecuteTask(@Valid @RequestBody DispatchTaskCreateDTO createDTO) {
        try {
            log.info("创建并执行调度任务，参数：{}", createDTO);
            CompletableFuture<DispatchResultVO> future = dispatchService.createAndExecuteTask(createDTO);
            
            // 异步执行，立即返回任务ID
            return Result.ok("调度任务已提交执行").put("data", future);
        } catch (Exception e) {
            log.error("创建并执行调度任务失败", e);
            return Result.error("执行失败：" + e.getMessage());
        }
    }

    /**
     * 执行调度任务
     */
    @ApiOperation("执行调度任务")
    @PostMapping("/task/{taskId}/execute")
    public Result executeDispatchTask(
            @ApiParam("任务ID") @PathVariable Long taskId) {
        try {
            log.info("执行调度任务，ID：{}", taskId);
            CompletableFuture<DispatchResultVO> future = dispatchService.executeDispatchTask(taskId);
            
            return Result.ok("调度任务已开始执行").put("data", future);
        } catch (Exception e) {
            log.error("执行调度任务失败，ID：{}", taskId, e);
            return Result.error("执行失败：" + e.getMessage());
        }
    }

    /**
     * 分页查询调度任务列表
     */
    @ApiOperation("分页查询调度任务列表")
    @GetMapping("/task/page")
    public Result getDispatchTaskPage(@Valid DispatchTaskQueryDTO queryDTO) {
        try {
            log.info("分页查询调度任务列表，参数：{}", queryDTO);
            IPage<DispatchTaskVO> result = dispatchService.getDispatchTaskPage(queryDTO);
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("分页查询调度任务列表失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取调度任务详情
     */
    @ApiOperation("获取调度任务详情")
    @GetMapping("/task/{taskId}")
    public Result getDispatchTaskDetail(
            @ApiParam("任务ID") @PathVariable Long taskId) {
        try {
            log.info("获取调度任务详情，ID：{}", taskId);
            DispatchTaskDetailVO result = dispatchService.getDispatchTaskDetail(taskId);
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("获取调度任务详情失败，ID：{}", taskId, e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 取消调度任务
     */
    @ApiOperation("取消调度任务")
    @PutMapping("/task/{taskId}/cancel")
    public Result cancelDispatchTask(
            @ApiParam("任务ID") @PathVariable Long taskId,
            @ApiParam("取消原因") @RequestParam(required = false) String reason) {
        try {
            log.info("取消调度任务，ID：{}，原因：{}", taskId, reason);
            Boolean result = dispatchService.cancelDispatchTask(taskId, reason);
            return Result.ok("任务取消成功").put("data", result);
        } catch (Exception e) {
            log.error("取消调度任务失败，ID：{}", taskId, e);
            return Result.error("取消失败：" + e.getMessage());
        }
    }

    /**
     * 重新执行调度任务
     */
    @ApiOperation("重新执行调度任务")
    @PostMapping("/task/{taskId}/retry")
    public Result retryDispatchTask(
            @ApiParam("任务ID") @PathVariable Long taskId) {
        try {
            log.info("重新执行调度任务，ID：{}", taskId);
            CompletableFuture<DispatchResultVO> future = dispatchService.retryDispatchTask(taskId);
            return Result.ok("任务已重新提交执行").put("data", future);
        } catch (Exception e) {
            log.error("重新执行调度任务失败，ID：{}", taskId, e);
            return Result.error("重新执行失败：" + e.getMessage());
        }
    }

    /**
     * 获取调度统计信息
     */
    @ApiOperation("获取调度统计信息")
    @GetMapping("/statistics")
    public Result getDispatchStatistics() {
        try {
            log.info("获取调度统计信息");
            DispatchStatisticsVO result = dispatchService.getDispatchStatistics();
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("获取调度统计信息失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取实时调度状态
     */
    @ApiOperation("获取实时调度状态")
    @GetMapping("/realtime/status")
    public Result getRealtimeDispatchStatus() {
        try {
            log.info("获取实时调度状态");
            List<DispatchTaskVO> result = dispatchService.getRealtimeDispatchStatus();
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("获取实时调度状态失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据订单查找调度任务
     */
    @ApiOperation("根据订单查找调度任务")
    @GetMapping("/task/by-orders")
    public Result findTasksByOrderIds(
            @ApiParam("订单ID列表") @RequestParam List<Long> orderIds) {
        try {
            log.info("根据订单查找调度任务，订单IDs：{}", orderIds);
            List<DispatchTaskVO> result = dispatchService.findTasksByOrderIds(orderIds);
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("根据订单查找调度任务失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据车辆查找调度任务
     */
    @ApiOperation("根据车辆查找调度任务")
    @GetMapping("/task/by-vehicles")
    public Result findTasksByVehicleIds(
            @ApiParam("车辆ID列表") @RequestParam List<Long> vehicleIds) {
        try {
            log.info("根据车辆查找调度任务，车辆IDs：{}", vehicleIds);
            List<DispatchTaskVO> result = dispatchService.findTasksByVehicleIds(vehicleIds);
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("根据车辆查找调度任务失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取算法性能统计
     */
    @ApiOperation("获取算法性能统计")
    @GetMapping("/algorithm/performance")
    public Result getAlgorithmPerformanceStats(
            @ApiParam("算法类型") @RequestParam(required = false) String algorithmType,
            @ApiParam("统计天数") @RequestParam(defaultValue = "7") Integer days) {
        try {
            log.info("获取算法性能统计，算法：{}，天数：{}", algorithmType, days);
            Map<String, Object> result = dispatchService.getAlgorithmPerformanceStats(algorithmType, days);
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("获取算法性能统计失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 优化现有调度方案
     */
    @ApiOperation("优化现有调度方案")
    @PostMapping("/task/{taskId}/optimize")
    public Result optimizeExistingPlan(
            @ApiParam("任务ID") @PathVariable Long taskId,
            @RequestBody Map<String, Object> optimizationParams) {
        try {
            log.info("优化现有调度方案，任务ID：{}，参数：{}", taskId, optimizationParams);
            CompletableFuture<DispatchResultVO> future = dispatchService.optimizeExistingPlan(taskId, optimizationParams);
            return Result.ok("优化任务已提交").put("data", future);
        } catch (Exception e) {
            log.error("优化现有调度方案失败，任务ID：{}", taskId, e);
            return Result.error("优化失败：" + e.getMessage());
        }
    }

    /**
     * 获取推荐算法
     */
    @ApiOperation("获取推荐算法")
    @PostMapping("/algorithm/recommend")
    public Result getRecommendedAlgorithms(@Valid @RequestBody DispatchTaskCreateDTO createDTO) {
        try {
            log.info("获取推荐算法，参数：{}", createDTO);
            List<String> result = dispatchService.getRecommendedAlgorithms(createDTO);
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("获取推荐算法失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 预估任务执行
     */
    @ApiOperation("预估任务执行")
    @PostMapping("/task/estimate")
    public Result estimateTaskExecution(@Valid @RequestBody DispatchTaskCreateDTO createDTO) {
        try {
            log.info("预估任务执行，参数：{}", createDTO);
            Map<String, Object> result = dispatchService.estimateTaskExecution(createDTO);
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("预估任务执行失败", e);
            return Result.error("预估失败：" + e.getMessage());
        }
    }

    /**
     * 导出调度结果
     */
    @ApiOperation("导出调度结果")
    @GetMapping("/task/{taskId}/export")
    public Result exportDispatchResult(
            @ApiParam("任务ID") @PathVariable Long taskId,
            @ApiParam("导出格式") @RequestParam(defaultValue = "Excel") String format) {
        try {
            log.info("导出调度结果，任务ID：{}，格式：{}", taskId, format);
            String filePath = dispatchService.exportDispatchResult(taskId, format);
            return Result.ok("导出成功").put("data", filePath);
        } catch (Exception e) {
            log.error("导出调度结果失败，任务ID：{}", taskId, e);
            return Result.error("导出失败：" + e.getMessage());
        }
    }

    /**
     * 获取任务执行日志
     */
    @ApiOperation("获取任务执行日志")
    @GetMapping("/task/{taskId}/logs")
    public Result getTaskExecutionLogs(
            @ApiParam("任务ID") @PathVariable Long taskId) {
        try {
            log.info("获取任务执行日志，任务ID：{}", taskId);
            List<String> result = dispatchService.getTaskExecutionLogs(taskId);
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("获取任务执行日志失败，任务ID：{}", taskId, e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 检查任务可执行性
     */
    @ApiOperation("检查任务可执行性")
    @GetMapping("/task/{taskId}/check")
    public Result checkTaskExecutability(
            @ApiParam("任务ID") @PathVariable Long taskId) {
        try {
            log.info("检查任务可执行性，任务ID：{}", taskId);
            Map<String, Object> result = dispatchService.checkTaskExecutability(taskId);
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("检查任务可执行性失败，任务ID：{}", taskId, e);
            return Result.error("检查失败：" + e.getMessage());
        }
    }

    @ApiOperation("更新任务状态")
    @PostMapping("/task/{taskId}/status")
    public Result updateTaskStatus(
            @ApiParam("任务ID") @PathVariable Long taskId,
            @RequestBody Map<String, Object> body) {
        try {
            String statusValue = body == null ? null : String.valueOf(body.get("status"));
            if (statusValue == null || statusValue.trim().isEmpty()) {
                return Result.error("状态不能为空");
            }
            TaskStatus status = TaskStatus.valueOf(statusValue.trim().toUpperCase());
            Boolean ok = dispatchService.updateTaskStatus(taskId, status, null);
            if (!Boolean.TRUE.equals(ok)) {
                return Result.error("任务不存在");
            }
            Object estimatedTimeObj = body.get("estimatedTime");
            if (estimatedTimeObj != null) {
                String estimatedTime = String.valueOf(estimatedTimeObj).trim();
                DispatchTask task = dispatchService.getById(taskId);
                if (task != null) {
                    if (!estimatedTime.isEmpty() && !"-".equals(estimatedTime) && !"null".equalsIgnoreCase(estimatedTime)) {
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                        task.setEndTime(LocalDateTime.parse(estimatedTime, formatter));
                    } else {
                        task.setEndTime(null);
                    }
                    dispatchService.updateById(task);
                }
            }
            return Result.ok("调度更新成功").put("data", true);
        } catch (Exception e) {
            log.error("更新任务状态失败", e);
            return Result.error("更新失败：" + e.getMessage());
        }
    }

    /**
     * 健康检查
     */
    @ApiOperation("健康检查")
    @GetMapping("/health")
    public Result healthCheck() {
        return Result.ok("智能调度服务运行正常");
    }
}
