package com.itheima.pinda.rate.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.base.entity.SuperEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 价格计算记录实体
 * 用于记录每次价格计算的详细信息
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_price_calculation_record")
@ApiModel(value = "PriceCalculationRecord", description = "价格计算记录")
public class PriceCalculationRecord extends SuperEntity<Long> {

    @ApiModelProperty("计算记录编码")
    @NotBlank(message = "计算记录编码不能为空")
    private String calculationCode;

    @ApiModelProperty("订单编码")
    private String orderCode;

    @ApiModelProperty("任务编码")
    private String taskCode;

    @ApiModelProperty("价格模板ID")
    private String templateId;

    @ApiModelProperty("起始地点编码")
    private String startLocationCode;

    @ApiModelProperty("目的地点编码")
    private String endLocationCode;

    @ApiModelProperty("距离(公里)")
    private BigDecimal distance;

    @ApiModelProperty("重量(吨)")
    private BigDecimal weight;

    @ApiModelProperty("体积(立方米)")
    private BigDecimal volume;

    @ApiModelProperty("车型编码")
    private String vehicleTypeCode;

    @ApiModelProperty("货物类型编码")
    private String cargoTypeCode;

    @ApiModelProperty("客户等级")
    private Integer customerLevel;

    @ApiModelProperty("是否加急")
    private Integer isUrgent;

    @ApiModelProperty("特殊要求")
    private Integer specialRequirement;

    @ApiModelProperty("包装类型")
    private Integer packagingType;

    @ApiModelProperty("申报价值")
    private BigDecimal declaredValue;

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

    @ApiModelProperty("总费用")
    private BigDecimal totalAmount;

    @ApiModelProperty("使用的费率规则编码")
    private String usedRuleCodes;

    @ApiModelProperty("计算详情(JSON格式)")
    private String calculationDetails;

    @ApiModelProperty("计算状态：SUCCESS-成功，FAILED-失败")
    @NotBlank(message = "计算状态不能为空")
    private String calculationStatus;

    @ApiModelProperty("错误信息")
    private String errorMessage;

    @ApiModelProperty("计算时间")
    private LocalDateTime calculationTime;

    @ApiModelProperty("计算耗时(毫秒)")
    private Long calculationDuration;

    @ApiModelProperty("备注")
    private String remark;
}
