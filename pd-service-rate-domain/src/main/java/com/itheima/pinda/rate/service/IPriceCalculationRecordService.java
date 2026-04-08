package com.itheima.pinda.rate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.rate.entity.PriceCalculationRecord;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 价格计算记录服务接口
 * 用于管理价格计算记录的CRUD操作
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
public interface IPriceCalculationRecordService extends IService<PriceCalculationRecord> {

    /**
     * 分页查询计算记录
     * 
     * @param page 分页参数
     * @param orderCode 订单编码
     * @param calculationStatus 计算状态
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 分页结果
     */
    IPage<PriceCalculationRecord> pageQuery(IPage<PriceCalculationRecord> page, 
                                           String orderCode, 
                                           String calculationStatus, 
                                           LocalDateTime startTime, 
                                           LocalDateTime endTime);

    /**
     * 根据订单编码查询计算记录
     * 
     * @param orderCode 订单编码
     * @return 计算记录列表
     */
    List<PriceCalculationRecord> getByOrderCode(String orderCode);

    /**
     * 根据计算状态查询记录
     * 
     * @param calculationStatus 计算状态
     * @return 计算记录列表
     */
    List<PriceCalculationRecord> getByStatus(String calculationStatus);

    /**
     * 根据时间范围查询计算记录
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 计算记录列表
     */
    List<PriceCalculationRecord> getByTimeRange(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 统计计算成功次数
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 成功次数
     */
    Long countSuccessCalculations(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 统计计算失败次数
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 失败次数
     */
    Long countFailedCalculations(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 获取计算成功率
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 成功率
     */
    Double getSuccessRate(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 获取计算耗时统计
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计结果
     */
    Map<String, Object> getCalculationDurationStats(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 获取计算费用统计
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计结果
     */
    Map<String, Object> getCalculationFeeStats(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 清理过期记录
     * 
     * @param daysToKeep 保留天数
     * @return 删除记录数
     */
    int cleanupExpiredRecords(int daysToKeep);

    /**
     * 导出计算记录报表
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param format 导出格式（CSV、EXCEL等）
     * @return 报表数据
     */
    byte[] exportReport(LocalDateTime startTime, LocalDateTime endTime, String format);

    /**
     * 获取计算记录趋势分析
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param interval 时间间隔（DAY、WEEK、MONTH）
     * @return 趋势数据
     */
    List<Map<String, Object>> getCalculationTrend(LocalDateTime startTime, 
                                                  LocalDateTime endTime, 
                                                  String interval);
}
