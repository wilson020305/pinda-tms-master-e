package com.itheima.pinda.rate.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.rate.entity.RateCalculation;
import com.itheima.pinda.rate.entity.RateRule;
import com.itheima.pinda.rate.mapper.RateCalculationMapper;
import com.itheima.pinda.rate.service.IRateCalculationService;
import com.itheima.pinda.rate.service.IRateRuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 费率计算Service实现类
 */
@Service
public class RateCalculationServiceImpl extends ServiceImpl<RateCalculationMapper, RateCalculation> implements IRateCalculationService {

    @Autowired
    private IRateRuleService rateRuleService;

    @Override
    public IPage<RateCalculation> page(Page<RateCalculation> page, String orderCode, String taskCode,
                                      String startLocationCode, String endLocationCode, String calculationStatus,
                                      LocalDateTime startTime, LocalDateTime endTime) {
        return baseMapper.selectPage(page, orderCode, taskCode, startLocationCode, endLocationCode, calculationStatus, startTime, endTime);
    }

    @Override
    public RateCalculation findByCalculationCode(String calculationCode) {
        return baseMapper.selectByCalculationCode(calculationCode);
    }

    @Override
    public List<RateCalculation> findByOrderCode(String orderCode) {
        return baseMapper.selectByOrderCode(orderCode);
    }

    @Override
    public List<RateCalculation> findByTaskCode(String taskCode) {
        return baseMapper.selectByTaskCode(taskCode);
    }

    @Override
    public List<RateCalculation> findByRoute(String startLocationCode, String endLocationCode) {
        return baseMapper.selectByRoute(startLocationCode, endLocationCode);
    }

    @Override
    public List<RateCalculation> findByTimeRange(LocalDateTime startTime, LocalDateTime endTime) {
        return baseMapper.selectByTimeRange(startTime, endTime);
    }

    @Override
    public List<RateCalculation> findFailedCalculations() {
        return baseMapper.selectFailedCalculations();
    }

    @Override
    public Long countByConditions(LocalDateTime startTime, LocalDateTime endTime, String calculationStatus) {
        return baseMapper.countByConditions(startTime, endTime, calculationStatus);
    }

    @Override
    public RateCalculation calculateFreight(String orderCode, String taskCode, String startLocationCode,
                                           String endLocationCode, BigDecimal distance, BigDecimal weight,
                                           BigDecimal volume, String vehicleTypeCode, String cargoTypeCode) {
        try {
            // 创建计算记录
            RateCalculation calculation = new RateCalculation();
            calculation.setCalculationCode(generateCalculationCode());
            calculation.setOrderCode(orderCode);
            calculation.setTaskCode(taskCode);
            calculation.setStartLocationCode(startLocationCode);
            calculation.setEndLocationCode(endLocationCode);
            calculation.setDistance(distance);
            calculation.setWeight(weight);
            calculation.setVolume(volume);
            calculation.setVehicleTypeCode(vehicleTypeCode);
            calculation.setCargoTypeCode(cargoTypeCode);
            calculation.setCalculationTime(LocalDateTime.now());

            // 查找适用的费率规则
            List<RateRule> applicableRules = rateRuleService.findByConditions(
                startLocationCode, endLocationCode, vehicleTypeCode, cargoTypeCode, null, "ENABLED"
            );

            if (applicableRules.isEmpty()) {
                calculation.setCalculationStatus("FAILED");
                calculation.setRemark("未找到适用的费率规则");
                save(calculation);
                return calculation;
            }

            // 选择优先级最高的规则
            RateRule selectedRule = applicableRules.stream()
                .min((r1, r2) -> Integer.compare(r1.getPriority(), r2.getPriority()))
                .orElse(applicableRules.get(0));

            calculation.setUsedRuleCode(selectedRule.getRuleCode());

            // 计算基础运费
            BigDecimal baseFreight = calculateBaseFreight(selectedRule, distance, weight, volume);
            calculation.setBaseFreight(baseFreight);

            // 计算附加费用
            BigDecimal additionalFee = calculateAdditionalFee(selectedRule, distance, weight, volume);
            calculation.setAdditionalFee(additionalFee);

            // 计算特殊时段费用
            BigDecimal specialTimeFee = calculateSpecialTimeFee(selectedRule);
            calculation.setSpecialTimeFee(specialTimeFee);

            // 计算节假日费用
            BigDecimal holidayFee = calculateHolidayFee(selectedRule);
            calculation.setHolidayFee(holidayFee);

            // 计算总费用
            BigDecimal totalAmount = baseFreight.add(additionalFee).add(specialTimeFee).add(holidayFee);
            
            // 应用最小/最大费用限制
            if (selectedRule.getMinAmount() != null && totalAmount.compareTo(selectedRule.getMinAmount()) < 0) {
                totalAmount = selectedRule.getMinAmount();
            }
            if (selectedRule.getMaxAmount() != null && totalAmount.compareTo(selectedRule.getMaxAmount()) > 0) {
                totalAmount = selectedRule.getMaxAmount();
            }

            calculation.setTotalAmount(totalAmount);
            calculation.setCalculationStatus("SUCCESS");

            // 保存计算记录
            save(calculation);
            return calculation;

        } catch (Exception e) {
            RateCalculation failedCalculation = new RateCalculation();
            failedCalculation.setCalculationCode(generateCalculationCode());
            failedCalculation.setOrderCode(orderCode);
            failedCalculation.setTaskCode(taskCode);
            failedCalculation.setStartLocationCode(startLocationCode);
            failedCalculation.setEndLocationCode(endLocationCode);
            failedCalculation.setDistance(distance);
            failedCalculation.setWeight(weight);
            failedCalculation.setVolume(volume);
            failedCalculation.setVehicleTypeCode(vehicleTypeCode);
            failedCalculation.setCargoTypeCode(cargoTypeCode);
            failedCalculation.setCalculationTime(LocalDateTime.now());
            failedCalculation.setCalculationStatus("FAILED");
            failedCalculation.setRemark("计算失败: " + e.getMessage());
            save(failedCalculation);
            return failedCalculation;
        }
    }

