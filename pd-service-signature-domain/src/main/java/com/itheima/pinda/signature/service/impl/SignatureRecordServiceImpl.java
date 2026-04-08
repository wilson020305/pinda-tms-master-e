package com.itheima.pinda.signature.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.signature.entity.SignatureRecord;
import com.itheima.pinda.signature.mapper.SignatureRecordMapper;
import com.itheima.pinda.signature.service.ISignatureRecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 签收记录Service实现类
 */
@Slf4j
@Service
public class SignatureRecordServiceImpl extends ServiceImpl<SignatureRecordMapper, SignatureRecord> implements ISignatureRecordService {

    @Override
    public IPage<SignatureRecord> page(Page<SignatureRecord> page, SignatureRecord record) {
        return baseMapper.selectPage(page, record);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SignatureRecord createRecord(SignatureRecord record) {
        // 生成记录编号
        record.setRecordCode(generateRecordCode());
        record.setOperationTime(LocalDateTime.now());
        record.setOperationResult("SUCCESS");
        
        save(record);
        return record;
    }

    @Override
    public List<SignatureRecord> getBySignatureId(Long signatureId) {
        LambdaQueryWrapper<SignatureRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SignatureRecord::getSignatureId, signatureId);
        wrapper.orderByDesc(SignatureRecord::getOperationTime);
        return list(wrapper);
    }

    @Override
    public List<SignatureRecord> getBySignatureCode(String signatureCode) {
        LambdaQueryWrapper<SignatureRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SignatureRecord::getSignatureCode, signatureCode);
        wrapper.orderByDesc(SignatureRecord::getOperationTime);
        return list(wrapper);
    }

    @Override
    public List<SignatureRecord> getByOperationType(String operationType) {
        LambdaQueryWrapper<SignatureRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SignatureRecord::getOperationType, operationType);
        wrapper.orderByDesc(SignatureRecord::getOperationTime);
        return list(wrapper);
    }

    @Override
    public List<SignatureRecord> getByOperatorId(Long operatorId) {
        LambdaQueryWrapper<SignatureRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SignatureRecord::getOperatorId, operatorId);
        wrapper.orderByDesc(SignatureRecord::getOperationTime);
        return list(wrapper);
    }

    @Override
    public List<SignatureRecord> getByTimeRange(LocalDateTime startTime, LocalDateTime endTime) {
        LambdaQueryWrapper<SignatureRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.between(SignatureRecord::getOperationTime, startTime, endTime);
        wrapper.orderByDesc(SignatureRecord::getOperationTime);
        return list(wrapper);
    }

    @Override
    public List<SignatureRecord> getByOperationResult(String operationResult) {
        LambdaQueryWrapper<SignatureRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SignatureRecord::getOperationResult, operationResult);
        wrapper.orderByDesc(SignatureRecord::getOperationTime);
        return list(wrapper);
    }

    @Override
    public List<SignatureRecord> getFailedRecords() {
        LambdaQueryWrapper<SignatureRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SignatureRecord::getOperationResult, "FAIL");
        wrapper.orderByDesc(SignatureRecord::getOperationTime);
        return list(wrapper);
    }

    @Override
    public String generateRecordCode() {
        // 生成记录编号：REC + 年月日 + 6位序号
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String code = "REC" + dateStr + String.format("%06d", System.currentTimeMillis() % 1000000);
        return code;
    }

    @Override
    public Long countByOperationType(String operationType) {
        LambdaQueryWrapper<SignatureRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SignatureRecord::getOperationType, operationType);
        return count(wrapper);
    }

    @Override
    public Long countByOperationResult(String operationResult) {
        LambdaQueryWrapper<SignatureRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SignatureRecord::getOperationResult, operationResult);
        return count(wrapper);
    }
}
