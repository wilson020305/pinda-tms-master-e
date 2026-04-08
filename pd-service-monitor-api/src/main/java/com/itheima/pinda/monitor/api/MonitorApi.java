package com.itheima.pinda.monitor.api;

import com.itheima.pinda.base.R;
import com.itheima.pinda.monitor.entity.SystemAlert;
import com.itheima.pinda.monitor.entity.SystemLog;
import com.itheima.pinda.monitor.entity.SystemMetrics;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 系统监控Feign客户端接口
 */
@FeignClient(name = "pd-monitor", path = "/monitor")
@Api(tags = "系统监控API")
public interface MonitorApi {

    // ==================== 系统告警管理 ====================

    @ApiOperation("分页查询系统告警")
    @GetMapping("/alert/page")
    R<Map<String, Object>> pageAlert(@RequestParam Map<String, Object> params);

    @ApiOperation("根据告警类型查询告警列表")
    @GetMapping("/alert/type")
    R<List<SystemAlert>> listAlertByType(@RequestParam("alertType") String alertType);

    @ApiOperation("根据告警级别查询告警列表")
    @GetMapping("/alert/level")
    R<List<SystemAlert>> listAlertByLevel(@RequestParam("alertLevel") Integer alertLevel);

    @ApiOperation("根据状态查询告警列表")
    @GetMapping("/alert/status")
    R<List<SystemAlert>> listAlertByStatus(@RequestParam("status") Integer status);

    @ApiOperation("根据时间范围查询告警列表")
    @GetMapping("/alert/time-range")
    R<List<SystemAlert>> listAlertByTimeRange(@RequestParam("startTime") String startTime,
                                             @RequestParam("endTime") String endTime);

    @ApiOperation("统计告警数量")
    @GetMapping("/alert/count")
    R<Map<String, Object>> countAlerts(@RequestParam("startTime") String startTime,
                                      @RequestParam("endTime") String endTime);

    @ApiOperation("查询未处理的告警")
    @GetMapping("/alert/unhandled")
    R<List<SystemAlert>> listUnhandledAlerts();

    @ApiOperation("处理告警")
    @PostMapping("/alert/{id}/handle")
    R<Void> handleAlert(@PathVariable("id") Long id,
                       @RequestParam("handler") String handler,
                       @RequestParam("handleResult") String handleResult);

    @ApiOperation("忽略告警")
    @PostMapping("/alert/{id}/ignore")
    R<Void> ignoreAlert(@PathVariable("id") Long id,
                       @RequestParam("handler") String handler);

    @ApiOperation("批量处理告警")
    @PostMapping("/alert/batch-handle")
    R<Void> batchHandleAlerts(@RequestParam("ids") List<Long> ids,
                             @RequestParam("handler") String handler,
                             @RequestParam("handleResult") String handleResult);

    @ApiOperation("创建告警")
    @PostMapping("/alert/create")
    R<Void> createAlert(@RequestParam("alertCode") String alertCode,
                       @RequestParam("alertName") String alertName,
                       @RequestParam("alertType") String alertType,
                       @RequestParam("alertLevel") Integer alertLevel,
                       @RequestParam("alertSource") String alertSource,
                       @RequestParam("alertContent") String alertContent,
                       @RequestParam("alertDetail") String alertDetail);

    @ApiOperation("清理过期告警")
    @PostMapping("/alert/clean-expired")
    R<Void> cleanExpiredAlerts();

    // ==================== 系统日志管理 ====================

    @ApiOperation("分页查询系统日志")
    @GetMapping("/log/page")
    R<Map<String, Object>> pageLog(@RequestParam Map<String, Object> params);

    @ApiOperation("根据日志类型查询日志列表")
    @GetMapping("/log/type")
    R<List<SystemLog>> listLogByType(@RequestParam("logType") String logType);

    @ApiOperation("根据日志级别查询日志列表")
    @GetMapping("/log/level")
    R<List<SystemLog>> listLogByLevel(@RequestParam("logLevel") String logLevel);

    @ApiOperation("根据操作用户查询日志列表")
    @GetMapping("/log/operator")
    R<List<SystemLog>> listLogByOperator(@RequestParam("operator") String operator);

    @ApiOperation("根据时间范围查询日志列表")
    @GetMapping("/log/time-range")
    R<List<SystemLog>> listLogByTimeRange(@RequestParam("startTime") String startTime,
                                         @RequestParam("endTime") String endTime);

    @ApiOperation("根据模块名称查询日志列表")
    @GetMapping("/log/module")
    R<List<SystemLog>> listLogByModuleName(@RequestParam("moduleName") String moduleName);

    @ApiOperation("统计日志数量")
    @GetMapping("/log/count")
    R<Map<String, Object>> countLogs(@RequestParam("startTime") String startTime,
                                    @RequestParam("endTime") String endTime);

    @ApiOperation("查询错误日志")
    @GetMapping("/log/error")
    R<List<SystemLog>> listErrorLogs(@RequestParam("startTime") String startTime,
                                    @RequestParam("endTime") String endTime);

