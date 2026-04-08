package com.itheima.pinda.DTO;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 价格计算数据传输对象
 * 
 * @author TMS开发团队
 * @since 2025-08-17
 */
@Data
@ApiModel(value = "PriceCalculationDTO", description = "价格计算数据传输对象")
public class PriceCalculationDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("发货地址")
    private String senderAddress;

    @ApiModelProperty("收货地址")
    private String receiverAddress;

    @ApiModelProperty("发货省份ID")
    private String senderProvinceId;

    @ApiModelProperty("发货城市ID")
    private String senderCityId;

    @ApiModelProperty("发货区县ID")
    private String senderCountyId;

    @ApiModelProperty("收货省份ID")
    private String receiverProvinceId;

    @ApiModelProperty("收货城市ID")
    private String receiverCityId;

    @ApiModelProperty("收货区县ID")
    private String receiverCountyId;

    @ApiModelProperty("距离（公里）")
    private BigDecimal distance;

    @ApiModelProperty("货物重量（公斤）")
    private BigDecimal weight;

    @ApiModelProperty("货物体积（立方米）")
    private BigDecimal volume;

    @ApiModelProperty("货物数量")
    private Integer quantity;

    @ApiModelProperty("货物类型")
    private String cargoType;

    @ApiModelProperty("货物名称")
    private String cargoName;

    @ApiModelProperty("货物描述")
    private String cargoDescription;

    @ApiModelProperty("服务类型")
    private String serviceType;

    @ApiModelProperty("包装类型")
    private String packagingType;

    @ApiModelProperty("保价金额")
    private BigDecimal insuranceAmount;

    @ApiModelProperty("紧急程度")
    private String urgencyLevel;

    @ApiModelProperty("特殊要求")
    private String specialRequirements;

    @ApiModelProperty("客户ID")
    private String customerId;

    @ApiModelProperty("客户等级")
    private String customerLevel;

    @ApiModelProperty("优惠券代码")
    private String couponCode;

    @ApiModelProperty("是否会员")
    private Boolean isMember;

    @ApiModelProperty("订单类型")
    private String orderType;

    @ApiModelProperty("取件类型")
    private String pickupType;

    @ApiModelProperty("付款方式")
    private String paymentMethod;

    @ApiModelProperty("发票类型")
    private String invoiceType;

    @ApiModelProperty("是否需要包装")
    private Boolean needPackaging;

    @ApiModelProperty("是否需要保价")
    private Boolean needInsurance;

    @ApiModelProperty("是否加急")
    private Boolean isUrgent;

    @ApiModelProperty("预计取件时间")
    private String estimatedPickupTime;

    @ApiModelProperty("预计送达时间")
    private String estimatedDeliveryTime;

    @ApiModelProperty("备注")
    private String remark;
}
