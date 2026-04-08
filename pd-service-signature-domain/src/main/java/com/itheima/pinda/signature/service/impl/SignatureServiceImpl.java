package com.itheima.pinda.signature.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.signature.entity.Signature;
import com.itheima.pinda.signature.mapper.SignatureMapper;
import com.itheima.pinda.signature.service.ISignatureService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 电子签收Service实现类
 */
@Slf4j
@Service
public class SignatureServiceImpl extends ServiceImpl<SignatureMapper, Signature> implements ISignatureService {

    @Override
    public IPage<Signature> page(Page<Signature> page, Signature signature) {
        return baseMapper.selectPage(page, signature);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Signature createSignature(Signature signature) {
        // 生成签收单号
        signature.setSignatureCode(generateSignatureCode());
        signature.setSignatureStatus("PENDING");
        signature.setAuditStatus("PENDING");
        signature.setCloudUploaded(0);
        signature.setSignatureTime(LocalDateTime.now());
        
        save(signature);
        return signature;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Signature updateSignature(Signature signature) {
        updateById(signature);
        return signature;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteSignature(Long id) {
        return removeById(id);
    }

    @Override
    public Signature getBySignatureCode(String signatureCode) {
        LambdaQueryWrapper<Signature> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Signature::getSignatureCode, signatureCode);
        return getOne(wrapper);
    }

    @Override
    public List<Signature> getByTaskId(Long taskId) {
        LambdaQueryWrapper<Signature> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Signature::getTaskId, taskId);
        return list(wrapper);
    }

    @Override
    public List<Signature> getByDriverId(Long driverId) {
        LambdaQueryWrapper<Signature> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Signature::getDriverId, driverId);
        return list(wrapper);
    }

    @Override
    public List<Signature> getByCustomerId(Long customerId) {
        LambdaQueryWrapper<Signature> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Signature::getCustomerId, customerId);
        return list(wrapper);
    }

    @Override
    public List<Signature> getBySignatureStatus(String signatureStatus) {
        LambdaQueryWrapper<Signature> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Signature::getSignatureStatus, signatureStatus);
        return list(wrapper);
    }

    @Override
    public List<Signature> getByAuditStatus(String auditStatus) {
        LambdaQueryWrapper<Signature> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Signature::getAuditStatus, auditStatus);
        return list(wrapper);
    }

    @Override
    public List<Signature> getByTimeRange(LocalDateTime startTime, LocalDateTime endTime) {
        LambdaQueryWrapper<Signature> wrapper = new LambdaQueryWrapper<>();
        wrapper.between(Signature::getSignatureTime, startTime, endTime);
        return list(wrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Signature executeSignature(Long id, String signerName, String signerPhone, 
                                    String signatureType, String signatureFilePath, 
                                    String signatureRemark, Double longitude, Double latitude) {
        Signature signature = getById(id);
        if (signature == null) {
            throw new RuntimeException("签收单不存在");
        }
        
        signature.setSignerName(signerName);
        signature.setSignerPhone(signerPhone);
        signature.setSignatureType(signatureType);
        signature.setSignatureFilePath(signatureFilePath);
        signature.setSignatureRemark(signatureRemark);
        signature.setLongitude(longitude);
        signature.setLatitude(latitude);
        signature.setSignatureStatus("SIGNED");
        signature.setSignatureTime(LocalDateTime.now());
        
        updateById(signature);
        return signature;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Signature rejectSignature(Long id, String rejectReason) {
        Signature signature = getById(id);
        if (signature == null) {
            throw new RuntimeException("签收单不存在");
        }
        
        signature.setSignatureStatus("REJECTED");
        signature.setRejectReason(rejectReason);
        
        updateById(signature);
        return signature;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Signature auditSignature(Long id, String auditStatus, String auditRemark, Long auditUserId) {
        Signature signature = getById(id);
        if (signature == null) {
            throw new RuntimeException("签收单不存在");
        }
        
        signature.setAuditStatus(auditStatus);
        signature.setAuditRemark(auditRemark);
        signature.setAuditUserId(auditUserId);
        signature.setAuditTime(LocalDateTime.now());
        
        updateById(signature);
        return signature;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Signature uploadToCloud(Long id, String cloudPath, String cloudFileId) {
        Signature signature = getById(id);
        if (signature == null) {
            throw new RuntimeException("签收单不存在");
        }
        
        signature.setCloudUploaded(1);
        signature.setCloudPath(cloudPath);
        signature.setCloudFileId(cloudFileId);
        signature.setCloudUploadTime(LocalDateTime.now());
        
        updateById(signature);
        return signature;
    }

    @Override
    public String generateSignatureCode() {
        // 生成签收单号：SIG + 年月日 + 6位序号
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String code = "SIG" + dateStr + String.format("%06d", System.currentTimeMillis() % 1000000);
        return code;
    }

    @Override
    public Long countBySignatureStatus(String signatureStatus) {
        LambdaQueryWrapper<Signature> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Signature::getSignatureStatus, signatureStatus);
        return count(wrapper);
    }

    @Override
    public Long countByAuditStatus(String auditStatus) {
        LambdaQueryWrapper<Signature> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Signature::getAuditStatus, auditStatus);
        return count(wrapper);
    }
}
