package com.itheima.pinda.signature.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.signature.entity.ElectronicSeal;
import com.itheima.pinda.signature.mapper.ElectronicSealMapper;
import com.itheima.pinda.signature.service.IElectronicSealService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 电子印章Service实现类
 */
@Slf4j
@Service
public class ElectronicSealServiceImpl extends ServiceImpl<ElectronicSealMapper, ElectronicSeal> implements IElectronicSealService {

    @Override
    public IPage<ElectronicSeal> page(Page<ElectronicSeal> page, ElectronicSeal seal) {
        return baseMapper.selectPage(page, seal);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ElectronicSeal createSeal(ElectronicSeal seal) {
        // 生成印章编号
        seal.setSealCode(generateSealCode());
        seal.setSealStatus("ENABLED");
        seal.setUsageCount(0);
        seal.setEnableTime(LocalDateTime.now());
        
        save(seal);
        return seal;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ElectronicSeal updateSeal(ElectronicSeal seal) {
        updateById(seal);
        return seal;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteSeal(Long id) {
        return removeById(id);
    }

    @Override
    public ElectronicSeal getBySealCode(String sealCode) {
        LambdaQueryWrapper<ElectronicSeal> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ElectronicSeal::getSealCode, sealCode);
        return getOne(wrapper);
    }

    @Override
    public List<ElectronicSeal> getBySealType(String sealType) {
        LambdaQueryWrapper<ElectronicSeal> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ElectronicSeal::getSealType, sealType);
        return list(wrapper);
    }

    @Override
    public List<ElectronicSeal> getByCompanyId(Long companyId) {
        LambdaQueryWrapper<ElectronicSeal> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ElectronicSeal::getCompanyId, companyId);
        return list(wrapper);
    }

    @Override
    public List<ElectronicSeal> getByDepartmentId(Long departmentId) {
        LambdaQueryWrapper<ElectronicSeal> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ElectronicSeal::getDepartmentId, departmentId);
        return list(wrapper);
    }

    @Override
    public List<ElectronicSeal> getByCreatorId(Long creatorId) {
        LambdaQueryWrapper<ElectronicSeal> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ElectronicSeal::getCreatorId, creatorId);
        return list(wrapper);
    }

    @Override
    public List<ElectronicSeal> getBySealStatus(String sealStatus) {
        LambdaQueryWrapper<ElectronicSeal> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ElectronicSeal::getSealStatus, sealStatus);
        return list(wrapper);
    }

    @Override
    public List<ElectronicSeal> getByUsagePermission(String usagePermission) {
        LambdaQueryWrapper<ElectronicSeal> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ElectronicSeal::getUsagePermission, usagePermission);
        return list(wrapper);
    }

    @Override
    public List<ElectronicSeal> getAvailableByUserId(Long userId) {
        // 查询用户可用的印章：公开的、部门权限的、个人权限的
        LambdaQueryWrapper<ElectronicSeal> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ElectronicSeal::getSealStatus, "ENABLED");
        wrapper.and(w -> w.eq(ElectronicSeal::getUsagePermission, "PUBLIC")
                .or().eq(ElectronicSeal::getUsagePermission, "DEPARTMENT")
                .or().eq(ElectronicSeal::getUsagePermission, "PRIVATE"));
        return list(wrapper);
    }

    @Override
    public List<ElectronicSeal> getAvailableByDepartmentId(Long departmentId) {
        LambdaQueryWrapper<ElectronicSeal> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ElectronicSeal::getSealStatus, "ENABLED");
        wrapper.and(w -> w.eq(ElectronicSeal::getUsagePermission, "PUBLIC")
                .or().eq(ElectronicSeal::getDepartmentId, departmentId));
        return list(wrapper);
    }

    @Override
    public List<ElectronicSeal> getEnabled() {
        LambdaQueryWrapper<ElectronicSeal> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ElectronicSeal::getSealStatus, "ENABLED");
        return list(wrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ElectronicSeal enableSeal(Long id) {
        ElectronicSeal seal = getById(id);
        if (seal == null) {
            throw new RuntimeException("印章不存在");
        }
        
        seal.setSealStatus("ENABLED");
        seal.setEnableTime(LocalDateTime.now());
        seal.setDisableTime(null);
        seal.setDisableReason(null);
        
        updateById(seal);
        return seal;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ElectronicSeal disableSeal(Long id, String disableReason) {
        ElectronicSeal seal = getById(id);
        if (seal == null) {
            throw new RuntimeException("印章不存在");
        }
        
        seal.setSealStatus("DISABLED");
        seal.setDisableTime(LocalDateTime.now());
        seal.setDisableReason(disableReason);
        
        updateById(seal);
        return seal;
    }

    @Override
    public String generateSealCode() {
        // 生成印章编号：SEAL + 年月日 + 6位序号
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String code = "SEAL" + dateStr + String.format("%06d", System.currentTimeMillis() % 1000000);
        return code;
    }

    @Override
    public Long countBySealType(String sealType) {
        LambdaQueryWrapper<ElectronicSeal> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ElectronicSeal::getSealType, sealType);
        return count(wrapper);
    }

    @Override
    public Long countBySealStatus(String sealStatus) {
        LambdaQueryWrapper<ElectronicSeal> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ElectronicSeal::getSealStatus, sealStatus);
        return count(wrapper);
    }
}
