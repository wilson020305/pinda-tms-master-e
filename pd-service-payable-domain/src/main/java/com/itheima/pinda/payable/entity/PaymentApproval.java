package com.itheima.pinda.payable.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 付款审批实体
 * 
 * @author TMS开发团队
 * @since 2025-08-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("pd_payment_approval")
@ApiModel(value = "PaymentApproval", description = "付款审批")
public class PaymentApproval implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    @ApiModelProperty("主键ID")
    private String id;

    /**
     * 应付账款记录ID
     */
    @NotBlank(message = "应付账款记录ID不能为空")
    @ApiModelProperty("应付账款记录ID")
    private String payableRecordId;

    /**
     * 申请付款金额
     */
    @NotNull(message = "申请付款金额不能为空")
    @ApiModelProperty("申请付款金额")
    private BigDecimal requestAmount;

    /**
     * 实际付款金额
     */
    @ApiModelProperty("实际付款金额")
    private BigDecimal actualAmount;

    /**
     * 付款方式：1-银行转账，2-现金，3-支票，4-其他
     */
    @NotNull(message = "付款方式不能为空")
    @ApiModelProperty("付款方式：1-银行转账，2-现金，3-支票，4-其他")
    private Integer paymentMethod;

    /**
     * 审批状态：1-待审批，2-审批通过，3-审批拒绝，4-已付款
     */
    @ApiModelProperty("审批状态：1-待审批，2-审批通过，3-审批拒绝，4-已付款")
    private Integer approvalStatus;

    /**
     * 申请人
     */
    @NotBlank(message = "申请人不能为空")
    @ApiModelProperty("申请人")
    private String applicant;

    /**
     * 申请时间
     */
    @ApiModelProperty("申请时间")
    private LocalDateTime applicationTime;

    /**
     * 审批人
     */
    @ApiModelProperty("审批人")
    private String approver;

    /**
     * 审批时间
     */
    @ApiModelProperty("审批时间")
    private LocalDateTime approvalTime;

    /**
     * 付款时间
     */
    @ApiModelProperty("付款时间")
    private LocalDateTime paymentTime;

    /**
     * 审批意见
     */
    @ApiModelProperty("审批意见")
    private String approvalComment;

    /**
     * 付款凭证
     */
    @ApiModelProperty("付款凭证")
    private String paymentVoucher;

    /**
     * 备注
     */
    @ApiModelProperty("备注")
    private String remark;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @ApiModelProperty("更新时间")
    private LocalDateTime updateTime;

    /**
     * 创建人
     */
    @ApiModelProperty("创建人")
    private String createUser;

    /**
     * 更新人
     */
    @ApiModelProperty("更新人")
    private String updateUser;
}
