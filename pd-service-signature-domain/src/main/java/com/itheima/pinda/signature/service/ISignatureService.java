package com.itheima.pinda.signature.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.signature.entity.Signature;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 电子签收Service接口
 */
public interface ISignatureService extends IService<Signature> {

    /**
     * 分页查询签收记录
     */
    IPage<Signature> page(Page<Signature> page, Signature signature);

    /**
     * 创建签收单
     */
    Signature createSignature(Signature signature);

    /**
     * 更新签收单
     */
    Signature updateSignature(Signature signature);

    /**
     * 删除签收单
     */
    boolean deleteSignature(Long id);

    /**
     * 根据签收单号查询
     */
    Signature getBySignatureCode(String signatureCode);

    /**
     * 根据任务ID查询
     */
    List<Signature> getByTaskId(Long taskId);

    /**
     * 根据司机ID查询
     */
    List<Signature> getByDriverId(Long driverId);

    /**
     * 根据客户ID查询
     */
    List<Signature> getByCustomerId(Long customerId);

    /**
     * 根据签收状态查询
     */
    List<Signature> getBySignatureStatus(String signatureStatus);

    /**
     * 根据审核状态查询
     */
    List<Signature> getByAuditStatus(String auditStatus);

    /**
     * 根据时间范围查询
     */
    List<Signature> getByTimeRange(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 执行签收
     */
    Signature executeSignature(Long id, String signerName, String signerPhone, 
                              String signatureType, String signatureFilePath, 
                              String signatureRemark, Double longitude, Double latitude);

    /**
     * 拒绝签收
     */
    Signature rejectSignature(Long id, String rejectReason);

    /**
     * 审核签收
     */
    Signature auditSignature(Long id, String auditStatus, String auditRemark, Long auditUserId);

    /**
     * 上传云端
     */
    Signature uploadToCloud(Long id, String cloudPath, String cloudFileId);

    /**
     * 生成签收单号
     */
    String generateSignatureCode();

    /**
     * 统计签收数量
     */
    Long countBySignatureStatus(String signatureStatus);

    /**
     * 统计审核数量
     */
    Long countByAuditStatus(String auditStatus);
}
