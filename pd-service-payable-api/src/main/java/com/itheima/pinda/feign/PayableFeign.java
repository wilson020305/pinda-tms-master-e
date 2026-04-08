package com.itheima.pinda.feign;

import com.itheima.pinda.payable.entity.PayableRecord;
import com.itheima.pinda.payable.entity.PaymentApproval;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 应付账款Feign客户端
 * 
 * @author TMS开发团队
 * @since 2025-08-26
 */
@FeignClient("pd-payable")
@RequestMapping("payable")
public interface PayableFeign {

    /**
     * 分页查询应付账款记录
     * 
     * @param current 当前页
     * @param size 页大小
     * @param supplierId 供应商ID
     * @param status 状态
     * @return 分页结果
     */
    @GetMapping("/records/page")
    Object pageQueryRecords(@RequestParam("current") Long current,
                           @RequestParam("size") Long size,
                           @RequestParam(value = "supplierId", required = false) String supplierId,
                           @RequestParam(value = "status", required = false) Integer status);

    /**
     * 根据ID查询应付账款记录
     * 
     * @param id 记录ID
     * @return 应付账款记录
     */
    @GetMapping("/records/{id}")
    PayableRecord getRecordById(@PathVariable("id") String id);

    /**
     * 创建应付账款记录
     * 
     * @param payableRecord 应付账款记录
     * @return 创建结果
     */
    @PostMapping("/records")
    Object createRecord(@RequestBody PayableRecord payableRecord);

    /**
     * 更新应付账款记录
     * 
     * @param payableRecord 应付账款记录
     * @return 更新结果
     */
    @PutMapping("/records")
    Object updateRecord(@RequestBody PayableRecord payableRecord);

    /**
     * 删除应付账款记录
     * 
     * @param id 记录ID
     * @return 删除结果
     */
    @DeleteMapping("/records/{id}")
    Object deleteRecord(@PathVariable("id") String id);

    /**
     * 分页查询付款审批
     * 
     * @param current 当前页
     * @param size 页大小
     * @param approvalStatus 审批状态
     * @param applicant 申请人
     * @return 分页结果
     */
    @GetMapping("/approvals/page")
    Object pageQueryApprovals(@RequestParam("current") Long current,
                             @RequestParam("size") Long size,
                             @RequestParam(value = "approvalStatus", required = false) Integer approvalStatus,
                             @RequestParam(value = "applicant", required = false) String applicant);

    /**
     * 根据ID查询付款审批
     * 
     * @param id 审批ID
     * @return 付款审批
     */
    @GetMapping("/approvals/{id}")
    PaymentApproval getApprovalById(@PathVariable("id") String id);

    /**
     * 提交付款申请
     * 
     * @param paymentApproval 付款审批
     * @return 提交结果
     */
    @PostMapping("/approvals")
    Object submitApproval(@RequestBody PaymentApproval paymentApproval);

    /**
     * 审批付款申请
     * 
     * @param id 审批ID
     * @param approvalStatus 审批状态
     * @param approvalComment 审批意见
     * @return 审批结果
     */
    @PutMapping("/approvals/{id}/approve")
    Object approvePayment(@PathVariable("id") String id,
                         @RequestParam("approvalStatus") Integer approvalStatus,
                         @RequestParam(value = "approvalComment", required = false) String approvalComment);

    /**
     * 确认付款
     * 
     * @param id 审批ID
     * @param actualAmount 实际付款金额
     * @param paymentVoucher 付款凭证
     * @return 确认结果
     */
    @PutMapping("/approvals/{id}/confirm")
    Object confirmPayment(@PathVariable("id") String id,
                         @RequestParam("actualAmount") String actualAmount,
                         @RequestParam(value = "paymentVoucher", required = false) String paymentVoucher);
}
