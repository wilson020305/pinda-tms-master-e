package com.itheima.pinda.service;

import com.itheima.pinda.DTO.OrderDTO;
import com.itheima.pinda.DTO.PriceCalculationDTO;

import java.math.BigDecimal;
import java.util.Map;

/**
 * 价格计算服务接口
 * 
 * @author TMS开发团队
 * @since 2025-08-17
 */
public interface IPriceCalculationService {

    /**
     * 计算订单价格
     * 
     * @param orderDTO 订单信息
     * @return 价格计算结果
     */
    Map<String, Object> calculateOrderPrice(OrderDTO orderDTO);

    /**
     * 计算基础运费
     * 
     * @param distance 距离（公里）
     * @param weight 重量（公斤）
     * @param volume 体积（立方米）
     * @return 基础运费
     */
    BigDecimal calculateBaseFreight(BigDecimal distance, BigDecimal weight, BigDecimal volume);

    /**
     * 计算重量费用
     * 
     * @param weight 重量（公斤）
     * @return 重量费用
     */
    BigDecimal calculateWeightFee(BigDecimal weight);

    /**
     * 计算体积费用
     * 
     * @param volume 体积（立方米）
     * @return 体积费用
     */
    BigDecimal calculateVolumeFee(BigDecimal volume);

    /**
     * 计算距离费用
     * 
     * @param distance 距离（公里）
     * @return 距离费用
     */
    BigDecimal calculateDistanceFee(BigDecimal distance);

    /**
     * 计算特殊服务费用
     * 
     * @param serviceType 服务类型
     * @param baseAmount 基础金额
     * @return 特殊服务费用
     */
    BigDecimal calculateSpecialServiceFee(String serviceType, BigDecimal baseAmount);

    /**
     * 计算保价费用
     * 
     * @param insuranceAmount 保价金额
     * @return 保价费用
     */
    BigDecimal calculateInsuranceFee(BigDecimal insuranceAmount);

    /**
     * 计算包装费用
     * 
     * @param packagingType 包装类型
     * @param quantity 数量
     * @return 包装费用
     */
    BigDecimal calculatePackagingFee(String packagingType, Integer quantity);

    /**
     * 计算燃油附加费
     * 
     * @param baseAmount 基础金额
     * @return 燃油附加费
     */
    BigDecimal calculateFuelSurcharge(BigDecimal baseAmount);

    /**
     * 计算地区附加费
     * 
     * @param senderRegion 发货地区
     * @param receiverRegion 收货地区
     * @param baseAmount 基础金额
     * @return 地区附加费
     */
    BigDecimal calculateRegionalSurcharge(String senderRegion, String receiverRegion, BigDecimal baseAmount);

    /**
     * 计算时效费用
     * 
     * @param urgencyLevel 紧急程度
     * @param baseAmount 基础金额
     * @return 时效费用
     */
    BigDecimal calculateUrgencyFee(String urgencyLevel, BigDecimal baseAmount);

    /**
     * 应用客户折扣
     * 
     * @param totalAmount 总金额
     * @param customerId 客户ID
     * @return 折扣后金额
     */
    BigDecimal applyCustomerDiscount(BigDecimal totalAmount, String customerId);

    /**
     * 应用优惠券
     * 
     * @param totalAmount 总金额
     * @param couponCode 优惠券代码
     * @return 优惠后金额
     */
    BigDecimal applyCoupon(BigDecimal totalAmount, String couponCode);

    /**
     * 获取价格计算明细
     * 
     * @param orderDTO 订单信息
     * @return 价格明细
     */
    Map<String, Object> getPriceDetail(OrderDTO orderDTO);

    /**
     * 验证价格计算参数
     * 
     * @param orderDTO 订单信息
     * @return 验证结果
     */
    boolean validatePriceCalculationParams(OrderDTO orderDTO);

    /**
     * 获取价格计算规则
     * 
     * @param ruleType 规则类型
     * @return 规则信息
     */
    Map<String, Object> getPriceRule(String ruleType);

    /**
     * 更新价格计算规则
     * 
     * @param ruleType 规则类型
     * @param ruleData 规则数据
     * @return 更新结果
     */
    boolean updatePriceRule(String ruleType, Map<String, Object> ruleData);

    /**
     * 批量计算价格
     * 
     * @param orderDTOs 订单列表
     * @return 批量计算结果
     */
    Map<String, Object> batchCalculatePrice(java.util.List<OrderDTO> orderDTOs);

    /**
     * 预估价格（快速计算）
     * 
     * @param distance 距离
     * @param weight 重量
     * @return 预估价格
     */
    BigDecimal estimatePrice(BigDecimal distance, BigDecimal weight);
}
