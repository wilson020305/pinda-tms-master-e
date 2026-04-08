package com.itheima.pinda.rate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.rate.entity.PriceCalculationRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 价格计算记录Mapper接口
 * 用于数据访问操作
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
@Mapper
public interface PriceCalculationRecordMapper extends BaseMapper<PriceCalculationRecord> {

    /**
     * 根据订单编码查询计算记录
     * 
     * @param orderCode 订单编码
     * @return 计算记录列表
     */
    List<PriceCalculationRecord> selectByOrderCode(@Param("orderCode") String orderCode);

    /**
     * 根据计算状态查询记录
     * 
     * @param calculationStatus 计算状态
     * @return 计算记录列表
     */
    List<PriceCalculationRecord> selectByStatus(@Param("calculationStatus") String calculationStatus);

    /**
     * 根据时间范围查询计算记录
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 计算记录列表
     */
    List<PriceCalculationRecord> selectByTimeRange(@Param("startTime") LocalDateTime startTime, 
                                                  @Param("endTime") LocalDateTime endTime);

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
                                           @Param("orderCode") String orderCode,
                                           @Param("calculationStatus") String calculationStatus,
                                           @Param("startTime") LocalDateTime startTime,
                                           @Param("endTime") LocalDateTime endTime);

    /**
     * 统计计算成功次数
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 成功次数
     */
    Long countSuccessCalculations(@Param("startTime") LocalDateTime startTime, 
                                 @Param("endTime") LocalDateTime endTime);

    /**
     * 统计计算失败次数
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 失败次数
     */
    Long countFailedCalculations(@Param("startTime") LocalDateTime startTime, 
                                @Param("endTime") LocalDateTime endTime);

    /**
     * 获取计算耗时统计
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计结果
     */
    List<Object> getCalculationDurationStats(@Param("startTime") LocalDateTime startTime, 
                                           @Param("endTime") LocalDateTime endTime);

    /**
     * 清理过期记录
     * 
     * @param daysToKeep 保留天数
     * @return 删除记录数
     */
    int deleteExpiredRecords(@Param("daysToKeep") int daysToKeep);
}
