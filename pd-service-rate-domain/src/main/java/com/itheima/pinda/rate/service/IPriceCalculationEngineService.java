package com.itheima.pinda.rate.service;

import com.itheima.pinda.rate.dto.PriceCalculationRequest;
import com.itheima.pinda.rate.dto.PriceCalculationResult;
import com.itheima.pinda.rate.entity.RateRule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 价格计算引擎服务接口
 * 提供核心的价格计算逻辑
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
public interface IPriceCalculationEngineService {

    /**
     * 计算订单价格
     * 
     * @param request 价格计算请求
     * @return 价格计算结果
     */
    PriceCalculationResult calculatePrice(PriceCalculationRequest request);

    /**
     * 根据价格模板计算订单价格
     * 
     * @param request 价格计算请求
     * @param templateId 价格模板ID
     * @return 价格计算结果
     */
    PriceCalculationResult calculatePriceByTemplate(PriceCalculationRequest request, String templateId);

    /**
     * 计算基础运费
     * 
     * @param request 价格计算请求
     * @return 基础运费
     */
    BigDecimal calculateBaseFreight(PriceCalculationRequest request);

    /**
     * 计算距离费用
     * 
     * @param request 价格计算请求
     * @return 距离费用
     */
    BigDecimal calculateDistanceFee(PriceCalculationRequest request);

    /**
     * 计算重量费用
     * 
     * @param request 价格计算请求
     * @return 重量费用
     */
    BigDecimal calculateWeightFee(PriceCalculationRequest request);

    /**
     * 计算体积费用
     * 
     * @param request 价格计算请求
     * @return 体积费用
     */
    BigDecimal calculateVolumeFee(PriceCalculationRequest request);

    /**
     * 计算特殊要求费用
     * 
     * @param request 价格计算请求
     * @return 特殊要求费用
     */
    BigDecimal calculateSpecialRequirementFee(PriceCalculationRequest request);

    /**
     * 计算加急费用
     * 
     * @param request 价格计算请求
     * @return 加急费用
     */
    BigDecimal calculateUrgentFee(PriceCalculationRequest request);

    /**
     * 计算燃油附加费
     * 
     * @param request 价格计算请求
     * @return 燃油附加费
     */
    BigDecimal calculateFuelSurcharge(PriceCalculationRequest request);

    /**
     * 计算服务费
     * 
     * @param request 价格计算请求
     * @return 服务费
     */
    BigDecimal calculateServiceFee(PriceCalculationRequest request);

    /**
     * 计算保险费
     * 
     * @param request 价格计算请求
     * @return 保险费
     */
    BigDecimal calculateInsuranceFee(PriceCalculationRequest request);

    /**
     * 计算包装费
     * 
     * @param request 价格计算请求
     * @return 包装费
     */
    BigDecimal calculatePackagingFee(PriceCalculationRequest request);

    /**
     * 应用客户等级优惠
     * 
     * @param totalPrice 总价格
     * @param customerLevel 客户等级
     * @return 优惠后的价格
     */
    BigDecimal applyCustomerDiscount(BigDecimal totalPrice, Integer customerLevel);

    /**
     * 应用地区差异定价
     * 
     * @param basePrice 基础价格
     * @param startLocationCode 起始地点编码
     * @param endLocationCode 目的地点编码
     * @return 调整后的价格
     */
    BigDecimal applyRegionalPricing(BigDecimal basePrice, String startLocationCode, String endLocationCode);

    /**
     * 应用季节性价格调整
     * 
     * @param basePrice 基础价格
     * @return 调整后的价格
     */
    BigDecimal applySeasonalPricing(BigDecimal basePrice);

    /**
     * 获取适用的费率规则
     * 
     * @param request 价格计算请求
     * @return 适用的费率规则列表
     */
    List<RateRule> getApplicableRateRules(PriceCalculationRequest request);

    /**
     * 验证价格计算参数
     * 
     * @param request 价格计算请求
     * @return 验证结果
     */
    Map<String, Object> validateCalculationParams(PriceCalculationRequest request);

    /**
     * 获取价格计算规则
     * 
     * @param request 价格计算请求
     * @return 价格计算规则
     */
    String getPriceCalculationRules(PriceCalculationRequest request);

    /**
     * 重新计算订单价格
     * 
     * @param orderId 订单ID
     * @param request 新的价格计算请求
     * @return 重新计算后的价格
     */
    PriceCalculationResult recalculateOrderPrice(String orderId, PriceCalculationRequest request);

    /**
     * 批量计算多个订单价格
     * 
     * @param requests 价格计算请求列表
     * @return 批量计算结果
     */
    List<PriceCalculationResult> batchCalculatePrices(List<PriceCalculationRequest> requests);

    /**
     * 获取价格计算引擎状态
     * 
     * @return 引擎状态信息
     */
    Map<String, Object> getEngineStatus();
}
