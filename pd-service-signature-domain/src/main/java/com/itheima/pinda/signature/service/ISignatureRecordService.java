package com.itheima.pinda.signature.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.signature.entity.SignatureRecord;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 签收记录Service接口
 */
public interface ISignatureRecordService extends IService<SignatureRecord> {

    /**
     * 分页查询签收记录
     */
    IPage<SignatureRecord> page(Page<SignatureRecord> page, SignatureRecord record);

    /**
     * 创建签收记录
     */
    SignatureRecord createRecord(SignatureRecord record);

    /**
     * 根据签收ID查询记录
     */
    List<SignatureRecord> getBySignatureId(Long signatureId);

    /**
     * 根据签收单号查询记录
     */
    List<SignatureRecord> getBySignatureCode(String signatureCode);

    /**
     * 根据操作类型查询记录
     */
    List<SignatureRecord> getByOperationType(String operationType);

    /**
     * 根据操作人ID查询记录
     */
    List<SignatureRecord> getByOperatorId(Long operatorId);

    /**
     * 根据时间范围查询记录
     */
    List<SignatureRecord> getByTimeRange(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 根据操作结果查询记录
     */
    List<SignatureRecord> getByOperationResult(String operationResult);

    /**
     * 查询失败的记录
     */
    List<SignatureRecord> getFailedRecords();

    /**
     * 生成记录编号
     */
    String generateRecordCode();

    /**
     * 统计操作类型数量
     */
    Long countByOperationType(String operationType);

    /**
     * 统计操作结果数量
     */
    Long countByOperationResult(String operationResult);
}
