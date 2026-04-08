package com.itheima.pinda.billing.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.billing.entity.SettlementRecord;
import com.itheima.pinda.billing.mapper.SettlementRecordMapper;
import com.itheima.pinda.billing.service.ISettlementRecordService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 结算记录服务实现类
 * 
 * @author itheima
 * @since 2024-01-01
 */
@Service
public class SettlementRecordServiceImpl extends ServiceImpl<SettlementRecordMapper, SettlementRecord> implements ISettlementRecordService {
    
    @Override
    public List<SettlementRecord> getSettlementRecords(String customerId, String status) {
        QueryWrapper<SettlementRecord> queryWrapper = new QueryWrapper<>();
        if (customerId != null && !customerId.isEmpty()) {
            queryWrapper.eq("customer_id", customerId);
        }
        if (status != null && !status.isEmpty()) {
            queryWrapper.eq("status", status);
        }
        queryWrapper.orderByDesc("create_time");
        return list(queryWrapper);
    }
    
    @Override
    public void executeSettlement(String settlementId) {
        SettlementRecord record = getById(settlementId);
        if (record != null) {
            record.setStatus("EXECUTED");
            record.setExecuteTime(new java.util.Date());
            updateById(record);
        }
    }

    @Override
    public boolean createSettlementRecord(SettlementRecord settlementRecord) {
        if (settlementRecord.getCreateTime() == null) {
            settlementRecord.setCreateTime(java.time.LocalDateTime.now());
        }
        if (settlementRecord.getUpdateTime() == null) {
            settlementRecord.setUpdateTime(java.time.LocalDateTime.now());
        }
        if (settlementRecord.getStatus() == null) {
            settlementRecord.setStatus("PENDING"); // 默认待结算状态
        }
        if (settlementRecord.getDeleted() == null) {
            settlementRecord.setDeleted(0); // 默认未删除
        }
        return save(settlementRecord);
    }

    @Override
    public List<SettlementRecord> getByCustomerId(String customerId) {
        QueryWrapper<SettlementRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("customer_id", customerId);
        queryWrapper.orderByDesc("create_time");
        return list(queryWrapper);
    }

    @Override
    public boolean updateStatus(Long id, String status) {
        SettlementRecord settlementRecord = new SettlementRecord();
        settlementRecord.setId(id);
        settlementRecord.setStatus(status);
        settlementRecord.setUpdateTime(java.time.LocalDateTime.now());
        
        if ("EXECUTED".equals(status)) { // 已结算状态
            settlementRecord.setExecuteTime(new java.util.Date());
        }
        
        return updateById(settlementRecord);
    }
}
