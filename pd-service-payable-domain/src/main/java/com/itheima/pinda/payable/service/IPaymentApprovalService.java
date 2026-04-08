package com.itheima.pinda.payable.service;

import com.itheima.pinda.payable.entity.PaymentApproval;

import java.util.List;

/**
 * 付款审批服务接口
 *
 * @author TMS开发团队
 * @since 2025-08-26
 */
public interface IPaymentApprovalService {

    /**
     * 根据应付账款记录ID查询付款审批
     * 
     * @param payableRecordId 应付账款记录ID
     * @return 付款审批列表
     */
    List<PaymentApproval> getByPayableRecordId(String payableRecordId);

    /**
     * 根据审批状态查询付款审批
     * 
     * @param approvalStatus 审批状态
     * @return 付款审批列表
     */
    List<PaymentApproval> getByApprovalStatus(Integer approvalStatus);

    /**
     * 根据申请人查询付款审批
     * 
     * @param applicant 申请人
     * @return 付款审批列表
     */
    List<PaymentApproval> getByApplicant(String applicant);

    /**
     * 提交付款申请
     * 
     * @param paymentApproval 付款审批
     * @return 是否成功
     */
    boolean submitPaymentApplication(PaymentApproval paymentApproval);

    /**
     * 审批付款申请
     * 
     * @param id 审批ID
     * @param approvalStatus 审批状态
     * @param approver 审批人
     * @param approvalComment 审批意见
     * @return 是否成功
     */
    boolean approvePaymentApplication(String id, Integer approvalStatus, 
                                    String approver, String approvalComment);

    /**
     * 确认付款
     * 
     * @param id 审批ID
     * @param actualAmount 实际付款金额
     * @param paymentVoucher 付款凭证
     * @return 是否成功
     */
    boolean confirmPayment(String id, java.math.BigDecimal actualAmount, String paymentVoucher);

    /**
     * 分页查询付款审批
     * 
     * @param current 当前页
     * @param size 页大小
     * @param approvalStatus 审批状态（可选）
     * @param applicant 申请人（可选）
     * @return 分页结果
     */
    com.baomidou.mybatisplus.core.metadata.IPage<PaymentApproval> pageQuery(
            long current, long size, Integer approvalStatus, String applicant);
}
