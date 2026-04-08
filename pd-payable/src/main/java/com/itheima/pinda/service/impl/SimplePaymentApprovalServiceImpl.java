package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.payable.entity.PayableRecord;
import com.itheima.pinda.payable.entity.PaymentApproval;
import com.itheima.pinda.payable.mapper.PayableRecordMapper;
import com.itheima.pinda.payable.mapper.PaymentApprovalMapper;
import com.itheima.pinda.payable.service.IPaymentApprovalService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class SimplePaymentApprovalServiceImpl implements IPaymentApprovalService {

    @Autowired
    private PaymentApprovalMapper paymentApprovalMapper;
    @Autowired
    private PayableRecordMapper payableRecordMapper;

    @Override
    public List<PaymentApproval> getByPayableRecordId(String payableRecordId) {
        return paymentApprovalMapper.selectList(new LambdaQueryWrapper<PaymentApproval>()
                .eq(PaymentApproval::getPayableRecordId, payableRecordId)
                .eq(PaymentApproval::getIsDeleted, 0)
                .orderByDesc(PaymentApproval::getApplicationTime));
    }

    @Override
    public List<PaymentApproval> getByApprovalStatus(Integer approvalStatus) {
        LambdaQueryWrapper<PaymentApproval> wrapper = new LambdaQueryWrapper<PaymentApproval>()
                .eq(PaymentApproval::getIsDeleted, 0)
                .orderByDesc(PaymentApproval::getApplicationTime);
        if (approvalStatus != null) {
            wrapper.eq(PaymentApproval::getApprovalStatus, approvalStatus);
        }
        return paymentApprovalMapper.selectList(wrapper);
    }

    @Override
    public List<PaymentApproval> getByApplicant(String applicant) {
        return paymentApprovalMapper.selectList(new LambdaQueryWrapper<PaymentApproval>()
                .eq(PaymentApproval::getApplicant, applicant)
                .eq(PaymentApproval::getIsDeleted, 0)
                .orderByDesc(PaymentApproval::getApplicationTime));
    }

    @Override
    public boolean submitPaymentApplication(PaymentApproval paymentApproval) {
        if (paymentApproval.getRequestAmount() != null && paymentApproval.getRequestAmount().compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }
        paymentApproval.setApplicationTime(LocalDateTime.now());
        paymentApproval.setCreateTime(LocalDateTime.now());
        paymentApproval.setUpdateTime(LocalDateTime.now());
        paymentApproval.setApprovalStatus(1);
        paymentApproval.setIsDeleted(0);
        return paymentApprovalMapper.insert(paymentApproval) > 0;
    }

    @Override
    public boolean approvePaymentApplication(String id, Integer approvalStatus, String approver, String approvalComment) {
        PaymentApproval approval = paymentApprovalMapper.selectById(id);
        if (approval == null) {
            return false;
        }
        if (approval.getApprover() != null && !approval.getApprover().trim().isEmpty() && !approval.getApprover().equals(approver)) {
            return false;
        }
        approval.setApprovalStatus(approvalStatus);
        approval.setApprover(approver);
        approval.setApprovalComment(approvalComment);
        approval.setApprovalTime(LocalDateTime.now());
        approval.setUpdateTime(LocalDateTime.now());
        int updated = paymentApprovalMapper.updateById(approval);
        if (updated <= 0) {
            return false;
        }
        if (approvalStatus != null && approvalStatus == 2) {
            PayableRecord record = payableRecordMapper.selectById(approval.getPayableRecordId());
            if (record != null) {
                record.setBusinessStatus(3);
                record.setAuditStatus(1);
                record.setAuditUser(approver);
                record.setAuditTime(LocalDateTime.now());
                record.setAuditComment(approvalComment);
                record.setUpdateTime(LocalDateTime.now());
                payableRecordMapper.updateById(record);
            }
        } else if (approvalStatus != null && approvalStatus == 3) {
            PayableRecord record = payableRecordMapper.selectById(approval.getPayableRecordId());
            if (record != null) {
                record.setBusinessStatus(1);
                record.setAuditStatus(2);
                record.setAuditUser(approver);
                record.setAuditTime(LocalDateTime.now());
                record.setAuditComment(approvalComment);
                record.setUpdateTime(LocalDateTime.now());
                payableRecordMapper.updateById(record);
            }
        }
        return true;
    }

    @Override
    public boolean confirmPayment(String id, BigDecimal actualAmount, String paymentVoucher) {
        PaymentApproval approval = paymentApprovalMapper.selectById(id);
        if (approval == null) {
            return false;
        }
        if (actualAmount == null || actualAmount.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }
        approval.setActualAmount(actualAmount);
        approval.setPaymentVoucher(paymentVoucher);
        approval.setPaymentTime(LocalDateTime.now());
        approval.setApprovalStatus(4);
        approval.setUpdateTime(LocalDateTime.now());
        int updated = paymentApprovalMapper.updateById(approval);
        if (updated <= 0) {
            return false;
        }
        PayableRecord record = payableRecordMapper.selectById(approval.getPayableRecordId());
        if (record != null) {
            BigDecimal payableAmount = record.getPayableAmount() == null ? BigDecimal.ZERO : record.getPayableAmount();
            BigDecimal paidAmount = record.getPaidAmount() == null ? BigDecimal.ZERO : record.getPaidAmount();
            BigDecimal newPaid = paidAmount.add(actualAmount);
            if (newPaid.compareTo(payableAmount) > 0) {
                newPaid = payableAmount;
            }
            record.setPaidAmount(newPaid);
            record.setUnpaidAmount(payableAmount.subtract(newPaid));
            if (newPaid.compareTo(BigDecimal.ZERO) == 0) {
                record.setPaymentStatus(1);
            } else if (newPaid.compareTo(payableAmount) < 0) {
                record.setPaymentStatus(2);
            } else {
                record.setPaymentStatus(3);
            }
            record.setBusinessStatus(4);
            record.setLastPaymentDate(LocalDateTime.now());
            record.setUpdateTime(LocalDateTime.now());
            payableRecordMapper.updateById(record);
        }
        return true;
    }

    @Override
    public IPage<PaymentApproval> pageQuery(long current, long size, Integer approvalStatus, String applicant) {
        Page<PaymentApproval> page = new Page<>(current, size);
        LambdaQueryWrapper<PaymentApproval> wrapper = new LambdaQueryWrapper<PaymentApproval>()
                .eq(PaymentApproval::getIsDeleted, 0)
                .orderByDesc(PaymentApproval::getApplicationTime);
        if (approvalStatus != null) {
            wrapper.eq(PaymentApproval::getApprovalStatus, approvalStatus);
        }
        if (applicant != null && !applicant.trim().isEmpty()) {
            wrapper.and(w -> w.eq(PaymentApproval::getApplicant, applicant.trim()).or().eq(PaymentApproval::getApprover, applicant.trim()));
        }
        return paymentApprovalMapper.selectPage(page, wrapper);
    }
}
