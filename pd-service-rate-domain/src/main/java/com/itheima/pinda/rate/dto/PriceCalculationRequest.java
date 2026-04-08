package com.itheima.pinda.rate.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 价格计算请求DTO
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
@Data
@ApiModel(value = "PriceCalculationRequest", description = "价格计算请求参数")
public class PriceCalculationRequest {

    @ApiModelProperty("订单编码")
    private String orderCode;

    @ApiModelProperty("任务编码")
    private String taskCode;

    @ApiModelProperty("起始地点编码")
    @NotBlank(message = "起始地点编码不能为空")
    private String startLocationCode;

    @ApiModelProperty("起始地点名称")
    private String startLocationName;

    @ApiModelProperty("起始地点详细地址")
    private String startDetailAddress;

    @ApiModelProperty("起始地点经纬度")
    private String startCoordinates;

    @ApiModelProperty("目的地点编码")
    @NotBlank(message = "目的地点编码不能为空")
    private String endLocationCode;

    @ApiModelProperty("目的地点名称")
    private String endLocationName;

    @ApiModelProperty("目的地点详细地址")
    private String endDetailAddress;

    @ApiModelProperty("目的地点经纬度")
    private String endCoordinates;

    @ApiModelProperty("距离(公里)")
    @NotNull(message = "距离不能为空")
    @Positive(message = "距离必须大于0")
    private BigDecimal distance;

    @ApiModelProperty("重量(吨)")
    @NotNull(message = "重量不能为空")
    @Positive(message = "重量必须大于0")
    private BigDecimal weight;

    @ApiModelProperty("体积(立方米)")
    @NotNull(message = "体积不能为空")
    @Positive(message = "体积必须大于0")
    private BigDecimal volume;

    @ApiModelProperty("车型编码")
    private String vehicleTypeCode;

    @ApiModelProperty("车型名称")
    private String vehicleTypeName;

    @ApiModelProperty("货物类型编码")
    private String cargoTypeCode;

    @ApiModelProperty("货物类型名称")
    private String cargoTypeName;

    @ApiModelProperty("客户等级：1-普通客户，2-VIP客户，3-企业客户")
    private Integer customerLevel;

    @ApiModelProperty("是否加急：1-是，0-否")
    private Integer isUrgent;

    @ApiModelProperty("加急等级：1-普通加急，2-特急，3-超急")
    private Integer urgentLevel;

    @ApiModelProperty("特殊要求：1-易碎品，2-冷藏品，3-危险品，4-生鲜品，0-普通")
    private Integer specialRequirement;

    @ApiModelProperty("订单来源：1-客户下单，2-后台创建")
    private Integer orderSource;

    @ApiModelProperty("价格模板ID")
    private String priceTemplateId;

    @ApiModelProperty("申报价值")
    private BigDecimal declaredValue;

    @ApiModelProperty("包装类型：1-普通包装，2-精美包装，3-特殊包装")
    private Integer packagingType;

    @ApiModelProperty("取件时间")
    private LocalDateTime pickupTime;

    @ApiModelProperty("期望送达时间")
    private LocalDateTime expectedDeliveryTime;

    @ApiModelProperty("是否上门取件：1-是，0-否")
    private Integer isPickupService;

    @ApiModelProperty("是否上门派送：1-是，0-否")
    private Integer isDeliveryService;

    @ApiModelProperty("是否代收货款：1-是，0-否")
    private Integer isCodService;

    @ApiModelProperty("代收货款金额")
    private BigDecimal codAmount;

    @ApiModelProperty("是否保价：1-是，0-否")
    private Integer isInsurance;

    @ApiModelProperty("保价金额")
    private BigDecimal insuranceAmount;

    @ApiModelProperty("是否签回单：1-是，0-否")
    private Integer isReturnReceipt;

    @ApiModelProperty("是否短信通知：1-是，0-否")
    private Integer isSmsNotification;

    @ApiModelProperty("是否邮件通知：1-是，0-否")
    private Integer isEmailNotification;

    @ApiModelProperty("备注信息")
    private String remark;

    @ApiModelProperty("自定义字段(JSON格式)")
    private String customFields;
}
