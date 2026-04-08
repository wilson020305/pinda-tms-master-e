package com.itheima.pinda.payable.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 付款审批实体类
 * 
 * @author TMS开发团队
 * @since 2025-08-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("pd_payment_approval")
public class PaymentApproval implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private String id;

    /**
     * 应付记录ID
     */
    private String payableRecordId;

    /**
     * 申请金额
     */
    private BigDecimal requestAmount;

    /**
     * 实际付款金额
     */
    private BigDecimal actualAmount;

    /**
     * 付款方式：1-银行转账，2-现金，3-支票，4-其他
     */
    private Integer paymentMethod;

    /**
     * 审批状态：1-待审批，2-审批通过，3-审批拒绝，4-已付款
     */
    private Integer approvalStatus;

    /**
     * 申请人
     */
    private String applicant;

    /**
     * 申请时间
     */
    private LocalDateTime applicationTime;

    /**
     * 审批人
     */
    private String approver;

    /**
     * 审批时间
     */
    private LocalDateTime approvalTime;

    /**
     * 审批意见
     */
    private String approvalComment;

    /**
     * 付款时间
     */
    private LocalDateTime paymentTime;

    /**
     * 付款凭证
     */
    private String paymentVoucher;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 创建人
     */
    private String createUser;

    /**
     * 更新人
     */
    private String updateUser;

    /**
     * 是否删除：0-未删除，1-已删除
     */
    private Integer isDeleted;
}
