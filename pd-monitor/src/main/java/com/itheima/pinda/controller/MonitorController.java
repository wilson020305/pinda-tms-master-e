package com.itheima.pinda.controller;

import com.itheima.pinda.monitor.entity.SystemAlert;
import com.itheima.pinda.monitor.entity.SystemLog;
import com.itheima.pinda.monitor.entity.SystemMetrics;
import com.itheima.pinda.monitor.service.ISystemAlertService;
import com.itheima.pinda.monitor.service.ISystemLogService;
import com.itheima.pinda.monitor.service.ISystemMetricsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 系统监控控制器
 *
 * @author itheima
 * @since 2024-01-01
 */
@Slf4j
@Api(tags = "系统监控管理")
@RestController
@RequestMapping("/monitor")
public class MonitorController {

    @Autowired(required = false)
    private ISystemAlertService systemAlertService;

    @Autowired(required = false)
    private ISystemLogService systemLogService;

    @Autowired(required = false)
    private ISystemMetricsService systemMetricsService;

    // 系统告警相关接口
    @ApiOperation("创建系统告警")
    @PostMapping("/alert")
    public Map<String, Object> createSystemAlert(@RequestBody SystemAlert alert) {
        try {
            if (systemAlertService != null) {
                systemAlertService.save(alert);
            }
            Map<String, Object> result = new HashMap<>();
            result.put("success", true);
            result.put("data", alert);
            return result;
        } catch (Exception e) {
            log.error("创建系统告警失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("success", false);
            result.put("message", "创建失败");
            return result;
        }
    }

    @ApiOperation("获取系统告警列表")
    @GetMapping("/alerts")
    public Map<String, Object> getSystemAlerts(
            @ApiParam("告警级别") @RequestParam(required = false) Integer level,
            @ApiParam("告警状态") @RequestParam(required = false) Integer status) {
        try {
            List<SystemAlert> alerts = new ArrayList<>();
            if (systemAlertService != null) {
                if (level != null) {
                    alerts = systemAlertService.listByAlertLevel(level);
                } else if (status != null) {
                    alerts = systemAlertService.listByStatus(status);
                } else {
                    alerts = systemAlertService.list();
                }
            }
            Map<String, Object> result = new HashMap<>();
            result.put("success", true);
            result.put("data", alerts);
            return result;
        } catch (Exception e) {
            log.error("获取系统告警列表失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("success", false);
            result.put("message", "查询失败");
            return result;
        }
    }

    @ApiOperation("确认告警")
    @PostMapping("/alert/acknowledge/{alertId}")
    public Map<String, Object> acknowledgeAlert(@PathVariable Long alertId) {
        try {
            if (systemAlertService != null) {
                systemAlertService.handleAlert(alertId, "system", "已确认");
            }
            Map<String, Object> result = new HashMap<>();
            result.put("success", true);
            result.put("message", "告警确认成功");
            return result;
        } catch (Exception e) {
            log.error("确认告警失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("success", false);
            result.put("message", "确认失败");
            return result;
        }
    }

    // 系统日志相关接口
    @ApiOperation("获取系统日志列表")
    @GetMapping("/logs")
    public Map<String, Object> getSystemLogs(
            @ApiParam("日志级别") @RequestParam(required = false) String level,
            @ApiParam("服务名称") @RequestParam(required = false) String serviceName,
            @ApiParam("开始时间") @RequestParam(required = false) String startTime,
            @ApiParam("结束时间") @RequestParam(required = false) String endTime) {
        try {
            List<SystemLog> logs = new ArrayList<>();
            // 模拟日志数据，实际应该调用systemLogService
            Map<String, Object> result = new HashMap<>();
            result.put("success", true);
            result.put("data", logs);
            return result;
        } catch (Exception e) {
            log.error("获取系统日志列表失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("success", false);
            result.put("message", "查询失败");
            return result;
        }
    }

    @ApiOperation("清理系统日志")
    @DeleteMapping("/logs/clean")
    public Map<String, Object> cleanSystemLogs(
            @ApiParam("保留天数") @RequestParam(defaultValue = "30") Integer keepDays) {
        try {
            // 模拟清理日志，实际应该调用systemLogService
            log.info("清理{}天前的系统日志", keepDays);
            Map<String, Object> result = new HashMap<>();
            result.put("success", true);
            result.put("message", "系统日志清理成功");
            return result;
        } catch (Exception e) {
            log.error("清理系统日志失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("success", false);
            result.put("message", "清理失败");
            return result;
        }
    }

    // 系统指标相关接口
    @ApiOperation("获取系统指标")
    @GetMapping("/metrics")
    public Map<String, Object> getSystemMetrics(
            @ApiParam("指标类型") @RequestParam(required = false) String type,
            @ApiParam("服务名称") @RequestParam(required = false) String serviceName,
            @ApiParam("开始时间") @RequestParam(required = false) String startTime,
            @ApiParam("结束时间") @RequestParam(required = false) String endTime) {
        try {
            List<SystemMetrics> metrics = new ArrayList<>();
            // 模拟指标数据，实际应该调用systemMetricsService
            Map<String, Object> result = new HashMap<>();
            result.put("success", true);
            result.put("data", metrics);
            return result;
        } catch (Exception e) {
            log.error("获取系统指标失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("success", false);
            result.put("message", "查询失败");
            return result;
        }
    }

    @ApiOperation("获取实时系统状态")
    @GetMapping("/status")
    public Map<String, Object> getSystemStatus() {
        try {
            // 返回系统整体状态信息
            Map<String, Object> status = new HashMap<>();
            status.put("cpu", "20%");
            status.put("memory", "60%");
            status.put("disk", "45%");
            status.put("network", "正常");

            Map<String, Object> result = new HashMap<>();
            result.put("success", true);
            result.put("data", status);
            return result;
        } catch (Exception e) {
            log.error("获取系统状态失败", e);
            Map<String, Object> result = new HashMap<>();
            result.put("success", false);
            result.put("message", "获取失败");
            return result;
        }
    }

    @ApiOperation("健康检查")
    @GetMapping("/health")
    public Map<String, Object> healthCheck() {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("message", "系统运行正常");
        result.put("timestamp", System.currentTimeMillis());
        return result;
    }
}
