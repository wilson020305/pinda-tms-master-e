package com.itheima.pinda.performance.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.performance.entity.PerformanceMetrics;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 绩效指标Service接口
 */
public interface IPerformanceMetricsService extends IService<PerformanceMetrics> {

    /**
     * 分页查询绩效指标
     */
    IPage<PerformanceMetrics> page(Map<String, Object> params);

    /**
     * 根据维度查询绩效指标
     */
    List<PerformanceMetrics> listByDimension(String dimension, String objectCode, LocalDate startDate, LocalDate endDate);

    /**
     * 统计绩效指标汇总数据
     */
    Map<String, Object> getSummary(String dimension, LocalDate startDate, LocalDate endDate);

    /**
     * 查询排行榜数据
     */
    List<Map<String, Object>> getRanking(String metricsType, String dimension, LocalDate startDate, LocalDate endDate, Integer limit);

    /**
     * 计算绩效指标
     */
    void calculateMetrics(String dimension, String objectCode, LocalDate date);

    /**
     * 批量计算绩效指标
     */
    void batchCalculateMetrics(String dimension, LocalDate startDate, LocalDate endDate);

    /**
     * 生成绩效指标编码
     */
    String generateMetricsCode();
}
