package com.itheima.pinda.payable.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.payable.entity.PaymentApproval;

import java.math.BigDecimal;
import java.util.List;

/**
 * 付款审批服务接口
 * 
 * @author TMS开发团队
 * @since 2025-08-26
 */
public interface IPaymentApprovalService {

    /**
     * 根据应付记录ID获取审批记录
     * 
     * @param payableRecordId 应付记录ID
     * @return 审批记录列表
     */
    List<PaymentApproval> getByPayableRecordId(String payableRecordId);

    /**
     * 根据审批状态获取审批记录
     * 
     * @param approvalStatus 审批状态
     * @return 审批记录列表
     */
    List<PaymentApproval> getByApprovalStatus(Integer approvalStatus);

    /**
     * 根据申请人获取审批记录
     * 
     * @param applicant 申请人
     * @return 审批记录列表
     */
    List<PaymentApproval> getByApplicant(String applicant);

    /**
     * 提交付款申请
     * 
     * @param paymentApproval 付款审批对象
     * @return 是否成功
     */
    boolean submitPaymentApplication(PaymentApproval paymentApproval);

    /**
     * 审批付款申请
     * 
     * @param id 审批记录ID
     * @param approvalStatus 审批状态
     * @param approver 审批人
     * @param approvalComment 审批意见
     * @return 是否成功
     */
    boolean approvePaymentApplication(String id, Integer approvalStatus, String approver, String approvalComment);

    /**
     * 确认付款
     * 
     * @param id 审批记录ID
     * @param actualAmount 实际付款金额
     * @param paymentVoucher 付款凭证
     * @return 是否成功
     */
    boolean confirmPayment(String id, BigDecimal actualAmount, String paymentVoucher);

    /**
     * 分页查询审批记录
     * 
     * @param current 当前页
     * @param size 页面大小
     * @param approvalStatus 审批状态
     * @param applicant 申请人
     * @return 分页结果
     */
    IPage<PaymentApproval> pageQuery(long current, long size, Integer approvalStatus, String applicant);
}
