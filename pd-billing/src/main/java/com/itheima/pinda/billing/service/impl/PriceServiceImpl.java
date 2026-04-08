package com.itheima.pinda.billing.service.impl;

import com.itheima.pinda.DTO.OrderDTO;
import com.itheima.pinda.billing.service.PriceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 价格计算服务实现类
 * 迁移自 pd-aggregation
 */
@Slf4j
@Service
public class PriceServiceImpl implements PriceService {

    // 价格计算常量
    private static final BigDecimal BASE_FREIGHT = new BigDecimal("10.00"); // 基础运费
    private static final BigDecimal WEIGHT_RATE = new BigDecimal("2.00"); // 重量费率：每公斤2元
    private static final BigDecimal VOLUME_RATE = new BigDecimal("100.00"); // 体积费率：每立方米100元
    private static final BigDecimal DISTANCE_RATE = new BigDecimal("0.50"); // 距离费率：每公里0.5元
    private static final BigDecimal FUEL_SURCHARGE_RATE = new BigDecimal("0.05"); // 燃油附加费率：5%
    private static final BigDecimal INSURANCE_RATE = new BigDecimal("0.003"); // 保价费率：0.3%

    @Override
    public Map<String, Object> calculateOrderPrice(OrderDTO orderDTO) {
        log.info("开始计算订单价格，订单信息：{}", orderDTO);
        
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 验证参数
            if (!validatePriceCalculationParams(orderDTO)) {
                result.put("success", false);
                result.put("message", "价格计算参数验证失败");
                return result;
            }

            // 计算各项费用
            BigDecimal baseFreight = calculateBaseFreight(orderDTO.getDistance(), orderDTO.getWeight(), orderDTO.getVolume());
            BigDecimal weightFee = calculateWeightFee(orderDTO.getWeight());
            BigDecimal volumeFee = calculateVolumeFee(orderDTO.getVolume());
            BigDecimal distanceFee = calculateDistanceFee(orderDTO.getDistance());
            BigDecimal specialServiceFee = calculateSpecialServiceFee(orderDTO.getCargoType(), baseFreight);
            BigDecimal insuranceFee = BigDecimal.ZERO; // 暂时简化
            BigDecimal packagingFee = calculatePackagingFee("standard", orderDTO.getQuantity());
            BigDecimal fuelSurcharge = calculateFuelSurcharge(baseFreight);

            // 计算总费用
            BigDecimal totalAmount = baseFreight
                .add(weightFee)
                .add(volumeFee)
                .add(distanceFee)
                .add(specialServiceFee)
                .add(insuranceFee)
                .add(packagingFee)
                .add(fuelSurcharge);

            // 应用客户折扣
            if (orderDTO.getMemberId() != null) {
                totalAmount = applyCustomerDiscount(totalAmount, orderDTO.getMemberId());
            }

            // 设置计算结果
            result.put("success", true);
            result.put("baseFreight", baseFreight);
            result.put("weightFee", weightFee);
            result.put("volumeFee", volumeFee);
            result.put("distanceFee", distanceFee);
            result.put("specialServiceFee", specialServiceFee);
            result.put("insuranceFee", insuranceFee);
            result.put("packagingFee", packagingFee);
            result.put("fuelSurcharge", fuelSurcharge);
            result.put("amount", totalAmount.setScale(2, RoundingMode.HALF_UP));
            result.put("calculationTime", System.currentTimeMillis());

            log.info("价格计算完成，总费用：{}", totalAmount);
        } catch (Exception e) {
            log.error("价格计算失败", e);
            result.put("success", false);
            result.put("message", "价格计算失败: " + e.getMessage());
        }

