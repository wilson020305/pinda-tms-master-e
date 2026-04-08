package com.itheima.pinda.rate.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 价格计算结果DTO
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
@Data
@ApiModel(value = "PriceCalculationResult", description = "价格计算结果")
public class PriceCalculationResult {

    @ApiModelProperty("计算记录编码")
    private String calculationCode;

    @ApiModelProperty("订单编码")
    private String orderCode;

    @ApiModelProperty("任务编码")
    private String taskCode;

    @ApiModelProperty("价格模板ID")
    private String templateId;

    @ApiModelProperty("价格模板名称")
    private String templateName;

    @ApiModelProperty("基础运费")
    private BigDecimal baseFreight;

    @ApiModelProperty("距离费用")
    private BigDecimal distanceFee;

    @ApiModelProperty("重量费用")
    private BigDecimal weightFee;

    @ApiModelProperty("体积费用")
    private BigDecimal volumeFee;

    @ApiModelProperty("特殊要求费用")
    private BigDecimal specialRequirementFee;

    @ApiModelProperty("加急费用")
    private BigDecimal urgentFee;

    @ApiModelProperty("燃油附加费")
    private BigDecimal fuelSurcharge;

    @ApiModelProperty("服务费")
    private BigDecimal serviceFee;

    @ApiModelProperty("保险费")
    private BigDecimal insuranceFee;

    @ApiModelProperty("包装费")
    private BigDecimal packagingFee;

    @ApiModelProperty("上门取件费")
    private BigDecimal pickupServiceFee;

    @ApiModelProperty("上门派送费")
    private BigDecimal deliveryServiceFee;

    @ApiModelProperty("代收货款手续费")
    private BigDecimal codServiceFee;

    @ApiModelProperty("签回单费")
    private BigDecimal returnReceiptFee;

    @ApiModelProperty("短信通知费")
    private BigDecimal smsNotificationFee;

    @ApiModelProperty("邮件通知费")
    private BigDecimal emailNotificationFee;

    @ApiModelProperty("客户等级优惠")
    private BigDecimal customerDiscount;

    @ApiModelProperty("地区调整费用")
    private BigDecimal regionalAdjustment;

    @ApiModelProperty("季节性调整费用")
    private BigDecimal seasonalAdjustment;

    @ApiModelProperty("特殊时段费用")
    private BigDecimal specialTimeFee;

    @ApiModelProperty("节假日费用")
    private BigDecimal holidayFee;

    @ApiModelProperty("附加费用")
    private BigDecimal additionalFee;

    @ApiModelProperty("费用小计")
    private BigDecimal subtotal;

    @ApiModelProperty("总费用")
    private BigDecimal totalAmount;

    @ApiModelProperty("使用的费率规则编码")
    private String usedRuleCodes;

    @ApiModelProperty("费率规则详情")
    private List<Map<String, Object>> rateRuleDetails;

    @ApiModelProperty("计算详情")
    private String calculationDetails;

    @ApiModelProperty("计算状态：SUCCESS-成功，FAILED-失败")
    private String calculationStatus;

    @ApiModelProperty("错误信息")
    private String errorMessage;

    @ApiModelProperty("计算时间")
    private LocalDateTime calculationTime;

    @ApiModelProperty("计算耗时(毫秒)")
    private Long calculationDuration;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("费用明细列表")
    private List<FeeDetail> feeDetails;

    @ApiModelProperty("优惠信息列表")
    private List<DiscountInfo> discountInfos;

    @ApiModelProperty("调整信息列表")
    private List<AdjustmentInfo> adjustmentInfos;

    /**
     * 费用明细
     */
    @Data
    public static class FeeDetail {
        @ApiModelProperty("费用类型")
        private String feeType;

        @ApiModelProperty("费用名称")
        private String feeName;

        @ApiModelProperty("费用金额")
        private BigDecimal amount;

        @ApiModelProperty("费率")
        private BigDecimal rate;

        @ApiModelProperty("计费单位")
        private String unit;

        @ApiModelProperty("计费数量")
        private BigDecimal quantity;

        @ApiModelProperty("计算公式")
        private String formula;

        @ApiModelProperty("备注")
        private String remark;
    }

    /**
     * 优惠信息
     */
    @Data
    public static class DiscountInfo {
        @ApiModelProperty("优惠类型")
        private String discountType;

        @ApiModelProperty("优惠名称")
        private String discountName;

        @ApiModelProperty("优惠金额")
        private BigDecimal discountAmount;

        @ApiModelProperty("优惠比例")
        private BigDecimal discountRate;

        @ApiModelProperty("优惠条件")
        private String discountCondition;

        @ApiModelProperty("备注")
        private String remark;
    }

    /**
     * 调整信息
     */
    @Data
    public static class AdjustmentInfo {
        @ApiModelProperty("调整类型")
        private String adjustmentType;

        @ApiModelProperty("调整名称")
        private String adjustmentName;

        @ApiModelProperty("调整金额")
        private BigDecimal adjustmentAmount;

        @ApiModelProperty("调整比例")
        private BigDecimal adjustmentRate;

        @ApiModelProperty("调整原因")
        private String adjustmentReason;

        @ApiModelProperty("备注")
        private String remark;
    }
}
