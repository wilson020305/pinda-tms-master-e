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
 * 价格模板实体
 * 用于管理不同的价格计算模板
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_price_template")
@ApiModel(value = "PriceTemplate", description = "价格模板")
public class PriceTemplate extends SuperEntity<Long> {

    @ApiModelProperty("模板编码")
    @NotBlank(message = "模板编码不能为空")
    private String templateCode;

    @ApiModelProperty("模板名称")
    @NotBlank(message = "模板名称不能为空")
    private String templateName;

    @ApiModelProperty("模板描述")
    private String description;

    @ApiModelProperty("模板类型：1-标准模板，2-优惠模板，3-特殊模板")
    @NotNull(message = "模板类型不能为空")
    private Integer templateType;

    @ApiModelProperty("基础运费")
    private BigDecimal baseFreight;

    @ApiModelProperty("距离费率(每公里)")
    private BigDecimal distanceRate;

    @ApiModelProperty("重量费率(每吨)")
    private BigDecimal weightRate;

    @ApiModelProperty("体积费率(每立方米)")
    private BigDecimal volumeRate;

    @ApiModelProperty("燃油附加费率")
    private BigDecimal fuelSurchargeRate;

    @ApiModelProperty("服务费率")
    private BigDecimal serviceRate;

    @ApiModelProperty("保险费率")
    private BigDecimal insuranceRate;

    @ApiModelProperty("包装费率")
    private BigDecimal packagingRate;

    @ApiModelProperty("加急费率")
    private BigDecimal urgentRate;

    @ApiModelProperty("特殊要求费率")
    private BigDecimal specialRequirementRate;

    @ApiModelProperty("客户等级优惠率")
    private BigDecimal customerDiscountRate;

    @ApiModelProperty("地区调整率")
    private BigDecimal regionalAdjustmentRate;

    @ApiModelProperty("季节性调整率")
    private BigDecimal seasonalAdjustmentRate;

    @ApiModelProperty("最小费用")
    private BigDecimal minAmount;

    @ApiModelProperty("最大费用")
    private BigDecimal maxAmount;

    @ApiModelProperty("适用地区编码")
    private String applicableRegionCodes;

    @ApiModelProperty("适用客户等级")
    private String applicableCustomerLevels;

    @ApiModelProperty("适用货物类型")
    private String applicableCargoTypes;

    @ApiModelProperty("适用车型")
    private String applicableVehicleTypes;

    @ApiModelProperty("生效开始时间")
    private LocalDateTime effectiveStartTime;

    @ApiModelProperty("生效结束时间")
    private LocalDateTime effectiveEndTime;

    @ApiModelProperty("模板状态：1-启用，0-禁用")
    @NotNull(message = "模板状态不能为空")
    private Integer status;

    @ApiModelProperty("优先级")
    private Integer priority;

    @ApiModelProperty("备注")
    private String remark;
}
