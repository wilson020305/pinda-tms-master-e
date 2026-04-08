package com.itheima.pinda.rate.service.impl;

import com.itheima.pinda.rate.dto.PriceCalculationRequest;
import com.itheima.pinda.rate.dto.PriceCalculationResult;
import com.itheima.pinda.rate.entity.PriceCalculationRecord;
import com.itheima.pinda.rate.entity.PriceTemplate;
import com.itheima.pinda.rate.entity.RateCalculation;
import com.itheima.pinda.rate.entity.RateRule;
import com.itheima.pinda.rate.entity.SpecialRate;
import com.itheima.pinda.rate.service.IPriceCalculationEngineService;
import com.itheima.pinda.rate.service.IPriceTemplateService;
import com.itheima.pinda.rate.service.IRateCalculationService;
import com.itheima.pinda.rate.service.IRateRuleService;
import com.itheima.pinda.rate.service.ISpecialRateService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 价格计算引擎服务实现类
 * 提供完整的物流运输价格计算功能，包括基础运费、附加费用、优惠折扣等
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
@Slf4j
@Service
public class PriceCalculationEngineServiceImpl implements IPriceCalculationEngineService {

    // ==================== 依赖注入 ====================
    
    @Autowired
    private IRateRuleService rateRuleService;

    @Autowired
    private ISpecialRateService specialRateService;

    @Autowired
    private IRateCalculationService rateCalculationService;

    @Autowired
    private IPriceTemplateService priceTemplateService;

    // ==================== 默认费率配置 ====================
    
    /** 默认距离费率：每公里2.5元 */
    private static final BigDecimal DEFAULT_DISTANCE_RATE = new BigDecimal("2.5");
    
    /** 默认重量费率：每吨500元 */
    private static final BigDecimal DEFAULT_WEIGHT_RATE = new BigDecimal("500");
    
    /** 默认体积费率：每立方米300元 */
    private static final BigDecimal DEFAULT_VOLUME_RATE = new BigDecimal("300");
    
    /** 默认燃油费率：每公里0.3元 */
    private static final BigDecimal DEFAULT_FUEL_RATE = new BigDecimal("0.3");
    
    /** 默认服务费率：10% */
    private static final BigDecimal DEFAULT_SERVICE_RATE = new BigDecimal("0.1");
    
    /** 默认保险费率：0.2% */
    private static final BigDecimal DEFAULT_INSURANCE_RATE = new BigDecimal("0.002");
    
    /** 默认上门取件基础费用 */
    private static final BigDecimal DEFAULT_PICKUP_BASE_FEE = new BigDecimal("50");
    
    /** 默认上门派送基础费用 */
    private static final BigDecimal DEFAULT_DELIVERY_BASE_FEE = new BigDecimal("30");
    
    /** 默认代收货款基础手续费 */
    private static final BigDecimal DEFAULT_COD_BASE_FEE = new BigDecimal("10");
    
    /** 默认签回单费用 */
    private static final BigDecimal DEFAULT_RETURN_RECEIPT_FEE = new BigDecimal("15");
    
    /** 默认短信通知费用 */
    private static final BigDecimal DEFAULT_SMS_FEE = new BigDecimal("2");
    
    /** 默认邮件通知费用 */
    private static final BigDecimal DEFAULT_EMAIL_FEE = new BigDecimal("1");
    
    /** 夜间取件额外费用 */
    private static final BigDecimal NIGHT_PICKUP_EXTRA_FEE = new BigDecimal("20");
    
    /** 节假日基础费用 */
    private static final BigDecimal HOLIDAY_BASE_FEE = new BigDecimal("50");

    // ==================== 费率规则配置 ====================
    
    /** 特殊要求费率配置 */
    private static final Map<Integer, BigDecimal> SPECIAL_REQUIREMENT_RATES;
    
    /** 加急等级费率配置 */
    private static final Map<Integer, BigDecimal> URGENT_LEVEL_RATES;
    
    /** 客户等级优惠费率配置 */
    private static final Map<Integer, BigDecimal> CUSTOMER_DISCOUNT_RATES;
    
    /** 包装类型费率配置 */
    private static final Map<Integer, BigDecimal> PACKAGING_TYPE_RATES;
    
    static {
        // 初始化费率配置
        SPECIAL_REQUIREMENT_RATES = new HashMap<>();
        SPECIAL_REQUIREMENT_RATES.put(1, new BigDecimal("0.3"));  // 易碎品 30%
        SPECIAL_REQUIREMENT_RATES.put(2, new BigDecimal("0.5"));  // 冷藏品 50%
        SPECIAL_REQUIREMENT_RATES.put(3, new BigDecimal("0.8"));  // 危险品 80%
        SPECIAL_REQUIREMENT_RATES.put(4, new BigDecimal("0.4"));  // 生鲜品 40%
        
        URGENT_LEVEL_RATES = new HashMap<>();
        URGENT_LEVEL_RATES.put(1, new BigDecimal("0.2"));  // 普通加急 20%
        URGENT_LEVEL_RATES.put(2, new BigDecimal("0.5"));  // 特急 50%
        URGENT_LEVEL_RATES.put(3, new BigDecimal("0.8"));  // 超急 80%
        
        CUSTOMER_DISCOUNT_RATES = new HashMap<>();
        CUSTOMER_DISCOUNT_RATES.put(2, new BigDecimal("0.05")); // VIP客户 5%优惠
        CUSTOMER_DISCOUNT_RATES.put(3, new BigDecimal("0.1"));  // 企业客户 10%优惠
        
        PACKAGING_TYPE_RATES = new HashMap<>();
        PACKAGING_TYPE_RATES.put(2, new BigDecimal("0.1"));  // 精美包装 10%
        PACKAGING_TYPE_RATES.put(3, new BigDecimal("0.3"));  // 特殊包装 30%
    }

