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
 * 付款记录实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_payment_record")
@ApiModel(value = "PaymentRecord", description = "付款记录")
public class PaymentRecord extends SuperEntity<Long> {

    @ApiModelProperty("付款记录编码")
    @NotBlank(message = "付款记录编码不能为空")
    private String paymentRecordCode;

    @ApiModelProperty("计费订单编码")
    @NotBlank(message = "计费订单编码不能为空")
    private String billingOrderCode;

    @ApiModelProperty("结算订单编码")
    private String settlementOrderCode;

    @ApiModelProperty("客户编码")
    @NotBlank(message = "客户编码不能为空")
    private String customerCode;

    @ApiModelProperty("客户名称")
    private String customerName;

    @ApiModelProperty("付款类型")
    @NotBlank(message = "付款类型不能为空")
    private String paymentType; // RECEIVABLE-收款, PAYABLE-付款

    @ApiModelProperty("付款方式")
    @NotBlank(message = "付款方式不能为空")
    private String paymentMethod; // CASH-现金, BANK_TRANSFER-银行转账, ONLINE-在线支付, CHECK-支票

    @ApiModelProperty("付款金额")
    @NotNull(message = "付款金额不能为空")
    private BigDecimal paymentAmount;

    @ApiModelProperty("付款状态")
    @NotBlank(message = "付款状态不能为空")
    private String paymentStatus; // PENDING-待付款, PROCESSING-付款中, COMPLETED-已完成, FAILED-失败

    @ApiModelProperty("付款时间")
    private LocalDateTime paymentTime;

    @ApiModelProperty("付款人")
    private String paymentUser;

    @ApiModelProperty("收款人")
    private String receiverUser;

    @ApiModelProperty("银行账户")
    private String bankAccount;

    @ApiModelProperty("银行名称")
    private String bankName;

    @ApiModelProperty("交易流水号")
    private String transactionNumber;

    @ApiModelProperty("备注")
    private String remark;
}
