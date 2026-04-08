package com.itheima.pinda.performance.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.performance.entity.PerformanceMetrics;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 绩效指标Mapper接口
 */
@Mapper
public interface PerformanceMetricsMapper extends BaseMapper<PerformanceMetrics> {

    /**
     * 分页查询绩效指标
     */
    IPage<PerformanceMetrics> selectPage(Page<PerformanceMetrics> page, @Param("params") Map<String, Object> params);

    /**
     * 根据维度查询绩效指标
     */
    List<PerformanceMetrics> selectByDimension(@Param("dimension") String dimension, 
                                              @Param("objectCode") String objectCode,
                                              @Param("startDate") LocalDate startDate,
                                              @Param("endDate") LocalDate endDate);

    /**
     * 统计绩效指标汇总数据
     */
    Map<String, Object> selectSummary(@Param("dimension") String dimension,
                                     @Param("startDate") LocalDate startDate,
                                     @Param("endDate") LocalDate endDate);

    /**
     * 查询排行榜数据
     */
    List<Map<String, Object>> selectRanking(@Param("metricsType") String metricsType,
                                           @Param("dimension") String dimension,
                                           @Param("startDate") LocalDate startDate,
                                           @Param("endDate") LocalDate endDate,
                                           @Param("limit") Integer limit);
}