        return result;
    }

    @Override
    public BigDecimal calculateBaseFreight(BigDecimal distance, BigDecimal weight, BigDecimal volume) {
        // 基础运费计算逻辑
        BigDecimal baseAmount = BASE_FREIGHT;
        
        // 根据重量和体积调整基础运费
        if (weight != null && weight.compareTo(BigDecimal.ZERO) > 0) {
            if (weight.compareTo(new BigDecimal("5")) > 0) {
                baseAmount = baseAmount.add(new BigDecimal("5"));
            }
        }
        
        if (volume != null && volume.compareTo(BigDecimal.ZERO) > 0) {
            if (volume.compareTo(new BigDecimal("0.1")) > 0) {
                baseAmount = baseAmount.add(new BigDecimal("10"));
            }
        }
        
        return baseAmount;
    }

    @Override
    public BigDecimal calculateWeightFee(BigDecimal weight) {
        if (weight == null || weight.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        
        // 首重1公斤免费，超出部分按费率计算
        BigDecimal chargeableWeight = weight.subtract(BigDecimal.ONE);
        if (chargeableWeight.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        
        return chargeableWeight.multiply(WEIGHT_RATE);
    }

    @Override
    public BigDecimal calculateVolumeFee(BigDecimal volume) {
        if (volume == null || volume.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        
        // 体积费用计算
        return volume.multiply(VOLUME_RATE);
    }

    @Override
    public BigDecimal calculateDistanceFee(BigDecimal distance) {
        if (distance == null || distance.compareTo(BigDecimal.ZERO) <= 0) {
            // 如果没有距离信息，使用默认距离费用
            return new BigDecimal("5.00");
        }
        
        // 距离费用计算
        return distance.multiply(DISTANCE_RATE);
    }

    @Override
    public BigDecimal calculateSpecialServiceFee(String serviceType, BigDecimal baseAmount) {
        if (serviceType == null || baseAmount == null) {
            return BigDecimal.ZERO;
        }
        
        // 根据服务类型计算特殊服务费
        switch (serviceType.toLowerCase()) {
            case "urgent":
            case "express":
                return baseAmount.multiply(new BigDecimal("0.2")); // 加急服务20%
            case "fragile":
                return baseAmount.multiply(new BigDecimal("0.1")); // 易碎品10%
            case "dangerous":
                return baseAmount.multiply(new BigDecimal("0.3")); // 危险品30%
            case "cold_chain":
                return baseAmount.multiply(new BigDecimal("0.25")); // 冷链25%
            default:
                return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal calculateInsuranceFee(BigDecimal insuranceAmount) {
        if (insuranceAmount == null || insuranceAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        
        // 保价费用计算
        return insuranceAmount.multiply(INSURANCE_RATE);
    }

    @Override
    public BigDecimal calculatePackagingFee(String packagingType, Integer quantity) {
        if (quantity == null || quantity <= 0) {
            return BigDecimal.ZERO;
        }
        
        BigDecimal unitFee = BigDecimal.ZERO;
        
        // 根据包装类型计算费用
        switch (packagingType.toLowerCase()) {
            case "standard":
                unitFee = new BigDecimal("2.00");
                break;
            case "premium":
                unitFee = new BigDecimal("5.00");
                break;
            case "special":
                unitFee = new BigDecimal("10.00");
                break;
            default:
                unitFee = new BigDecimal("1.00");
                break;
        }
        
        return unitFee.multiply(new BigDecimal(quantity));
    }

    @Override
    public BigDecimal calculateFuelSurcharge(BigDecimal baseAmount) {
        if (baseAmount == null || baseAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        
        // 燃油附加费计算
        return baseAmount.multiply(FUEL_SURCHARGE_RATE);
    }

    @Override
    public BigDecimal calculateRegionalSurcharge(String senderRegion, String receiverRegion, BigDecimal baseAmount) {
        if (baseAmount == null || baseAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        
        // 地区附加费计算（简化处理）
        if ("remote".equals(senderRegion) || "remote".equals(receiverRegion)) {
            return baseAmount.multiply(new BigDecimal("0.1")); // 偏远地区10%
        }
        
        return BigDecimal.ZERO;
    }

    @Override
    public BigDecimal calculateUrgencyFee(String urgencyLevel, BigDecimal baseAmount) {
        if (baseAmount == null || baseAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        
        // 时效费用计算
        switch (urgencyLevel.toLowerCase()) {
            case "same_day":
                return baseAmount.multiply(new BigDecimal("0.5")); // 当日达50%
            case "next_day":
                return baseAmount.multiply(new BigDecimal("0.3")); // 次日达30%
            case "express":
                return baseAmount.multiply(new BigDecimal("0.2")); // 加急20%
            default:
                return BigDecimal.ZERO;
        }
    }

    @Override
    public BigDecimal applyCustomerDiscount(BigDecimal totalAmount, String customerId) {
        if (totalAmount == null || totalAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return totalAmount;
        }
        
        // 客户折扣计算（简化处理）
        // 实际应该查询客户等级和折扣率
        BigDecimal discountRate = new BigDecimal("0.95"); // 默认95折
        
        return totalAmount.multiply(discountRate);
    }

    @Override
    public BigDecimal applyCoupon(BigDecimal totalAmount, String couponCode) {
        if (totalAmount == null || totalAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return totalAmount;
        }
        
        // 优惠券计算（简化处理）
        if ("DISCOUNT10".equals(couponCode)) {
            return totalAmount.subtract(new BigDecimal("10"));
        }
        
        return totalAmount;
    }

    @Override
    public Map<String, Object> getPriceDetail(OrderDTO orderDTO) {
        return calculateOrderPrice(orderDTO);
    }

    @Override
    public boolean validatePriceCalculationParams(OrderDTO orderDTO) {
        if (orderDTO == null) {
            return false;
        }
        
        if (orderDTO.getWeight() == null || orderDTO.getWeight().compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        
        if (orderDTO.getQuantity() == null || orderDTO.getQuantity() <= 0) {
            return false;
        }
        
        return true;
    }

    @Override
    public Map<String, Object> getPriceRule(String ruleType) {
        Map<String, Object> rule = new HashMap<>();
        rule.put("ruleType", ruleType);
        rule.put("baseFreight", BASE_FREIGHT);
        rule.put("weightRate", WEIGHT_RATE);
        rule.put("volumeRate", VOLUME_RATE);
        rule.put("distanceRate", DISTANCE_RATE);
        return rule;
    }

    @Override
    public boolean updatePriceRule(String ruleType, Map<String, Object> ruleData) {
        // 价格规则更新（简化处理）
        log.info("更新价格规则，类型：{}，数据：{}", ruleType, ruleData);
        return true;
    }

    @Override
    public Map<String, Object> batchCalculatePrice(List<OrderDTO> orderDTOs) {
        Map<String, Object> result = new HashMap<>();
        
        if (orderDTOs == null || orderDTOs.isEmpty()) {
            result.put("success", false);
            result.put("message", "订单列表为空");
            return result;
        }
        
        Map<String, Object> calculations = new HashMap<>();
        BigDecimal totalAmount = BigDecimal.ZERO;
        
        for (int i = 0; i < orderDTOs.size(); i++) {
            OrderDTO orderDTO = orderDTOs.get(i);
            Map<String, Object> priceResult = calculateOrderPrice(orderDTO);
            calculations.put("order_" + i, priceResult);
            
            if (priceResult.containsKey("amount")) {
                totalAmount = totalAmount.add((BigDecimal) priceResult.get("amount"));
            }
        }
        
        result.put("success", true);
        result.put("calculations", calculations);
        result.put("totalAmount", totalAmount);
        result.put("orderCount", orderDTOs.size());
        
        return result;
    }

    @Override
    public BigDecimal estimatePrice(BigDecimal distance, BigDecimal weight) {
        if (distance == null) {
            distance = new BigDecimal("10"); // 默认10公里
        }
        if (weight == null) {
            weight = new BigDecimal("1"); // 默认1公斤
        }
        
        BigDecimal baseFreight = calculateBaseFreight(distance, weight, null);
        BigDecimal weightFee = calculateWeightFee(weight);
        BigDecimal distanceFee = calculateDistanceFee(distance);
        
        return baseFreight.add(weightFee).add(distanceFee);
    }
}
