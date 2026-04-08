package com.itheima.pinda.rate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.rate.entity.SpecialRate;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * 特殊费率Mapper接口
 */
@Mapper
public interface SpecialRateMapper extends BaseMapper<SpecialRate> {

    /**
     * 分页查询特殊费率
     */
    IPage<SpecialRate> selectPage(Page<SpecialRate> page, @Param("specialRateType") String specialRateType,
                                 @Param("locationCode") String locationCode,
                                 @Param("vehicleTypeCode") String vehicleTypeCode,
                                 @Param("cargoTypeCode") String cargoTypeCode,
                                 @Param("specialRateStatus") String specialRateStatus);

    /**
     * 根据特殊费率编码查询
     */
    SpecialRate selectBySpecialRateCode(@Param("specialRateCode") String specialRateCode);

    /**
     * 查询启用的特殊费率
     */
    List<SpecialRate> selectEnabledSpecialRates();

    /**
     * 根据类型查询特殊费率
     */
    List<SpecialRate> selectByType(@Param("specialRateType") String specialRateType);

    /**
     * 查询特定日期的特殊费率
     */
    List<SpecialRate> selectByDate(@Param("applicableDate") LocalDate applicableDate);

    /**
     * 查询特定时段的特殊费率
     */
    List<SpecialRate> selectByTimeRange(@Param("startTime") LocalTime startTime,
                                       @Param("endTime") LocalTime endTime);

    /**
     * 查询特定地点的特殊费率
     */
    List<SpecialRate> selectByLocation(@Param("locationCode") String locationCode);

    /**
     * 查询特定车型的特殊费率
     */
    List<SpecialRate> selectByVehicleType(@Param("vehicleTypeCode") String vehicleTypeCode);

    /**
     * 查询特定货物类型的特殊费率
     */
    List<SpecialRate> selectByCargoType(@Param("cargoTypeCode") String cargoTypeCode);

    /**
     * 查询生效期内的特殊费率
     */
    List<SpecialRate> selectEffectiveRates(@Param("currentDate") LocalDate currentDate);
}