    @ApiOperation("记录操作日志")
    @PostMapping("/log/operation")
    R<Void> recordOperationLog(@RequestParam("operator") String operator,
                              @RequestParam("operationType") String operationType,
                              @RequestParam("operationDesc") String operationDesc,
                              @RequestParam("requestUrl") String requestUrl,
                              @RequestParam("requestMethod") String requestMethod,
                              @RequestParam("requestParams") String requestParams,
                              @RequestParam("responseResult") String responseResult,
                              @RequestParam("executionTime") Long executionTime);

    @ApiOperation("记录登录日志")
    @PostMapping("/log/login")
    R<Void> recordLoginLog(@RequestParam("operator") String operator,
                          @RequestParam("userIp") String userIp,
                          @RequestParam("userAgent") String userAgent,
                          @RequestParam("sessionId") String sessionId);

    @ApiOperation("记录错误日志")
    @PostMapping("/log/error")
    R<Void> recordErrorLog(@RequestParam("operator") String operator,
                          @RequestParam("moduleName") String moduleName,
                          @RequestParam("operationDesc") String operationDesc,
                          @RequestParam("exceptionInfo") String exceptionInfo,
                          @RequestParam("requestUrl") String requestUrl,
                          @RequestParam("requestMethod") String requestMethod);

    @ApiOperation("记录系统日志")
    @PostMapping("/log/system")
    R<Void> recordSystemLog(@RequestParam("logLevel") String logLevel,
                           @RequestParam("moduleName") String moduleName,
                           @RequestParam("operationDesc") String operationDesc);

    @ApiOperation("清理过期日志")
    @PostMapping("/log/clean-expired")
    R<Void> cleanExpiredLogs();

    @ApiOperation("导出日志")
    @PostMapping("/log/export")
    R<byte[]> exportLogs(@RequestParam("startTime") String startTime,
                        @RequestParam("endTime") String endTime,
                        @RequestParam("logType") String logType);

    // ==================== 系统指标管理 ====================

    @ApiOperation("分页查询系统指标")
    @GetMapping("/metrics/page")
    R<Map<String, Object>> pageMetrics(@RequestParam Map<String, Object> params);

    @ApiOperation("根据指标类型查询指标列表")
    @GetMapping("/metrics/type")
    R<List<SystemMetrics>> listMetricsByType(@RequestParam("metricsType") String metricsType);

    @ApiOperation("根据服务名称查询指标列表")
    @GetMapping("/metrics/service")
    R<List<SystemMetrics>> listMetricsByServiceName(@RequestParam("serviceName") String serviceName);

    @ApiOperation("根据时间范围查询指标列表")
    @GetMapping("/metrics/time-range")
    R<List<SystemMetrics>> listMetricsByTimeRange(@RequestParam("startTime") String startTime,
                                                 @RequestParam("endTime") String endTime);

    @ApiOperation("根据告警状态查询指标列表")
    @GetMapping("/metrics/alert-status")
    R<List<SystemMetrics>> listMetricsByAlertStatus(@RequestParam("alertStatus") Integer alertStatus);

    @ApiOperation("统计指标数据")
    @GetMapping("/metrics/count")
    R<Map<String, Object>> countMetrics(@RequestParam("startTime") String startTime,
                                       @RequestParam("endTime") String endTime);

    @ApiOperation("查询最新的指标数据")
    @GetMapping("/metrics/latest")
    R<List<SystemMetrics>> listLatestMetrics(@RequestParam("serviceName") String serviceName);

    @ApiOperation("查询超过阈值的指标")
    @GetMapping("/metrics/over-threshold")
    R<List<SystemMetrics>> listOverThresholdMetrics();

    @ApiOperation("采集系统指标")
    @PostMapping("/metrics/collect")
    R<Void> collectSystemMetrics();

    @ApiOperation("采集CPU指标")
    @PostMapping("/metrics/collect-cpu")
    R<Void> collectCpuMetrics();

    @ApiOperation("采集内存指标")
    @PostMapping("/metrics/collect-memory")
    R<Void> collectMemoryMetrics();

    @ApiOperation("采集磁盘指标")
    @PostMapping("/metrics/collect-disk")
    R<Void> collectDiskMetrics();

    @ApiOperation("采集网络指标")
    @PostMapping("/metrics/collect-network")
    R<Void> collectNetworkMetrics();

    @ApiOperation("采集应用指标")
    @PostMapping("/metrics/collect-application")
    R<Void> collectApplicationMetrics();

    @ApiOperation("检查指标阈值")
    @PostMapping("/metrics/check-threshold")
    R<Void> checkMetricsThreshold();

    @ApiOperation("清理过期指标数据")
    @PostMapping("/metrics/clean-expired")
    R<Void> cleanExpiredMetrics();

    @ApiOperation("获取系统健康状态")
    @GetMapping("/metrics/health")
    R<Map<String, Object>> getSystemHealthStatus();
}
