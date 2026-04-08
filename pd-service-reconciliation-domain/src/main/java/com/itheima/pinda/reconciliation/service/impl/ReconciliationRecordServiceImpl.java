package com.itheima.pinda.reconciliation.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.reconciliation.entity.ReconciliationRecord;
import com.itheima.pinda.reconciliation.mapper.ReconciliationRecordMapper;
import com.itheima.pinda.reconciliation.service.IReconciliationRecordService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 对账记录服务实现类
 * 
 * @author itheima
 * @since 2024-01-01
 */
@Service
public class ReconciliationRecordServiceImpl extends ServiceImpl<ReconciliationRecordMapper, ReconciliationRecord> implements IReconciliationRecordService {
    
    @Override
    public List<ReconciliationRecord> getReconciliationRecords(String recordCode, String customerId, String customerName, String status, String startDate, String endDate) {
        QueryWrapper<ReconciliationRecord> queryWrapper = new QueryWrapper<>();
        if (recordCode != null && !recordCode.isEmpty()) {
            queryWrapper.like("record_code", recordCode);
        }
        if (customerId != null && !customerId.isEmpty()) {
            queryWrapper.eq("customer_id", customerId);
        }
        if (customerName != null && !customerName.isEmpty()) {
            queryWrapper.like("customer_name", customerName);
        }
        if (status != null && !status.isEmpty()) {
            queryWrapper.eq("status", status);
        }
        if (startDate != null && !startDate.isEmpty()) {
            queryWrapper.ge("create_time", startDate);
        }
        if (endDate != null && !endDate.isEmpty()) {
            queryWrapper.le("create_time", endDate);
        }
        queryWrapper.orderByDesc("create_time");
        return list(queryWrapper);
    }
    
    @Override
    public void executeReconciliation(String recordId) {
        ReconciliationRecord record = getById(recordId);
        if (record != null) {
            record.setStatus("EXECUTED");
            record.setExecuteTime(new java.util.Date());
            updateById(record);
        }
    }
    
    @Override
    public void confirmReconciliation(String recordId) {
        ReconciliationRecord record = getById(recordId);
        if (record != null) {
            record.setStatus("CONFIRMED");
            record.setConfirmTime(new java.util.Date());
            updateById(record);
        }
    }
}
