package com.itheima.pinda.DTO;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 创建订单请求
 * 
 * @author TMS开发团队
 * @since 2025-08-18
 */
@Data
@ApiModel(value = "CreateOrderRequest", description = "创建订单请求")
public class CreateOrderRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("发货人姓名")
    @NotBlank(message = "发货人姓名不能为空")
    private String senderName;

    @ApiModelProperty("发货人电话")
    @NotBlank(message = "发货人电话不能为空")
    private String senderPhone;

    @ApiModelProperty("发货人地址")
    @NotBlank(message = "发货人地址不能为空")
    private String senderAddress;

    @ApiModelProperty("收货人姓名")
    @NotBlank(message = "收货人姓名不能为空")
    private String receiverName;

    @ApiModelProperty("收货人电话")
    @NotBlank(message = "收货人电话不能为空")
    private String receiverPhone;

    @ApiModelProperty("收货人地址")
    @NotBlank(message = "收货人地址不能为空")
    private String receiverAddress;

    @ApiModelProperty("货物名称")
    @NotBlank(message = "货物名称不能为空")
    private String cargoName;

    @ApiModelProperty("货物类型")
    private String cargoType;

    @ApiModelProperty("货物重量(kg)")
    @NotNull(message = "货物重量不能为空")
    @Positive(message = "货物重量必须大于0")
    private BigDecimal weight;

    @ApiModelProperty("货物体积(m³)")
    @NotNull(message = "货物体积不能为空")
    @Positive(message = "货物体积必须大于0")
    private BigDecimal volume;

    @ApiModelProperty("货物数量")
    @NotNull(message = "货物数量不能为空")
    @Positive(message = "货物数量必须大于0")
    private Integer quantity;

    @ApiModelProperty("货物价值")
    private BigDecimal cargoValue;

    @ApiModelProperty("运费")
    private BigDecimal amount;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("是否保价")
    private Boolean insured;

    @ApiModelProperty("保价金额")
    private BigDecimal insuredAmount;

    @ApiModelProperty("是否代收货款")
    private Boolean collectOnDelivery;

    @ApiModelProperty("代收金额")
    private BigDecimal collectAmount;

    @ApiModelProperty("预计发货时间")
    private String estimatedDepartureTime;

    @ApiModelProperty("预计到达时间")
    private String estimatedArrivalTime;

    @ApiModelProperty("服务类型：1-标准快递，2-特快专递，3-经济快递")
    private Integer serviceType;

    @ApiModelProperty("支付方式：1-寄付，2-到付，3-第三方付")
    private Integer paymentMethod;

    @ApiModelProperty("客户ID")
    private String customerId;

    @ApiModelProperty("客户经理ID")
    private String customerManagerId;
}
