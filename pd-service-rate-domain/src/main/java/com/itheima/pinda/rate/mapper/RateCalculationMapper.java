package com.itheima.pinda.rate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.rate.entity.RateCalculation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 费率计算记录Mapper接口
 */
@Mapper
public interface RateCalculationMapper extends BaseMapper<RateCalculation> {

    /**
     * 分页查询费率计算记录
     */
    IPage<RateCalculation> selectPage(Page<RateCalculation> page, @Param("orderCode") String orderCode,
                                     @Param("taskCode") String taskCode,
                                     @Param("startLocationCode") String startLocationCode,
                                     @Param("endLocationCode") String endLocationCode,
                                     @Param("calculationStatus") String calculationStatus,
                                     @Param("startTime") LocalDateTime startTime,
                                     @Param("endTime") LocalDateTime endTime);

    /**
     * 根据计算记录编码查询
     */
    RateCalculation selectByCalculationCode(@Param("calculationCode") String calculationCode);

    /**
     * 根据订单编码查询
     */
    List<RateCalculation> selectByOrderCode(@Param("orderCode") String orderCode);

    /**
     * 根据任务编码查询
     */
    List<RateCalculation> selectByTaskCode(@Param("taskCode") String taskCode);

    /**
     * 根据路线查询计算记录
     */
    List<RateCalculation> selectByRoute(@Param("startLocationCode") String startLocationCode,
                                       @Param("endLocationCode") String endLocationCode);

    /**
     * 查询时间范围内的计算记录
     */
    List<RateCalculation> selectByTimeRange(@Param("startTime") LocalDateTime startTime,
                                           @Param("endTime") LocalDateTime endTime);

    /**
     * 查询失败的计算记录
     */
    List<RateCalculation> selectFailedCalculations();

    /**
     * 统计计算记录数量
     */
    Long countByConditions(@Param("startTime") LocalDateTime startTime,
                          @Param("endTime") LocalDateTime endTime,
                          @Param("calculationStatus") String calculationStatus);
}
