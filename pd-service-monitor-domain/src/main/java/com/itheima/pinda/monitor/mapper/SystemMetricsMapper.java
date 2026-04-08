package com.itheima.pinda.monitor.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.monitor.entity.SystemMetrics;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 系统指标Mapper接口
 */
@Mapper
public interface SystemMetricsMapper extends BaseMapper<SystemMetrics> {

    /**
     * 根据指标类型查询指标列表
     */
    List<SystemMetrics> selectByMetricsType(@Param("metricsType") String metricsType);

    /**
     * 根据服务名称查询指标列表
     */
    List<SystemMetrics> selectByServiceName(@Param("serviceName") String serviceName);

    /**
     * 根据时间范围查询指标列表
     */
    List<SystemMetrics> selectByTimeRange(@Param("startTime") LocalDateTime startTime, 
                                         @Param("endTime") LocalDateTime endTime);

    /**
     * 根据告警状态查询指标列表
     */
    List<SystemMetrics> selectByAlertStatus(@Param("alertStatus") Integer alertStatus);

    /**
     * 统计指标数据
     */
    Map<String, Object> countMetrics(@Param("startTime") LocalDateTime startTime, 
                                    @Param("endTime") LocalDateTime endTime);

    /**
     * 查询最新的指标数据
     */
    List<SystemMetrics> selectLatestMetrics(@Param("serviceName") String serviceName);

    /**
     * 查询超过阈值的指标
     */
    List<SystemMetrics> selectOverThresholdMetrics();

    /**
     * 清理过期指标数据
     */
    int cleanExpiredMetrics(@Param("expireTime") LocalDateTime expireTime);
}