    @Override
    public RateCalculation recalculateFreight(String calculationCode) {
        RateCalculation originalCalculation = findByCalculationCode(calculationCode);
        if (originalCalculation == null) {
            throw new RuntimeException("计算记录不存在: " + calculationCode);
        }

        return calculateFreight(
            originalCalculation.getOrderCode(),
            originalCalculation.getTaskCode(),
            originalCalculation.getStartLocationCode(),
            originalCalculation.getEndLocationCode(),
            originalCalculation.getDistance(),
            originalCalculation.getWeight(),
            originalCalculation.getVolume(),
            originalCalculation.getVehicleTypeCode(),
            originalCalculation.getCargoTypeCode()
        );
    }

    @Override
    public String generateCalculationCode() {
        return "CALC_" + System.currentTimeMillis();
    }

    /**
     * 计算基础运费
     */
    private BigDecimal calculateBaseFreight(RateRule rule, BigDecimal distance, BigDecimal weight, BigDecimal volume) {
        BigDecimal baseRate = rule.getBaseRate();
        String rateUnit = rule.getRateUnit();

        switch (rateUnit) {
            case "PER_KM":
                return baseRate.multiply(distance != null ? distance : BigDecimal.ZERO);
            case "PER_TON":
                return baseRate.multiply(weight != null ? weight : BigDecimal.ZERO);
            case "PER_CUBIC":
                return baseRate.multiply(volume != null ? volume : BigDecimal.ZERO);
            case "PER_ORDER":
                return baseRate;
            default:
                return BigDecimal.ZERO;
        }
    }

    /**
     * 计算附加费用
     */
    private BigDecimal calculateAdditionalFee(RateRule rule, BigDecimal distance, BigDecimal weight, BigDecimal volume) {
        // 这里可以实现更复杂的附加费用计算逻辑
        return BigDecimal.ZERO;
    }

    /**
     * 计算特殊时段费用
     */
    private BigDecimal calculateSpecialTimeFee(RateRule rule) {
        if (rule.getSpecialTimeRate() != null) {
            return rule.getSpecialTimeRate();
        }
        return BigDecimal.ZERO;
    }

    /**
     * 计算节假日费用
     */
    private BigDecimal calculateHolidayFee(RateRule rule) {
        if (rule.getHolidayRate() != null) {
            return rule.getHolidayRate();
        }
        return BigDecimal.ZERO;
    }
}