    // ==================== 核心价格计算方法 ====================

    @Override
    public PriceCalculationResult calculatePrice(PriceCalculationRequest request) {
        log.info("开始计算订单价格，订单编码：{}", request.getOrderCode());
        
        long startTime = System.currentTimeMillis();
        
        try {
            // 验证参数
            Map<String, Object> validationResult = validateCalculationParams(request);
            if (!(Boolean) validationResult.get("valid")) {
                throw new IllegalArgumentException("价格计算参数验证失败：" + validationResult.get("message"));
            }

            // 获取适用的费率规则
            List<RateRule> applicableRules = getApplicableRateRules(request);
            
            // 计算各项基础费用
            BigDecimal baseFreight = calculateBaseFreight(request);
            BigDecimal distanceFee = calculateDistanceFee(request);
            BigDecimal weightFee = calculateWeightFee(request);
            BigDecimal volumeFee = calculateVolumeFee(request);
            BigDecimal specialRequirementFee = calculateSpecialRequirementFee(request);
            BigDecimal urgentFee = calculateUrgentFee(request);
            BigDecimal fuelSurcharge = calculateFuelSurcharge(request);
            BigDecimal serviceFee = calculateServiceFee(request);
            BigDecimal insuranceFee = calculateInsuranceFee(request);
            BigDecimal packagingFee = calculatePackagingFee(request);

            // 计算基础总费用
            BigDecimal baseTotal = baseFreight.add(distanceFee).add(weightFee).add(volumeFee)
                    .add(specialRequirementFee).add(urgentFee).add(fuelSurcharge)
                    .add(serviceFee).add(insuranceFee).add(packagingFee);

            // 应用客户等级优惠
            BigDecimal customerDiscount = applyCustomerDiscount(baseTotal, request.getCustomerLevel());
            BigDecimal afterCustomerDiscount = baseTotal.subtract(customerDiscount);

            // 应用地区差异定价
            BigDecimal regionalAdjustment = applyRegionalPricing(afterCustomerDiscount, 
                    request.getStartLocationCode(), request.getEndLocationCode());
            BigDecimal afterRegionalAdjustment = afterCustomerDiscount.add(regionalAdjustment);

            // 应用季节性价格调整
            BigDecimal seasonalAdjustment = applySeasonalPricing(afterRegionalAdjustment);
            BigDecimal afterSeasonalAdjustment = afterRegionalAdjustment.add(seasonalAdjustment);

            // 计算特殊时段和节假日费用
            BigDecimal specialTimeFee = calculateSpecialTimeFee(request);
            BigDecimal holidayFee = calculateHolidayFee(request);
            BigDecimal additionalFee = specialTimeFee.add(holidayFee);

            // 计算最终总费用
            BigDecimal totalAmount = afterSeasonalAdjustment.add(additionalFee);

            // 构建计算结果
            PriceCalculationResult result = buildCalculationResult(request, baseFreight, distanceFee, weightFee, 
                    volumeFee, specialRequirementFee, urgentFee, fuelSurcharge, serviceFee, insuranceFee, 
                    packagingFee, customerDiscount, regionalAdjustment, seasonalAdjustment, specialTimeFee, 
                    holidayFee, additionalFee, totalAmount, applicableRules);

            // 保存计算记录
            saveCalculationRecord(request, result, System.currentTimeMillis() - startTime);

            log.info("订单价格计算完成，订单编码：{}，总费用：{}，耗时：{}ms", 
                    request.getOrderCode(), totalAmount, System.currentTimeMillis() - startTime);
            return result;

        } catch (Exception e) {
            log.error("订单价格计算失败，订单编码：{}", request.getOrderCode(), e);
            throw new RuntimeException("价格计算失败：" + e.getMessage(), e);
        }
    }

    @Override
    public PriceCalculationResult calculatePriceByTemplate(PriceCalculationRequest request, String templateId) {
        log.info("使用价格模板计算价格，模板ID：{}", templateId);
        
        if (StringUtils.hasText(templateId)) {
            PriceTemplate template = priceTemplateService.getById(templateId);
            if (template != null && template.getStatus() == 1) {
                // 使用模板的费率进行计算
                return calculatePriceWithTemplate(request, template);
            }
        }
        
        // 如果没有指定模板或模板不存在，使用默认计算
        return calculatePrice(request);
    }

