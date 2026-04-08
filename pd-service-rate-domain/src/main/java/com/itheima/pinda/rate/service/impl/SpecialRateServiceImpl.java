package com.itheima.pinda.rate.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.rate.entity.SpecialRate;
import com.itheima.pinda.rate.mapper.SpecialRateMapper;
import com.itheima.pinda.rate.service.ISpecialRateService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * 特殊费率Service实现类
 */
@Service
public class SpecialRateServiceImpl extends ServiceImpl<SpecialRateMapper, SpecialRate> implements ISpecialRateService {

    @Override
    public IPage<SpecialRate> page(Page<SpecialRate> page, String specialRateType, String locationCode,
                                  String vehicleTypeCode, String cargoTypeCode, String specialRateStatus) {
        return baseMapper.selectPage(page, specialRateType, locationCode, vehicleTypeCode, cargoTypeCode, specialRateStatus);
    }

    @Override
    public SpecialRate findBySpecialRateCode(String specialRateCode) {
        return baseMapper.selectBySpecialRateCode(specialRateCode);
    }

    @Override
    public SpecialRate createSpecialRate(SpecialRate specialRate) {
        // 生成特殊费率编码
        if (!StringUtils.hasText(specialRate.getSpecialRateCode())) {
            specialRate.setSpecialRateCode(generateSpecialRateCode());
        }
        
        // 保存特殊费率
        save(specialRate);
        return specialRate;
    }

    @Override
    public SpecialRate updateSpecialRate(SpecialRate specialRate) {
        // 更新特殊费率
        updateById(specialRate);
        return specialRate;
    }

    @Override
    public boolean deleteSpecialRate(Long id) {
        return removeById(id);
    }

    @Override
    public boolean enableSpecialRate(Long id) {
        SpecialRate specialRate = getById(id);
        if (specialRate != null) {
            specialRate.setSpecialRateStatus("ENABLED");
            return updateById(specialRate);
        }
        return false;
    }

    @Override
    public boolean disableSpecialRate(Long id) {
        SpecialRate specialRate = getById(id);
        if (specialRate != null) {
            specialRate.setSpecialRateStatus("DISABLED");
            return updateById(specialRate);
        }
        return false;
    }

    @Override
    public List<SpecialRate> findEnabledSpecialRates() {
        return baseMapper.selectEnabledSpecialRates();
    }

    @Override
    public List<SpecialRate> findByType(String specialRateType) {
        return baseMapper.selectByType(specialRateType);
    }

    @Override
    public List<SpecialRate> findByDate(LocalDate applicableDate) {
        return baseMapper.selectByDate(applicableDate);
    }

    @Override
    public List<SpecialRate> findByTimeRange(LocalTime startTime, LocalTime endTime) {
        return baseMapper.selectByTimeRange(startTime, endTime);
    }

    @Override
    public List<SpecialRate> findByLocation(String locationCode) {
        return baseMapper.selectByLocation(locationCode);
    }

    @Override
    public List<SpecialRate> findByVehicleType(String vehicleTypeCode) {
        return baseMapper.selectByVehicleType(vehicleTypeCode);
    }

    @Override
    public List<SpecialRate> findByCargoType(String cargoTypeCode) {
        return baseMapper.selectByCargoType(cargoTypeCode);
    }

    @Override
    public List<SpecialRate> findEffectiveRates(LocalDate currentDate) {
        return baseMapper.selectEffectiveRates(currentDate);
    }

    @Override
    public String generateSpecialRateCode() {
        return "SPECIAL_" + System.currentTimeMillis();
    }
}
