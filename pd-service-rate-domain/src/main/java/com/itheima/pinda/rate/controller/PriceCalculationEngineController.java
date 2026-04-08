package com.itheima.pinda.rate.controller;

import com.itheima.pinda.base.R;
import com.itheima.pinda.rate.dto.PriceCalculationRequest;
import com.itheima.pinda.rate.dto.PriceCalculationResult;
import com.itheima.pinda.rate.service.IPriceCalculationEngineService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

/**
 * 价格计算引擎控制器
 * 提供价格计算的核心接口
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
@Slf4j
@RestController
@RequestMapping("/price-engine")
@Api(tags = "价格计算引擎")
@Validated
public class PriceCalculationEngineController {

    @Autowired
    private IPriceCalculationEngineService priceCalculationEngineService;

    /**
     * 计算订单价格
     * 
     * @param request 价格计算请求
     * @return 价格计算结果
     */
    @ApiOperation("计算订单价格")
    @PostMapping("/calculate")
    public R<PriceCalculationResult> calculatePrice(@Valid @RequestBody PriceCalculationRequest request) {
        try {
            log.info("收到价格计算请求，订单编码：{}", request.getOrderCode());
            PriceCalculationResult result = priceCalculationEngineService.calculatePrice(request);
            return R.success(result);
        } catch (Exception e) {
            log.error("价格计算失败，订单编码：{}", request.getOrderCode(), e);
            return R.fail("价格计算失败：" + e.getMessage());
        }
    }

    /**
     * 根据价格模板计算订单价格
     * 
     * @param request 价格计算请求
     * @param templateId 价格模板ID
     * @return 价格计算结果
     */
    @ApiOperation("根据价格模板计算订单价格")
    @PostMapping("/calculate/template/{templateId}")
    public R<PriceCalculationResult> calculatePriceByTemplate(
            @Valid @RequestBody PriceCalculationRequest request,
            @ApiParam("价格模板ID") @PathVariable String templateId) {
        try {
            log.info("使用价格模板计算价格，模板ID：{}，订单编码：{}", templateId, request.getOrderCode());
            PriceCalculationResult result = priceCalculationEngineService.calculatePriceByTemplate(request, templateId);
            return R.success(result);
        } catch (Exception e) {
            log.error("使用价格模板计算价格失败，模板ID：{}，订单编码：{}", templateId, request.getOrderCode(), e);
            return R.fail("价格计算失败：" + e.getMessage());
        }
    }

    /**
     * 重新计算订单价格
     * 
     * @param orderId 订单ID
     * @param request 新的价格计算请求
     * @return 重新计算后的价格
     */
    @ApiOperation("重新计算订单价格")
    @PostMapping("/recalculate/{orderId}")
    public R<PriceCalculationResult> recalculateOrderPrice(
            @ApiParam("订单ID") @PathVariable String orderId,
            @Valid @RequestBody PriceCalculationRequest request) {
        try {
            log.info("重新计算订单价格，订单ID：{}", orderId);
            PriceCalculationResult result = priceCalculationEngineService.recalculateOrderPrice(orderId, request);
            return R.success(result);
        } catch (Exception e) {
            log.error("重新计算订单价格失败，订单ID：{}", orderId, e);
            return R.fail("重新计算失败：" + e.getMessage());
        }
    }

    /**
     * 批量计算多个订单价格
     * 
     * @param requests 价格计算请求列表
     * @return 批量计算结果
     */
    @ApiOperation("批量计算多个订单价格")
    @PostMapping("/batch-calculate")
    public R<List<PriceCalculationResult>> batchCalculatePrices(@Valid @RequestBody List<PriceCalculationRequest> requests) {
        try {
            log.info("批量计算订单价格，订单数量：{}", requests.size());
            List<PriceCalculationResult> results = priceCalculationEngineService.batchCalculatePrices(requests);
            return R.success(results);
        } catch (Exception e) {
            log.error("批量计算订单价格失败，订单数量：{}", requests.size(), e);
            return R.fail("批量计算失败：" + e.getMessage());
        }
    }

    /**
     * 获取价格计算规则
     * 
     * @param request 价格计算请求
     * @return 价格计算规则
     */
    @ApiOperation("获取价格计算规则")
    @PostMapping("/rules")
    public R<String> getPriceCalculationRules(@Valid @RequestBody PriceCalculationRequest request) {
        try {
            String rules = priceCalculationEngineService.getPriceCalculationRules(request);
            return R.success(rules);
        } catch (Exception e) {
            log.error("获取价格计算规则失败", e);
            return R.fail("获取规则失败：" + e.getMessage());
        }
    }

    /**
     * 验证价格计算参数
     * 
     * @param request 价格计算请求
     * @return 验证结果
     */
    @ApiOperation("验证价格计算参数")
    @PostMapping("/validate")
    public R<Map<String, Object>> validateCalculationParams(@Valid @RequestBody PriceCalculationRequest request) {
        try {
            Map<String, Object> result = priceCalculationEngineService.validateCalculationParams(request);
            return R.success(result);
        } catch (Exception e) {
            log.error("验证价格计算参数失败", e);
            return R.fail("验证失败：" + e.getMessage());
        }
    }

    /**
     * 获取价格计算引擎状态
     * 
     * @return 引擎状态信息
     */
    @ApiOperation("获取价格计算引擎状态")
    @GetMapping("/status")
    public R<Map<String, Object>> getEngineStatus() {
        try {
            Map<String, Object> status = priceCalculationEngineService.getEngineStatus();
            return R.success(status);
        } catch (Exception e) {
            log.error("获取价格计算引擎状态失败", e);
            return R.fail("获取状态失败：" + e.getMessage());
        }
    }

    /**
     * 计算基础运费
     * 
     * @param request 价格计算请求
     * @return 基础运费
     */
    @ApiOperation("计算基础运费")
    @PostMapping("/base-freight")
    public R<Map<String, Object>> calculateBaseFreight(@Valid @RequestBody PriceCalculationRequest request) {
        try {
            var baseFreight = priceCalculationEngineService.calculateBaseFreight(request);
            Map<String, Object> result = Map.of(
                "baseFreight", baseFreight,
                "distance", request.getDistance(),
                "rate", baseFreight.divide(request.getDistance(), 2, java.math.RoundingMode.HALF_UP)
            );
            return R.success(result);
        } catch (Exception e) {
            log.error("计算基础运费失败", e);
            return R.fail("计算失败：" + e.getMessage());
        }
    }

    /**
     * 计算距离费用
     * 
     * @param request 价格计算请求
     * @return 距离费用
     */
    @ApiOperation("计算距离费用")
    @PostMapping("/distance-fee")
    public R<Map<String, Object>> calculateDistanceFee(@Valid @RequestBody PriceCalculationRequest request) {
        try {
            var distanceFee = priceCalculationEngineService.calculateDistanceFee(request);
            Map<String, Object> result = Map.of(
                "distanceFee", distanceFee,
                "distance", request.getDistance(),
                "rate", distanceFee.divide(request.getDistance(), 2, java.math.RoundingMode.HALF_UP)
            );
            return R.success(result);
        } catch (Exception e) {
            log.error("计算距离费用失败", e);
            return R.fail("计算失败：" + e.getMessage());
        }
    }

    /**
     * 计算重量费用
     * 
     * @param request 价格计算请求
     * @return 重量费用
     */
    @ApiOperation("计算重量费用")
    @PostMapping("/weight-fee")
    public R<Map<String, Object>> calculateWeightFee(@Valid @RequestBody PriceCalculationRequest request) {
        try {
            var weightFee = priceCalculationEngineService.calculateWeightFee(request);
            Map<String, Object> result = Map.of(
                "weightFee", weightFee,
                "weight", request.getWeight(),
                "rate", weightFee.divide(request.getWeight(), 2, java.math.RoundingMode.HALF_UP)
            );
            return R.success(result);
        } catch (Exception e) {
            log.error("计算重量费用失败", e);
            return R.fail("计算失败：" + e.getMessage());
        }
    }

    /**
     * 计算体积费用
     * 
     * @param request 价格计算请求
     * @return 体积费用
     */
    @ApiOperation("计算体积费用")
    @PostMapping("/volume-fee")
    public R<Map<String, Object>> calculateVolumeFee(@Valid @RequestBody PriceCalculationRequest request) {
        try {
            var volumeFee = priceCalculationEngineService.calculateVolumeFee(request);
            Map<String, Object> result = Map.of(
                "volumeFee", volumeFee,
                "volume", request.getVolume(),
                "rate", volumeFee.divide(request.getVolume(), 2, java.math.RoundingMode.HALF_UP)
            );
            return R.success(result);
        } catch (Exception e) {
            log.error("计算体积费用失败", e);
            return R.fail("计算失败：" + e.getMessage());
        }
    }

    /**
     * 计算特殊要求费用
     * 
     * @param request 价格计算请求
     * @return 特殊要求费用
     */
    @ApiOperation("计算特殊要求费用")
    @PostMapping("/special-requirement-fee")
    public R<Map<String, Object>> calculateSpecialRequirementFee(@Valid @RequestBody PriceCalculationRequest request) {
        try {
            var specialRequirementFee = priceCalculationEngineService.calculateSpecialRequirementFee(request);
            Map<String, Object> result = Map.of(
                "specialRequirementFee", specialRequirementFee,
                "specialRequirement", request.getSpecialRequirement(),
                "hasSpecialRequirement", request.getSpecialRequirement() != null && request.getSpecialRequirement() > 0
            );
            return R.success(result);
        } catch (Exception e) {
            log.error("计算特殊要求费用失败", e);
            return R.fail("计算失败：" + e.getMessage());
        }
    }

    /**
     * 计算加急费用
     * 
     * @param request 价格计算请求
     * @return 加急费用
     */
    @ApiOperation("计算加急费用")
    @PostMapping("/urgent-fee")
    public R<Map<String, Object>> calculateUrgentFee(@Valid @RequestBody PriceCalculationRequest request) {
        try {
            var urgentFee = priceCalculationEngineService.calculateUrgentFee(request);
            Map<String, Object> result = Map.of(
                "urgentFee", urgentFee,
                "isUrgent", request.getIsUrgent(),
                "hasUrgent", request.getIsUrgent() != null && request.getIsUrgent() > 0
            );
            return R.success(result);
        } catch (Exception e) {
            log.error("计算加急费用失败", e);
            return R.fail("计算失败：" + e.getMessage());
        }
    }

    /**
     * 应用客户等级优惠
     * 
     * @param totalPrice 总价格
     * @param customerLevel 客户等级
     * @return 优惠后的价格
     */
    @ApiOperation("应用客户等级优惠")
    @PostMapping("/customer-discount")
    public R<Map<String, Object>> applyCustomerDiscount(
            @ApiParam("总价格") @RequestParam String totalPrice,
            @ApiParam("客户等级") @RequestParam Integer customerLevel) {
        try {
            var discount = priceCalculationEngineService.applyCustomerDiscount(
                new java.math.BigDecimal(totalPrice), customerLevel);
            Map<String, Object> result = Map.of(
                "originalPrice", totalPrice,
                "discountAmount", discount,
                "finalPrice", new java.math.BigDecimal(totalPrice).subtract(discount),
                "customerLevel", customerLevel
            );
            return R.success(result);
        } catch (Exception e) {
            log.error("应用客户等级优惠失败", e);
            return R.fail("应用优惠失败：" + e.getMessage());
        }
    }
}
