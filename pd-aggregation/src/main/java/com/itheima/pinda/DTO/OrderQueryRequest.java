package com.itheima.pinda.DTO;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 订单查询请求
 * 
 * @author TMS开发团队
 * @since 2025-08-18
 */
@Data
@ApiModel(value = "OrderQueryRequest", description = "订单查询请求")
public class OrderQueryRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("订单编号")
    private String orderNumber;

    @ApiModelProperty("发货人姓名")
    private String senderName;

    @ApiModelProperty("发货人电话")
    private String senderPhone;

    @ApiModelProperty("收货人姓名")
    private String receiverName;

    @ApiModelProperty("收货人电话")
    private String receiverPhone;

    @ApiModelProperty("货物名称")
    private String cargoName;

    @ApiModelProperty("订单状态：1-待发货，2-运输中，3-已到达，4-已签收，5-异常，6-已取消")
    private Integer status;

    @ApiModelProperty("服务类型：1-标准快递，2-特快专递，3-经济快递")
    private Integer serviceType;

    @ApiModelProperty("支付方式：1-寄付，2-到付，3-第三方付")
    private Integer paymentMethod;

    @ApiModelProperty("客户ID")
    private String customerId;

    @ApiModelProperty("客户经理ID")
    private String customerManagerId;

    @ApiModelProperty("创建时间开始")
    private String createTimeStart;

    @ApiModelProperty("创建时间结束")
    private String createTimeEnd;

    @ApiModelProperty("预计发货时间开始")
    private String estimatedDepartureTimeStart;

    @ApiModelProperty("预计发货时间结束")
    private String estimatedDepartureTimeEnd;

    @ApiModelProperty("预计到达时间开始")
    private String estimatedArrivalTimeStart;

    @ApiModelProperty("预计到达时间结束")
    private String estimatedArrivalTimeEnd;

    @ApiModelProperty("运费最小值")
    private BigDecimal amountMin;

    @ApiModelProperty("运费最大值")
    private BigDecimal amountMax;

    @ApiModelProperty("重量最小值")
    private BigDecimal weightMin;

    @ApiModelProperty("重量最大值")
    private BigDecimal weightMax;

    @ApiModelProperty("体积最小值")
    private BigDecimal volumeMin;

    @ApiModelProperty("体积最大值")
    private BigDecimal volumeMax;

    @ApiModelProperty("发货地区")
    private String senderRegion;

    @ApiModelProperty("收货地区")
    private String receiverRegion;

    @ApiModelProperty("是否保价")
    private Boolean insured;

    @ApiModelProperty("是否代收货款")
    private Boolean collectOnDelivery;

    @ApiModelProperty("排序字段")
    private String sortField;

    @ApiModelProperty("排序方向：asc-升序，desc-降序")
    private String sortDirection;

    @ApiModelProperty("当前页码")
    private Integer current = 1;

    @ApiModelProperty("每页大小")
    private Integer size = 10;
}
