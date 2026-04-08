package com.itheima.pinda.performance.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.performance.entity.ReportRecord;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 报表记录Service接口
 */
public interface IReportRecordService extends IService<ReportRecord> {

    /**
     * 分页查询报表记录
     */
    IPage<ReportRecord> page(Map<String, Object> params);

    /**
     * 根据模板编码查询报表记录
     */
    List<ReportRecord> listByTemplateCode(String templateCode);

    /**
     * 根据报表类型查询报表记录
     */
    List<ReportRecord> listByReportType(String reportType);

    /**
     * 生成报表
     */
    ReportRecord generateReport(String templateCode, String reportName, String reportFormat, Map<String, Object> params);

    /**
     * 下载报表
     */
    void downloadReport(Long id, String downloadUser);

    /**
     * 清理过期报表
     */
    void cleanExpiredReports();

    /**
     * 统计报表生成情况
     */
    Map<String, Object> getGenerationStatistics(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 生成报表记录编码
     */
    String generateReportRecordCode();
}
