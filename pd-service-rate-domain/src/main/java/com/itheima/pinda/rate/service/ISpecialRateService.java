package com.itheima.pinda.rate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.rate.entity.SpecialRate;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * 特殊费率Service接口
 */
public interface ISpecialRateService extends IService<SpecialRate> {

    /**
     * 分页查询特殊费率
     */
    IPage<SpecialRate> page(Page<SpecialRate> page, String specialRateType, String locationCode,
                           String vehicleTypeCode, String cargoTypeCode, String specialRateStatus);

    /**
     * 根据特殊费率编码查询
     */
    SpecialRate findBySpecialRateCode(String specialRateCode);

    /**
     * 创建特殊费率
     */
    SpecialRate createSpecialRate(SpecialRate specialRate);

    /**
     * 更新特殊费率
     */
    SpecialRate updateSpecialRate(SpecialRate specialRate);

    /**
     * 删除特殊费率
     */
    boolean deleteSpecialRate(Long id);

    /**
     * 启用特殊费率
     */
    boolean enableSpecialRate(Long id);

    /**
     * 禁用特殊费率
     */
    boolean disableSpecialRate(Long id);

    /**
     * 查询启用的特殊费率
     */
    List<SpecialRate> findEnabledSpecialRates();

    /**
     * 根据类型查询特殊费率
     */
    List<SpecialRate> findByType(String specialRateType);

    /**
     * 查询特定日期的特殊费率
     */
    List<SpecialRate> findByDate(LocalDate applicableDate);

    /**
     * 查询特定时段的特殊费率
     */
    List<SpecialRate> findByTimeRange(LocalTime startTime, LocalTime endTime);

    /**
     * 查询特定地点的特殊费率
     */
    List<SpecialRate> findByLocation(String locationCode);

    /**
     * 查询特定车型的特殊费率
     */
    List<SpecialRate> findByVehicleType(String vehicleTypeCode);

    /**
     * 查询特定货物类型的特殊费率
     */
    List<SpecialRate> findByCargoType(String cargoTypeCode);

    /**
     * 查询生效期内的特殊费率
     */
    List<SpecialRate> findEffectiveRates(LocalDate currentDate);

    /**
     * 生成特殊费率编码
     */
    String generateSpecialRateCode();
}