    /**
     * 使用价格模板计算价格
     */
    private PriceCalculationResult calculatePriceWithTemplate(PriceCalculationRequest request, PriceTemplate template) {
        log.info("使用价格模板计算价格，模板名称：{}", template.getTemplateName());
        
        // 根据模板的费率配置进行计算
        BigDecimal baseFreight = template.getBaseFreight() != null ? template.getBaseFreight() : BigDecimal.ZERO;
        BigDecimal distanceFee = template.getDistanceRate() != null ? 
            request.getDistance().multiply(template.getDistanceRate()).setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
        BigDecimal weightFee = template.getWeightRate() != null ? 
            request.getWeight().multiply(template.getWeightRate()).setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
        BigDecimal volumeFee = template.getVolumeRate() != null ? 
            request.getVolume().multiply(template.getVolumeRate()).setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
        
        // 计算基础总费用
        BigDecimal baseTotal = baseFreight.add(distanceFee).add(weightFee).add(volumeFee);
        
        // 应用模板的优惠和调整
        BigDecimal customerDiscount = template.getCustomerDiscountRate() != null ? 
            baseTotal.multiply(template.getCustomerDiscountRate()).setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
        BigDecimal afterCustomerDiscount = baseTotal.subtract(customerDiscount);
        
        BigDecimal regionalAdjustment = template.getRegionalAdjustmentRate() != null ? 
            afterCustomerDiscount.multiply(template.getRegionalAdjustmentRate()).setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
        BigDecimal afterRegionalAdjustment = afterCustomerDiscount.add(regionalAdjustment);
        
        BigDecimal seasonalAdjustment = template.getSeasonalAdjustmentRate() != null ? 
            afterRegionalAdjustment.multiply(template.getSeasonalAdjustmentRate()).setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
        BigDecimal afterSeasonalAdjustment = afterRegionalAdjustment.add(seasonalAdjustment);
        
        // 构建计算结果
        PriceCalculationResult result = new PriceCalculationResult();
        result.setCalculationCode(generateCalculationCode());
        result.setOrderCode(request.getOrderCode());
        result.setTaskCode(request.getTaskCode());
        result.setTemplateId(template.getId().toString());
        result.setTemplateName(template.getTemplateName());
        result.setBaseFreight(baseFreight);
        result.setDistanceFee(distanceFee);
        result.setWeightFee(weightFee);
        result.setVolumeFee(volumeFee);
        result.setCustomerDiscount(customerDiscount);
        result.setRegionalAdjustment(regionalAdjustment);
        result.setSeasonalAdjustment(seasonalAdjustment);
        result.setTotalAmount(afterSeasonalAdjustment);
        result.setCalculationTime(LocalDateTime.now());
        result.setCalculationStatus("SUCCESS");
        result.setRemark("使用价格模板计算成功");
        
        return result;
    }

    // ==================== 各项费用计算方法 ====================

