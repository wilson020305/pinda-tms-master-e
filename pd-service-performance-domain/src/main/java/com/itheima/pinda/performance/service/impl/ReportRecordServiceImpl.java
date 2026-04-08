package com.itheima.pinda.performance.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.performance.entity.ReportRecord;
import com.itheima.pinda.performance.mapper.ReportRecordMapper;
import com.itheima.pinda.performance.service.IReportRecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * 报表记录Service实现类
 */
@Slf4j
@Service
public class ReportRecordServiceImpl extends ServiceImpl<ReportRecordMapper, ReportRecord> implements IReportRecordService {

    @Override
    public IPage<ReportRecord> page(Map<String, Object> params) {
        long current = Long.parseLong(String.valueOf(params.getOrDefault("current", params.getOrDefault("page", "1"))));
        long size = Long.parseLong(String.valueOf(params.getOrDefault("size", "10")));
        Page<ReportRecord> page = new Page<>(current, size);

        QueryWrapper<ReportRecord> qw = new QueryWrapper<>();
        Object keyword = params.get("keyword");
        if (keyword != null && !Objects.toString(keyword, "").isEmpty()) {
            qw.lambda().like(ReportRecord::getReportName, Objects.toString(keyword, ""));
        }
        qw.orderByDesc("id");
        return this.page(page, qw);
    }

    @Override
    public List<ReportRecord> listByTemplateCode(String templateCode) {
        return this.lambdaQuery().eq(ReportRecord::getTemplateCode, templateCode).list();
    }

    @Override
    public List<ReportRecord> listByReportType(String reportType) {
        return this.lambdaQuery().eq(ReportRecord::getReportType, reportType).list();
    }

    @Override
    public ReportRecord generateReport(String templateCode, String reportName, String reportFormat, Map<String, Object> params) {
        ReportRecord record = new ReportRecord();
        record.setReportRecordCode("RR" + UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase());
        record.setTemplateCode(templateCode != null ? templateCode : "TEMPLATE_DEFAULT");
        record.setReportName(reportName);
        record.setReportType(params != null && params.get("reportType") != null ? String.valueOf(params.get("reportType")) : "PERFORMANCE");
        record.setReportFormat(reportFormat != null ? reportFormat : "HTML");
        record.setGenerationParams(params != null ? params.toString() : null);
        record.setGenerationStatus("COMPLETED");
        record.setGenerationTime(LocalDateTime.now());
        record.setDownloadCount(0);
        this.save(record);
        return record;
    }

    @Override
    public void downloadReport(Long id, String downloadUser) {
        ReportRecord record = this.getById(id);
        if (record != null) {
            record.setDownloadCount((record.getDownloadCount() == null ? 0 : record.getDownloadCount()) + 1);
            record.setLastDownloadTime(LocalDateTime.now());
            record.setLastDownloadUser(downloadUser);
            this.updateById(record);
        }
    }

    @Override
    public void cleanExpiredReports() {
        // 简化处理：此处可按需要增加过期清理逻辑
        log.info("cleanExpiredReports invoked - no-op");
    }

    @Override
    public Map<String, Object> getGenerationStatistics(LocalDateTime startTime, LocalDateTime endTime) {
        // 如需统计，可在 Mapper XML 中编写统计 SQL；此处暂返回空
        return java.util.Collections.emptyMap();
    }

    @Override
    public String generateReportRecordCode() {
        return "RR" + UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();
    }
}

