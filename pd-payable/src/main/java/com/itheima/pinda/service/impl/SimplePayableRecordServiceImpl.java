package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.payable.mapper.PayableRecordMapper;
import com.itheima.pinda.payable.entity.PayableRecord;
import com.itheima.pinda.payable.service.IPayableRecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class SimplePayableRecordServiceImpl implements IPayableRecordService {

    @Autowired
    private PayableRecordMapper payableRecordMapper;

    @Override
    public List<PayableRecord> getByOrderId(String orderId) {
        return payableRecordMapper.selectList(new LambdaQueryWrapper<PayableRecord>()
                .eq(PayableRecord::getOrderId, orderId)
                .eq(PayableRecord::getIsDeleted, 0)
                .orderByDesc(PayableRecord::getCreateTime));
    }

    @Override
    public List<PayableRecord> getBySupplierId(String partnerId) {
        return payableRecordMapper.selectList(new LambdaQueryWrapper<PayableRecord>()
                .eq(PayableRecord::getPartnerId, partnerId)
                .eq(PayableRecord::getIsDeleted, 0)
                .orderByDesc(PayableRecord::getCreateTime));
    }

    @Override
    public List<PayableRecord> getByStatus(Integer status) {
        LambdaQueryWrapper<PayableRecord> wrapper = new LambdaQueryWrapper<PayableRecord>()
                .eq(PayableRecord::getIsDeleted, 0)
                .orderByDesc(PayableRecord::getCreateTime);
        if (status != null) {
            wrapper.eq(PayableRecord::getPaymentStatus, status);
        }
        return payableRecordMapper.selectList(wrapper);
    }

    @Override
    public boolean updatePaymentStatus(String id, BigDecimal paidAmount) {
        PayableRecord record = payableRecordMapper.selectById(id);
        if (record == null) {
            return false;
        }
        BigDecimal paid = paidAmount == null ? BigDecimal.ZERO : paidAmount;
        BigDecimal payable = record.getPayableAmount() == null ? BigDecimal.ZERO : record.getPayableAmount();
        if (paid.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }
        if (paid.compareTo(payable) > 0) {
            paid = payable;
        }
        record.setPaidAmount(paid);
        record.setUnpaidAmount(payable.subtract(paid));
        if (paid.compareTo(BigDecimal.ZERO) == 0) {
            record.setPaymentStatus(1);
        } else if (paid.compareTo(payable) < 0) {
            record.setPaymentStatus(2);
        } else {
            record.setPaymentStatus(3);
        }
        record.setUpdateTime(LocalDateTime.now());
        return payableRecordMapper.updateById(record) > 0;
    }

    @Override
    public boolean createPayableRecord(PayableRecord payableRecord) {
        BigDecimal payable = payableRecord.getPayableAmount() == null ? BigDecimal.ZERO : payableRecord.getPayableAmount();
        if (payable.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }
        payableRecord.setCreateTime(LocalDateTime.now());
        payableRecord.setUpdateTime(LocalDateTime.now());
        payableRecord.setPaymentStatus(1);
        payableRecord.setPaidAmount(BigDecimal.ZERO);
        payableRecord.setUnpaidAmount(payable);
        payableRecord.setIsDeleted(0);
        return payableRecordMapper.insert(payableRecord) > 0;
    }

    @Override
    public PayableRecord getById(String id) {
        return payableRecordMapper.selectById(id);
    }

    @Override
    public boolean updateBusinessStatus(String id, Integer businessStatus, Integer auditStatus, String auditUser, String auditComment) {
        PayableRecord record = payableRecordMapper.selectById(id);
        if (record == null) {
            return false;
        }
        if (businessStatus != null) {
            record.setBusinessStatus(businessStatus);
        }
        if (auditStatus != null) {
            record.setAuditStatus(auditStatus);
        }
        if (auditUser != null) {
            record.setAuditUser(auditUser);
        }
        if (auditComment != null) {
            record.setAuditComment(auditComment);
        }
        record.setUpdateTime(LocalDateTime.now());
        return payableRecordMapper.updateById(record) > 0;
    }

    @Override
    public IPage<PayableRecord> pageQuery(long current, long size, String partnerId, Integer status, String startDate, String endDate) {
        Page<PayableRecord> page = new Page<>(current, size);
        LambdaQueryWrapper<PayableRecord> wrapper = new LambdaQueryWrapper<PayableRecord>()
                .eq(PayableRecord::getIsDeleted, 0)
                .orderByDesc(PayableRecord::getCreateTime);
        if (partnerId != null && !partnerId.trim().isEmpty()) {
            wrapper.eq(PayableRecord::getPartnerId, partnerId.trim());
        }
        if (status != null) {
            wrapper.eq(PayableRecord::getPaymentStatus, status);
        }
        if (startDate != null && !startDate.trim().isEmpty()) {
            wrapper.ge(PayableRecord::getCreateTime, startDate.trim() + " 00:00:00");
        }
        if (endDate != null && !endDate.trim().isEmpty()) {
            wrapper.le(PayableRecord::getCreateTime, endDate.trim() + " 23:59:59");
        }
        return payableRecordMapper.selectPage(page, wrapper);
    }
}