    @Override
    public BigDecimal calculateBaseFreight(PriceCalculationRequest request) {
        // 基础运费 = 距离 × 基础费率
        BigDecimal baseRate = getBaseRate(request);
        return request.getDistance().multiply(baseRate).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal calculateDistanceFee(PriceCalculationRequest request) {
        // 距离费用 = 距离 × 距离费率
        BigDecimal distanceRate = getDistanceRate(request);
        return request.getDistance().multiply(distanceRate).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal calculateWeightFee(PriceCalculationRequest request) {
        // 重量费用 = 重量 × 重量费率
        BigDecimal weightRate = getWeightRate(request);
        return request.getWeight().multiply(weightRate).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal calculateVolumeFee(PriceCalculationRequest request) {
        // 体积费用 = 体积 × 体积费率
        BigDecimal volumeRate = getVolumeRate(request);
        return request.getVolume().multiply(volumeRate).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal calculateSpecialRequirementFee(PriceCalculationRequest request) {
        if (request.getSpecialRequirement() == null || request.getSpecialRequirement() == 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal baseAmount = request.getDistance().multiply(DEFAULT_DISTANCE_RATE);
        BigDecimal specialRate = getSpecialRequirementRate(request.getSpecialRequirement());
        return baseAmount.multiply(specialRate).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal calculateUrgentFee(PriceCalculationRequest request) {
        if (request.getIsUrgent() == null || request.getIsUrgent() == 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal baseAmount = request.getDistance().multiply(DEFAULT_DISTANCE_RATE);
        BigDecimal urgentRate = getUrgentRate(request.getIsUrgent());
        return baseAmount.multiply(urgentRate).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal calculateFuelSurcharge(PriceCalculationRequest request) {
        // 燃油附加费 = 距离 × 燃油费率
        return request.getDistance().multiply(DEFAULT_FUEL_RATE).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal calculateServiceFee(PriceCalculationRequest request) {
        // 服务费 = 基础运费 × 服务费率
        BigDecimal baseFreight = calculateBaseFreight(request);
        return baseFreight.multiply(DEFAULT_SERVICE_RATE).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal calculateInsuranceFee(PriceCalculationRequest request) {
        if (request.getDeclaredValue() == null || request.getDeclaredValue().compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        // 保险费 = 申报价值 × 保险费率
        return request.getDeclaredValue().multiply(DEFAULT_INSURANCE_RATE).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal calculatePackagingFee(PriceCalculationRequest request) {
        if (request.getPackagingType() == null || request.getPackagingType() == 1) {
            return BigDecimal.ZERO; // 普通包装免费
        }

        BigDecimal baseAmount = request.getWeight().multiply(new BigDecimal("100")); // 每公斤100元基础
        BigDecimal packagingRate = getPackagingRate(request.getPackagingType());
        return baseAmount.multiply(packagingRate).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * 计算上门取件费用
     */
    private BigDecimal calculatePickupServiceFee(PriceCalculationRequest request) {
        if (request.getIsPickupService() == null || request.getIsPickupService() == 0) {
            return BigDecimal.ZERO;
        }
        
        // 基础取件费用
        BigDecimal basePickupFee = DEFAULT_PICKUP_BASE_FEE;
        
        // 根据距离增加费用
        if (request.getDistance().compareTo(new BigDecimal("10")) > 0) {
            BigDecimal extraDistance = request.getDistance().subtract(new BigDecimal("10"));
            BigDecimal extraFee = extraDistance.multiply(new BigDecimal("2")); // 超出10公里每公里2元
            basePickupFee = basePickupFee.add(extraFee);
        }
        
        return basePickupFee.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * 计算上门派送费用
     */
    private BigDecimal calculateDeliveryServiceFee(PriceCalculationRequest request) {
        if (request.getIsDeliveryService() == null || request.getIsDeliveryService() == 0) {
            return BigDecimal.ZERO;
        }
        
        // 基础派送费用
        BigDecimal baseDeliveryFee = DEFAULT_DELIVERY_BASE_FEE;
        
        // 根据重量增加费用
        if (request.getWeight().compareTo(new BigDecimal("1")) > 0) {
            BigDecimal extraWeight = request.getWeight().subtract(new BigDecimal("1"));
            BigDecimal extraFee = extraWeight.multiply(new BigDecimal("20")); // 超出1吨每吨20元
            baseDeliveryFee = baseDeliveryFee.add(extraFee);
        }
        
        return baseDeliveryFee.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * 计算代收货款手续费
     */
    private BigDecimal calculateCodServiceFee(PriceCalculationRequest request) {
        if (request.getIsCodService() == null || request.getIsCodService() == 0) {
            return BigDecimal.ZERO;
        }
        
        if (request.getCodAmount() == null || request.getCodAmount().compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        
        // 代收货款手续费：基础费用 + 金额比例
        BigDecimal baseFee = DEFAULT_COD_BASE_FEE;
        BigDecimal percentageFee = request.getCodAmount().multiply(new BigDecimal("0.01")); // 1%
        
        return baseFee.add(percentageFee).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * 计算签回单费用
     */
    private BigDecimal calculateReturnReceiptFee(PriceCalculationRequest request) {
        if (request.getIsReturnReceipt() == null || request.getIsReturnReceipt() == 0) {
            return BigDecimal.ZERO;
        }
        
        // 签回单费用
        return DEFAULT_RETURN_RECEIPT_FEE.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * 计算短信通知费用
     */
    private BigDecimal calculateSmsNotificationFee(PriceCalculationRequest request) {
        if (request.getIsSmsNotification() == null || request.getIsSmsNotification() == 0) {
            return BigDecimal.ZERO;
        }
        
        // 短信通知费用
        return DEFAULT_SMS_FEE.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * 计算邮件通知费用
     */
    private BigDecimal calculateEmailNotificationFee(PriceCalculationRequest request) {
        if (request.getIsEmailNotification() == null || request.getIsEmailNotification() == 0) {
            return BigDecimal.ZERO;
        }
        
        // 邮件通知费用
        return DEFAULT_EMAIL_FEE.setScale(2, RoundingMode.HALF_UP);
    }

    // ==================== 优惠和调整方法 ====================

    @Override
    public BigDecimal applyCustomerDiscount(BigDecimal totalPrice, Integer customerLevel) {
        if (customerLevel == null || customerLevel == 1) {
            return BigDecimal.ZERO; // 普通客户无优惠
        }

        BigDecimal discountRate = getCustomerDiscountRate(customerLevel);
        return totalPrice.multiply(discountRate).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal applyRegionalPricing(BigDecimal basePrice, String startLocationCode, String endLocationCode) {
        // TODO: 实现地区差异定价逻辑
        // 可以根据起始地和目的地的经济水平、运输难度等因素调整价格
        return BigDecimal.ZERO;
    }

    @Override
    public BigDecimal applySeasonalPricing(BigDecimal basePrice) {
        // TODO: 实现季节性价格调整逻辑
        // 可以根据淡旺季、节假日等因素调整价格
        return BigDecimal.ZERO;
    }

    /**
     * 应用阶梯定价
     */
    private BigDecimal applyTierPricing(BigDecimal baseAmount, List<RateRule> rules) {
        if (rules == null || rules.isEmpty()) {
            return baseAmount;
        }
        
        // 查找适用的阶梯定价规则
        for (RateRule rule : rules) {
            if ("TIER".equals(rule.getRuleType()) && StringUtils.hasText(rule.getTierRules())) {
                // TODO: 解析阶梯定价规则JSON并应用
                log.info("应用阶梯定价规则：{}", rule.getRuleCode());
            }
        }
        
        return baseAmount;
    }

    /**
     * 应用特殊时段定价
     */
    private BigDecimal applySpecialTimePricing(BigDecimal baseAmount, List<RateRule> rules) {
        if (rules == null || rules.isEmpty()) {
            return baseAmount;
        }
        
        LocalTime currentTime = LocalTime.now();
        
        for (RateRule rule : rules) {
            if ("TIME".equals(rule.getRuleType()) && 
                StringUtils.hasText(rule.getSpecialTimeStart()) && 
                StringUtils.hasText(rule.getSpecialTimeEnd())) {
                
                try {
                    LocalTime startTime = LocalTime.parse(rule.getSpecialTimeStart());
                    LocalTime endTime = LocalTime.parse(rule.getSpecialTimeEnd());
                    
                    if (isTimeInRange(currentTime, startTime, endTime)) {
                        BigDecimal specialRate = rule.getSpecialTimeRate();
                        if (specialRate != null) {
                            return baseAmount.multiply(specialRate).setScale(2, RoundingMode.HALF_UP);
                        }
                    }
                } catch (Exception e) {
                    log.warn("解析特殊时段规则失败：{}", rule.getRuleCode(), e);
                }
            }
        }
        
        return baseAmount;
    }

    /**
     * 判断时间是否在指定范围内
     */
    private boolean isTimeInRange(LocalTime currentTime, LocalTime startTime, LocalTime endTime) {
        if (startTime.isBefore(endTime)) {
            // 同一天内的时间段
            return !currentTime.isBefore(startTime) && !currentTime.isAfter(endTime);
        } else {
            // 跨天的时间段
            return !currentTime.isBefore(startTime) || !currentTime.isAfter(endTime);
        }
    }

    /**
     * 应用节假日定价
     */
    private BigDecimal applyHolidayPricing(BigDecimal baseAmount, List<RateRule> rules) {
        if (rules == null || rules.isEmpty()) {
            return baseAmount;
        }
        
        LocalDate currentDate = LocalDate.now();
        
        for (RateRule rule : rules) {
            if ("HOLIDAY".equals(rule.getRuleType())) {
                // TODO: 检查当前日期是否为节假日
                if (isHoliday(currentDate)) {
                    BigDecimal holidayRate = rule.getHolidayRate();
                    if (holidayRate != null) {
                        return baseAmount.multiply(holidayRate).setScale(2, RoundingMode.HALF_UP);
                    }
                }
            }
        }
        
        return baseAmount;
    }

    /**
     * 判断是否为节假日
     */
    private boolean isHoliday(LocalDate date) {
        // TODO: 实现节假日判断逻辑
        // 可以通过配置或调用外部服务来判断
        return false;
    }

    // ==================== 辅助和工具方法 ====================

    @Override
    public List<RateRule> getApplicableRateRules(PriceCalculationRequest request) {
        List<RateRule> applicableRules = new ArrayList<>();

        // 根据路线查询费率规则
        if (StringUtils.hasText(request.getStartLocationCode()) && StringUtils.hasText(request.getEndLocationCode())) {
            List<RateRule> routeRules = rateRuleService.findByRoute(request.getStartLocationCode(), request.getEndLocationCode());
            applicableRules.addAll(routeRules);
        }

        // 根据车型查询费率规则
        if (StringUtils.hasText(request.getVehicleTypeCode())) {
            List<RateRule> vehicleRules = rateRuleService.findByVehicleType(request.getVehicleTypeCode());
            applicableRules.addAll(vehicleRules);
        }

        // 根据货物类型查询费率规则
        if (StringUtils.hasText(request.getCargoTypeCode())) {
            List<RateRule> cargoRules = rateRuleService.findByCargoType(request.getCargoTypeCode());
            applicableRules.addAll(cargoRules);
        }

        // 按优先级排序
        return applicableRules.stream()
                .filter(rule -> "ENABLED".equals(rule.getRuleStatus()))
                .sorted(Comparator.comparing(RateRule::getPriority))
                .collect(Collectors.toList());
    }

    @Override
    public Map<String, Object> validateCalculationParams(PriceCalculationRequest request) {
        Map<String, Object> result = new HashMap<>();
        
        if (request == null) {
            result.put("valid", false);
            result.put("message", "请求参数不能为空");
            return result;
        }

        if (!StringUtils.hasText(request.getStartLocationCode())) {
            result.put("valid", false);
            result.put("message", "起始地点编码不能为空");
            return result;
        }

        if (!StringUtils.hasText(request.getEndLocationCode())) {
            result.put("valid", false);
            result.put("message", "目的地点编码不能为空");
            return result;
        }

        if (request.getDistance() == null || request.getDistance().compareTo(BigDecimal.ZERO) <= 0) {
            result.put("valid", false);
            result.put("message", "距离必须大于0");
            return result;
        }

        if (request.getWeight() == null || request.getWeight().compareTo(BigDecimal.ZERO) <= 0) {
            result.put("valid", false);
            result.put("message", "重量必须大于0");
            return result;
        }

        if (request.getVolume() == null || request.getVolume().compareTo(BigDecimal.ZERO) <= 0) {
            result.put("valid", false);
            result.put("message", "体积必须大于0");
            return result;
        }

        result.put("valid", true);
        result.put("message", "参数验证通过");
        return result;
    }

    // ==================== 批量计算和状态管理方法 ====================

    @Override
    public String getPriceCalculationRules(PriceCalculationRequest request) {
        List<RateRule> applicableRules = getApplicableRateRules(request);
        return buildCalculationRulesDescription(applicableRules);
    }

    @Override
    public PriceCalculationResult recalculateOrderPrice(String orderId, PriceCalculationRequest request) {
        log.info("重新计算订单价格，订单ID：{}", orderId);
        
        // 验证订单是否存在
        if (!StringUtils.hasText(orderId)) {
            throw new IllegalArgumentException("订单ID不能为空");
        }
        
        // 使用新的请求参数重新计算
        PriceCalculationResult result = calculatePrice(request);
        result.setRemark("订单价格重新计算");
        
        log.info("订单价格重新计算完成，订单ID：{}，新总费用：{}", orderId, result.getTotalAmount());
        return result;
    }

    @Override
    public List<PriceCalculationResult> batchCalculatePrices(List<PriceCalculationRequest> requests) {
        log.info("开始批量计算价格，订单数量：{}", requests.size());
        
        List<PriceCalculationResult> results = new ArrayList<>();
        
        for (PriceCalculationRequest request : requests) {
            try {
                PriceCalculationResult result = calculatePrice(request);
                results.add(result);
            } catch (Exception e) {
                log.error("批量计算价格失败，订单编码：{}", request.getOrderCode(), e);
                
                // 创建失败结果
                PriceCalculationResult errorResult = new PriceCalculationResult();
                errorResult.setCalculationCode(generateCalculationCode());
                errorResult.setOrderCode(request.getOrderCode());
                errorResult.setCalculationStatus("FAILED");
                errorResult.setErrorMessage("价格计算失败：" + e.getMessage());
                errorResult.setCalculationTime(LocalDateTime.now());
                results.add(errorResult);
            }
        }
        
        log.info("批量计算价格完成，成功：{}，失败：{}", 
                results.stream().filter(r -> "SUCCESS".equals(r.getCalculationStatus())).count(),
                results.stream().filter(r -> "FAILED".equals(r.getCalculationStatus())).count());
        
        return results;
    }

    @Override
    public Map<String, Object> getEngineStatus() {
        Map<String, Object> status = new HashMap<>();
        
        try {
            // 获取总计算次数
            Long totalCalculations = getTotalCalculations();
            
            // 获取成功率
            BigDecimal successRate = getSuccessRate();
            
            // 获取引擎运行时间
            long uptime = System.currentTimeMillis() - getStartTime();
            
            // 获取内存使用情况
            Runtime runtime = Runtime.getRuntime();
            long totalMemory = runtime.totalMemory();
            long freeMemory = runtime.freeMemory();
            long usedMemory = totalMemory - freeMemory;
            
            status.put("engineStatus", "RUNNING");
            status.put("totalCalculations", totalCalculations);
            status.put("successRate", successRate);
            status.put("uptime", uptime);
            status.put("memoryUsage", createMemoryUsageMap(totalMemory, usedMemory, freeMemory));
            status.put("lastUpdateTime", LocalDateTime.now());
            
        } catch (Exception e) {
            log.error("获取引擎状态失败", e);
            status.put("engineStatus", "ERROR");
            status.put("errorMessage", e.getMessage());
        }
        
        return status;
    }

    /**
     * 创建内存使用情况Map
     */
    private Map<String, Object> createMemoryUsageMap(long totalMemory, long usedMemory, long freeMemory) {
        Map<String, Object> memoryUsage = new HashMap<>();
        memoryUsage.put("total", totalMemory);
        memoryUsage.put("used", usedMemory);
        memoryUsage.put("free", freeMemory);
        return memoryUsage;
    }

    // ==================== 结果构建和记录保存方法 ====================

    /**
     * 构建计算结果
     */
    private PriceCalculationResult buildCalculationResult(PriceCalculationRequest request, BigDecimal baseFreight, BigDecimal distanceFee, BigDecimal weightFee, 
                    BigDecimal volumeFee, BigDecimal specialRequirementFee, BigDecimal urgentFee, BigDecimal fuelSurcharge, BigDecimal serviceFee, BigDecimal insuranceFee, 
                    BigDecimal packagingFee, BigDecimal customerDiscount, BigDecimal regionalAdjustment, BigDecimal seasonalAdjustment, BigDecimal specialTimeFee, 
                    BigDecimal holidayFee, BigDecimal additionalFee, BigDecimal totalAmount, List<RateRule> applicableRules) {
        PriceCalculationResult result = new PriceCalculationResult();
        result.setCalculationCode(generateCalculationCode());
        result.setOrderCode(request.getOrderCode());
        result.setTaskCode(request.getTaskCode());
        result.setBaseFreight(baseFreight);
        result.setDistanceFee(distanceFee);
        result.setWeightFee(weightFee);
        result.setVolumeFee(volumeFee);
        result.setSpecialRequirementFee(specialRequirementFee);
        result.setUrgentFee(urgentFee);
        result.setFuelSurcharge(fuelSurcharge);
        result.setServiceFee(serviceFee);
        result.setInsuranceFee(insuranceFee);
        result.setPackagingFee(packagingFee);
        result.setCustomerDiscount(customerDiscount);
        result.setRegionalAdjustment(regionalAdjustment);
        result.setSeasonalAdjustment(seasonalAdjustment);
        result.setSpecialTimeFee(specialTimeFee);
        result.setHolidayFee(holidayFee);
        result.setAdditionalFee(additionalFee);
        result.setTotalAmount(totalAmount);
        result.setUsedRuleCodes(getUsedRuleCode(applicableRules));
        result.setCalculationDetails(buildCalculationDetails(request, applicableRules).toString());
        result.setCalculationTime(LocalDateTime.now());
        result.setCalculationStatus("SUCCESS");
        result.setRemark("价格计算成功");
        return result;
    }

    /**
     * 保存计算记录
     */
    private void saveCalculationRecord(PriceCalculationRequest request, PriceCalculationResult result, long duration) {
        try {
            RateCalculation calculation = new RateCalculation();
            calculation.setCalculationCode(result.getCalculationCode());
            calculation.setOrderCode(result.getOrderCode());
            calculation.setTaskCode(result.getTaskCode());
            calculation.setStartLocationCode(request.getStartLocationCode());
            calculation.setStartLocationName(request.getStartLocationName());
            calculation.setEndLocationCode(request.getEndLocationCode());
            calculation.setEndLocationName(request.getEndLocationName());
            calculation.setDistance(request.getDistance());
            calculation.setWeight(request.getWeight());
            calculation.setVolume(request.getVolume());
            calculation.setVehicleTypeCode(request.getVehicleTypeCode());
            calculation.setVehicleTypeName(request.getVehicleTypeName());
            calculation.setCargoTypeCode(request.getCargoTypeCode());
            calculation.setCargoTypeName(request.getCargoTypeName());
            calculation.setBaseFreight(result.getBaseFreight());
            calculation.setAdditionalFee(result.getAdditionalFee());
            calculation.setSpecialTimeFee(result.getSpecialTimeFee());
            calculation.setHolidayFee(result.getHolidayFee());
            calculation.setTotalAmount(result.getTotalAmount());
            calculation.setUsedRuleCode(result.getUsedRuleCodes());
            calculation.setCalculationDetails(result.getCalculationDetails().toString());
            calculation.setCalculationTime(result.getCalculationTime());
            calculation.setCalculationStatus(result.getCalculationStatus());
            calculation.setRemark(result.getRemark());
            // calculation.setCalculationDuration(duration); // 添加计算耗时

            rateCalculationService.save(calculation);
        } catch (Exception e) {
            log.warn("保存计算记录失败", e);
        }
    }

    // ==================== 统计和监控方法 ====================

    /**
     * 获取引擎启动时间
     */
    private long getStartTime() {
        // 这里可以使用静态变量记录启动时间，或者从配置中读取
        return System.currentTimeMillis() - 3600000; // 假设启动1小时
    }

    /**
     * 获取总计算次数
     */
    private Long getTotalCalculations() {
        // TODO: 实现获取总计算次数的逻辑
        return 0L;
    }

    /**
     * 获取成功率
     */
    private BigDecimal getSuccessRate() {
        // TODO: 实现获取成功率的逻辑
        return new BigDecimal("100.0");
    }

    // ==================== 扩展功能方法 ====================

    /**
     * 验证价格模板配置
     */
    public boolean validatePriceTemplate(String templateId) {
        if (!StringUtils.hasText(templateId)) {
            return false;
        }
        
        PriceTemplate template = priceTemplateService.getById(templateId);
        if (template == null) {
            return false;
        }
        
        return priceTemplateService.validateTemplate(template);
    }

    /**
     * 获取价格计算历史记录
     */
    public List<PriceCalculationRecord> getCalculationHistory(String orderCode, LocalDateTime startTime, LocalDateTime endTime) {
        // TODO: 实现查询计算历史记录的逻辑
        return new ArrayList<>();
    }

    /**
     * 导出价格计算报表
     */
    public byte[] exportCalculationReport(LocalDateTime startTime, LocalDateTime endTime) {
        // TODO: 实现导出价格计算报表的逻辑
        return new byte[0];
    }

    /**
     * 清理过期的计算记录
     */
    public void cleanupExpiredRecords(int daysToKeep) {
        // TODO: 实现清理过期记录的逻辑
        log.info("清理过期计算记录，保留天数：{}", daysToKeep);
    }

    /**
     * 计算特殊时段费用
     */
    private BigDecimal calculateSpecialTimeFee(PriceCalculationRequest request) {
        // 根据请求中的特殊时段信息计算费用
        if (request.getPickupTime() != null) {
            LocalTime pickupTime = request.getPickupTime().toLocalTime();
            // 夜间取件费用（22:00-06:00）
            if (pickupTime.isAfter(LocalTime.of(22, 0)) || pickupTime.isBefore(LocalTime.of(6, 0))) {
                return NIGHT_PICKUP_EXTRA_FEE;
            }
        }
        return BigDecimal.ZERO;
    }

    /**
     * 计算节假日费用
     */
    private BigDecimal calculateHolidayFee(PriceCalculationRequest request) {
        LocalDate currentDate = LocalDate.now();
        if (isHoliday(currentDate)) {
            // 节假日基础费用
            return HOLIDAY_BASE_FEE;
        }
        return BigDecimal.ZERO;
    }

    /**
     * 生成计算编码
     */
    private String generateCalculationCode() {
        return "CALC" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 8);
    }

    /**
     * 获取基础费率
     */
    private BigDecimal getBaseRate(PriceCalculationRequest request) {
        // 优先使用价格模板的费率
        if (StringUtils.hasText(request.getPriceTemplateId())) {
            PriceTemplate template = priceTemplateService.getById(request.getPriceTemplateId());
            if (template != null && template.getBaseFreight() != null) {
                return template.getBaseFreight();
            }
        }
        
        // 使用默认费率
        return DEFAULT_DISTANCE_RATE;
    }

    /**
     * 获取距离费率
     */
    private BigDecimal getDistanceRate(PriceCalculationRequest request) {
        // 优先使用价格模板的费率
        if (StringUtils.hasText(request.getPriceTemplateId())) {
            PriceTemplate template = priceTemplateService.getById(request.getPriceTemplateId());
            if (template != null && template.getDistanceRate() != null) {
                return template.getDistanceRate();
            }
        }
        
        // 使用默认费率
        return DEFAULT_DISTANCE_RATE;
    }

    /**
     * 获取重量费率
     */
    private BigDecimal getWeightRate(PriceCalculationRequest request) {
        // 优先使用价格模板的费率
        if (StringUtils.hasText(request.getPriceTemplateId())) {
            PriceTemplate template = priceTemplateService.getById(request.getPriceTemplateId());
            if (template != null && template.getWeightRate() != null) {
                return template.getWeightRate();
            }
        }
        
        // 使用默认费率
        return DEFAULT_WEIGHT_RATE;
    }

    /**
     * 获取体积费率
     */
    private BigDecimal getVolumeRate(PriceCalculationRequest request) {
        // 优先使用价格模板的费率
        if (StringUtils.hasText(request.getPriceTemplateId())) {
            PriceTemplate template = priceTemplateService.getById(request.getPriceTemplateId());
            if (template != null && template.getVolumeRate() != null) {
                return template.getVolumeRate();
            }
        }
        
        // 使用默认费率
        return DEFAULT_VOLUME_RATE;
    }

    /**
     * 获取特殊要求费率
     */
    private BigDecimal getSpecialRequirementRate(Integer specialRequirement) {
        return SPECIAL_REQUIREMENT_RATES.getOrDefault(specialRequirement, BigDecimal.ZERO);
    }

    /**
     * 获取加急费率
     */
    private BigDecimal getUrgentRate(Integer isUrgent) {
        return URGENT_LEVEL_RATES.getOrDefault(isUrgent, BigDecimal.ZERO);
    }

    /**
     * 获取客户等级优惠率
     */
    private BigDecimal getCustomerDiscountRate(Integer customerLevel) {
        return CUSTOMER_DISCOUNT_RATES.getOrDefault(customerLevel, BigDecimal.ZERO);
    }

    /**
     * 获取包装费率
     */
    private BigDecimal getPackagingRate(Integer packagingType) {
        return PACKAGING_TYPE_RATES.getOrDefault(packagingType, BigDecimal.ZERO);
    }

    /**
     * 获取使用的费率规则编码
     */
    private String getUsedRuleCode(List<RateRule> rules) {
        if (rules == null || rules.isEmpty()) {
            return "DEFAULT";
        }
        return rules.stream()
                .map(RateRule::getRuleCode)
                .collect(Collectors.joining(","));
    }

    /**
     * 构建计算详情
     */
    private Map<String, Object> buildCalculationDetails(PriceCalculationRequest request, List<RateRule> rules) {
        Map<String, Object> details = new HashMap<>();
        details.put("calculationMethod", "标准计算");
        details.put("applicableRules", rules.stream().map(RateRule::getRuleCode).collect(Collectors.toList()));
        details.put("calculationParams", request);
        details.put("calculationTime", LocalDateTime.now());
        return details;
    }

    /**
     * 构建计算规则描述
     */
    private String buildCalculationRulesDescription(List<RateRule> rules) {
        if (rules == null || rules.isEmpty()) {
            return "使用默认费率规则";
        }
        return rules.stream()
                .map(rule -> rule.getRuleName() + "(" + rule.getRuleCode() + ")")
                .collect(Collectors.joining(", "));
    }
}
