package com.itheima.pinda.rate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.rate.entity.RateCalculation;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 费率计算Service接口
 */
public interface IRateCalculationService extends IService<RateCalculation> {

    /**
     * 分页查询费率计算记录
     */
    IPage<RateCalculation> page(Page<RateCalculation> page, String orderCode, String taskCode,
                               String startLocationCode, String endLocationCode, String calculationStatus,
                               LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 根据计算记录编码查询
     */
    RateCalculation findByCalculationCode(String calculationCode);

    /**
     * 根据订单编码查询
     */
    List<RateCalculation> findByOrderCode(String orderCode);

    /**
     * 根据任务编码查询
     */
    List<RateCalculation> findByTaskCode(String taskCode);

    /**
     * 根据路线查询计算记录
     */
    List<RateCalculation> findByRoute(String startLocationCode, String endLocationCode);

    /**
     * 查询时间范围内的计算记录
     */
    List<RateCalculation> findByTimeRange(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 查询失败的计算记录
     */
    List<RateCalculation> findFailedCalculations();

    /**
     * 统计计算记录数量
     */
    Long countByConditions(LocalDateTime startTime, LocalDateTime endTime, String calculationStatus);

    /**
     * 计算运费
     */
    RateCalculation calculateFreight(String orderCode, String taskCode, String startLocationCode,
                                   String endLocationCode, BigDecimal distance, BigDecimal weight,
                                   BigDecimal volume, String vehicleTypeCode, String cargoTypeCode);

    /**
     * 重新计算运费
     */
    RateCalculation recalculateFreight(String calculationCode);

    /**
     * 生成计算记录编码
     */
    String generateCalculationCode();
}
