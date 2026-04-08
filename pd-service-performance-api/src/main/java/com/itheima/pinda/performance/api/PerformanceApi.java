package com.itheima.pinda.performance.api;

import com.itheima.pinda.performance.entity.PerformanceMetrics;
import com.itheima.pinda.performance.entity.ReportRecord;
import com.itheima.pinda.performance.entity.ReportTemplate;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 绩效与报表模块Feign客户端接口
 */
@Api(tags = "绩效与报表模块API")
@FeignClient(name = "pd-performance", path = "/performance")
public interface PerformanceApi {

    @ApiOperation("分页查询绩效指标")
    @GetMapping("/metrics/page")
    Map<String, Object> pageMetrics(@RequestParam Map<String, Object> params);

    @ApiOperation("根据维度查询绩效指标")
    @GetMapping("/metrics/dimension")
    List<PerformanceMetrics> listMetricsByDimension(@RequestParam("dimension") String dimension,
                                                    @RequestParam(value = "objectCode", required = false) String objectCode,
                                                    @RequestParam("startDate") LocalDate startDate,
                                                    @RequestParam("endDate") LocalDate endDate);

    @ApiOperation("获取绩效指标汇总")
    @GetMapping("/metrics/summary")
    Map<String, Object> getMetricsSummary(@RequestParam("dimension") String dimension,
                                         @RequestParam("startDate") LocalDate startDate,
                                         @RequestParam("endDate") LocalDate endDate);

    @ApiOperation("获取排行榜数据")
    @GetMapping("/metrics/ranking")
    List<Map<String, Object>> getRanking(@RequestParam("metricsType") String metricsType,
                                        @RequestParam("dimension") String dimension,
                                        @RequestParam("startDate") LocalDate startDate,
                                        @RequestParam("endDate") LocalDate endDate,
                                        @RequestParam(value = "limit", defaultValue = "10") Integer limit);

    @ApiOperation("计算绩效指标")
    @PostMapping("/metrics/calculate")
    void calculateMetrics(@RequestParam("dimension") String dimension,
                         @RequestParam(value = "objectCode", required = false) String objectCode,
                         @RequestParam("date") LocalDate date);

    @ApiOperation("批量计算绩效指标")
    @PostMapping("/metrics/batch-calculate")
    void batchCalculateMetrics(@RequestParam("dimension") String dimension,
                              @RequestParam("startDate") LocalDate startDate,
                              @RequestParam("endDate") LocalDate endDate);

    // ==================== 报表模板管理 ====================

    @ApiOperation("分页查询报表模板")
    @GetMapping("/template/page")
    Map<String, Object> pageTemplate(@RequestParam Map<String, Object> params);

    @ApiOperation("根据报表类型查询模板")
    @GetMapping("/template/report-type")
    List<ReportTemplate> listTemplateByReportType(@RequestParam("reportType") String reportType);

    @ApiOperation("根据模板类型查询模板")
    @GetMapping("/template/template-type")
    List<ReportTemplate> listTemplateByTemplateType(@RequestParam("templateType") String templateType);

    @ApiOperation("启用模板")
    @PostMapping("/template/{id}/enable")
    void enableTemplate(@PathVariable("id") Long id);

    @ApiOperation("禁用模板")
    @PostMapping("/template/{id}/disable")
    void disableTemplate(@PathVariable("id") Long id);

    // ==================== 报表记录管理 ====================

    @ApiOperation("分页查询报表记录")
    @GetMapping("/record/page")
    Map<String, Object> pageRecord(@RequestParam Map<String, Object> params);

    @ApiOperation("根据模板编码查询报表记录")
    @GetMapping("/record/template")
    List<ReportRecord> listRecordByTemplateCode(@RequestParam("templateCode") String templateCode);

    @ApiOperation("根据报表类型查询报表记录")
    @GetMapping("/record/report-type")
    List<ReportRecord> listRecordByReportType(@RequestParam("reportType") String reportType);

    @ApiOperation("生成报表")
    @PostMapping("/record/generate")
    ReportRecord generateReport(@RequestParam("templateCode") String templateCode,
                               @RequestParam("reportName") String reportName,
                               @RequestParam("reportFormat") String reportFormat,
                               @RequestBody Map<String, Object> params);

    @ApiOperation("下载报表")
    @PostMapping("/record/{id}/download")
    void downloadReport(@PathVariable("id") Long id, @RequestParam("downloadUser") String downloadUser);

    @ApiOperation("清理过期报表")
    @PostMapping("/record/clean-expired")
    void cleanExpiredReports();

    @ApiOperation("获取报表生成统计")
    @GetMapping("/record/statistics")
    Map<String, Object> getGenerationStatistics(@RequestParam("startTime") String startTime,
                                               @RequestParam("endTime") String endTime);
}
