package com.itheima.pinda.billing.service;

import com.itheima.pinda.DTO.OrderDTO;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 价格计算服务接口
 */
public interface PriceService {

    /**
     * 计算订单价格
     * @param orderDTO 订单信息
     * @return 价格详情
     */
    Map<String, Object> calculateOrderPrice(OrderDTO orderDTO);

    BigDecimal calculateBaseFreight(BigDecimal distance, BigDecimal weight, BigDecimal volume);

    BigDecimal calculateWeightFee(BigDecimal weight);

    BigDecimal calculateVolumeFee(BigDecimal volume);

    BigDecimal calculateDistanceFee(BigDecimal distance);

    BigDecimal calculateSpecialServiceFee(String serviceType, BigDecimal baseAmount);

    BigDecimal calculateInsuranceFee(BigDecimal insuranceAmount);

    BigDecimal calculatePackagingFee(String packagingType, Integer quantity);

    BigDecimal calculateFuelSurcharge(BigDecimal baseAmount);

    BigDecimal calculateRegionalSurcharge(String senderRegion, String receiverRegion, BigDecimal baseAmount);

    BigDecimal calculateUrgencyFee(String urgencyLevel, BigDecimal baseAmount);

    BigDecimal applyCustomerDiscount(BigDecimal totalAmount, String customerId);

    BigDecimal applyCoupon(BigDecimal totalAmount, String couponCode);

    Map<String, Object> getPriceDetail(OrderDTO orderDTO);

    boolean validatePriceCalculationParams(OrderDTO orderDTO);

    Map<String, Object> getPriceRule(String ruleType);

    boolean updatePriceRule(String ruleType, Map<String, Object> ruleData);

    Map<String, Object> batchCalculatePrice(List<OrderDTO> orderDTOs);

    BigDecimal estimatePrice(BigDecimal distance, BigDecimal weight);
}
