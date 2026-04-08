package com.itheima.pinda.billing.entity;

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
 * 计费订单实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_billing_order")
@ApiModel(value = "BillingOrder", description = "计费订单")
public class BillingOrder extends SuperEntity<Long> {

    @ApiModelProperty("计费订单编码")
    @NotBlank(message = "计费订单编码不能为空")
    private String billingOrderCode;

    @ApiModelProperty("原始订单编码")
    @NotBlank(message = "原始订单编码不能为空")
    private String orderCode;

    @ApiModelProperty("运单编码")
    private String transportOrderCode;

    @ApiModelProperty("客户编码")
    @NotBlank(message = "客户编码不能为空")
    private String customerCode;

    @ApiModelProperty("客户名称")
    private String customerName;

    @ApiModelProperty("计费类型")
    @NotBlank(message = "计费类型不能为空")
    private String billingType; // RECEIVABLE-应收, PAYABLE-应付

    @ApiModelProperty("计费状态")
    @NotBlank(message = "计费状态不能为空")
    private String billingStatus; // PENDING-待计费, CALCULATED-已计费, CONFIRMED-已确认, SETTLED-已结算

    @ApiModelProperty("基础运费")
    @NotNull(message = "基础运费不能为空")
    private BigDecimal baseFreight;

    @ApiModelProperty("附加费用")
    private BigDecimal additionalFee;

    @ApiModelProperty("特殊费用")
    private BigDecimal specialFee;

    @ApiModelProperty("优惠金额")
    private BigDecimal discountAmount;

    @ApiModelProperty("税费")
    private BigDecimal taxAmount;

    @ApiModelProperty("总金额")
    @NotNull(message = "总金额不能为空")
    private BigDecimal totalAmount;

    @ApiModelProperty("已收金额")
    private BigDecimal receivedAmount;

    @ApiModelProperty("未收金额")
    private BigDecimal unpaidAmount;

    @ApiModelProperty("计费时间")
    private LocalDateTime billingTime;

    @ApiModelProperty("确认时间")
    private LocalDateTime confirmTime;

    @ApiModelProperty("结算时间")
    private LocalDateTime settlementTime;

    @ApiModelProperty("付款方式")
    private String paymentMethod; // CASH-现金, BANK_TRANSFER-银行转账, ONLINE-在线支付

    @ApiModelProperty("付款状态")
    private String paymentStatus; // UNPAID-未付款, PARTIAL_PAID-部分付款, PAID-已付款

    @ApiModelProperty("发票状态")
    private String invoiceStatus; // NOT_ISSUED-未开票, ISSUED-已开票

    @ApiModelProperty("发票号码")
    private String invoiceNumber;

    @ApiModelProperty("备注")
    private String remark;
}
