package com.itheima.pinda.billing.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.billing.entity.BillingRecord;
import com.itheima.pinda.billing.mapper.BillingRecordMapper;
import com.itheima.pinda.billing.service.IBillingRecordService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 计费记录服务实现类
 * 
 * @author itheima
 * @since 2024-01-01
 */
@Service
public class BillingRecordServiceImpl extends ServiceImpl<BillingRecordMapper, BillingRecord> implements IBillingRecordService {
    
    @Override
    public List<BillingRecord> getBillingRecords(String orderId, String customerId) {
        QueryWrapper<BillingRecord> queryWrapper = new QueryWrapper<>();
        if (orderId != null && !orderId.isEmpty()) {
            queryWrapper.eq("order_id", orderId);
        }
        if (customerId != null && !customerId.isEmpty()) {
            queryWrapper.eq("customer_id", customerId);
        }
        queryWrapper.orderByDesc("create_time");
        return list(queryWrapper);
    }

    @Override
    public List<BillingRecord> getByOrderId(String orderId) {
        QueryWrapper<BillingRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("order_id", orderId);
        queryWrapper.orderByDesc("create_time");
        return list(queryWrapper);
    }

    @Override
    public List<BillingRecord> getByCustomerId(String customerId) {
        QueryWrapper<BillingRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("customer_id", customerId);
        queryWrapper.orderByDesc("create_time");
        return list(queryWrapper);
    }

    @Override
    public boolean createBillingRecord(BillingRecord billingRecord) {
        if (billingRecord.getCreateTime() == null) {
            billingRecord.setCreateTime(LocalDateTime.now());
        }
        if (billingRecord.getUpdateTime() == null) {
            billingRecord.setUpdateTime(LocalDateTime.now());
        }
        if (billingRecord.getStatus() == null) {
            billingRecord.setStatus(0); // 默认待计费状态
        }
        if (billingRecord.getDeleted() == null) {
            billingRecord.setDeleted(0); // 默认未删除
        }
        return save(billingRecord);
    }

    @Override
    public boolean updateStatus(Long id, Integer status) {
        BillingRecord billingRecord = new BillingRecord();
        billingRecord.setId(id);
        billingRecord.setStatus(status);
        billingRecord.setUpdateTime(LocalDateTime.now());
        
        if (status == 2) { // 已结算状态
            billingRecord.setSettlementTime(LocalDateTime.now());
        }
        
        return updateById(billingRecord);
    }
}
