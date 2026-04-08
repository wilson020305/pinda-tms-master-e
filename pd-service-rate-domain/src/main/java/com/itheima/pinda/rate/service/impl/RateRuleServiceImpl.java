package com.itheima.pinda.rate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.rate.entity.RateRule;
import com.itheima.pinda.rate.mapper.RateRuleMapper;
import com.itheima.pinda.rate.service.IRateRuleService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 费率规则Service实现类
 */
@Service
public class RateRuleServiceImpl extends ServiceImpl<RateRuleMapper, RateRule> implements IRateRuleService {

    @Override
    public IPage<RateRule> page(Page<RateRule> page, String ruleType, String startLocationCode,
                               String endLocationCode, String vehicleTypeCode, String cargoTypeCode, String ruleStatus) {
        return baseMapper.selectPage(page, ruleType, startLocationCode, endLocationCode, vehicleTypeCode, cargoTypeCode, ruleStatus);
    }

    @Override
    public List<RateRule> findByConditions(String startLocationCode, String endLocationCode,
                                          String vehicleTypeCode, String cargoTypeCode, String ruleType, String ruleStatus) {
        return baseMapper.selectByConditions(startLocationCode, endLocationCode, vehicleTypeCode, cargoTypeCode, ruleType, ruleStatus);
    }

    @Override
    public RateRule findByRuleCode(String ruleCode) {
        return baseMapper.selectByRuleCode(ruleCode);
    }

    @Override
    public RateRule createRateRule(RateRule rateRule) {
        // 生成规则编码
        if (!StringUtils.hasText(rateRule.getRuleCode())) {
            rateRule.setRuleCode(generateRuleCode());
        }
        
        // 设置创建时间
        rateRule.setCreateTime(LocalDateTime.now());
        
        // 保存规则
        save(rateRule);
        return rateRule;
    }

    @Override
    public RateRule updateRateRule(RateRule rateRule) {
        // 设置更新时间
        rateRule.setUpdateTime(LocalDateTime.now());
        
        // 更新规则
        updateById(rateRule);
        return rateRule;
    }

    @Override
    public boolean deleteRateRule(Long id) {
        return removeById(id);
    }

    @Override
    public boolean enableRateRule(Long id) {
        RateRule rateRule = getById(id);
        if (rateRule != null) {
            rateRule.setRuleStatus("ENABLED");
            rateRule.setUpdateTime(LocalDateTime.now());
            return updateById(rateRule);
        }
        return false;
    }

    @Override
    public boolean disableRateRule(Long id) {
        RateRule rateRule = getById(id);
        if (rateRule != null) {
            rateRule.setRuleStatus("DISABLED");
            rateRule.setUpdateTime(LocalDateTime.now());
            return updateById(rateRule);
        }
        return false;
    }

    @Override
    public List<RateRule> findEnabledRules() {
        return baseMapper.selectEnabledRules();
    }

    @Override
    public List<RateRule> findByPriority(Integer priority) {
        return baseMapper.selectByPriority(priority);
    }

    @Override
    public List<RateRule> findByRoute(String startLocationCode, String endLocationCode) {
        return baseMapper.selectByRoute(startLocationCode, endLocationCode);
    }

    @Override
    public List<RateRule> findByVehicleType(String vehicleTypeCode) {
        return baseMapper.selectByVehicleType(vehicleTypeCode);
    }

    @Override
    public List<RateRule> findByCargoType(String cargoTypeCode) {
        return baseMapper.selectByCargoType(cargoTypeCode);
    }

    @Override
    public String generateRuleCode() {
        return "RATE_" + System.currentTimeMillis();
    }
}
