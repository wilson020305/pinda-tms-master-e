package com.itheima.pinda.rate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.rate.entity.PriceTemplate;
import com.itheima.pinda.rate.mapper.PriceTemplateMapper;
import com.itheima.pinda.rate.service.IPriceTemplateService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * 价格模板服务实现类
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
@Slf4j
@Service
public class PriceTemplateServiceImpl extends ServiceImpl<PriceTemplateMapper, PriceTemplate> implements IPriceTemplateService {

    @Override
    public IPage<PriceTemplate> pageQuery(IPage<PriceTemplate> page, String templateName, Integer templateType, Integer status) {
        LambdaQueryWrapper<PriceTemplate> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(templateName)) {
            wrapper.like(PriceTemplate::getTemplateName, templateName);
        }
        
        if (templateType != null) {
            wrapper.eq(PriceTemplate::getTemplateType, templateType);
        }
        
        if (status != null) {
            wrapper.eq(PriceTemplate::getStatus, status);
        }
        
        wrapper.orderByDesc(PriceTemplate::getPriority)
               .orderByDesc(PriceTemplate::getCreateTime);
        
        return this.page(page, wrapper);
    }

    @Override
    public PriceTemplate getByTemplateCode(String templateCode) {
        if (!StringUtils.hasText(templateCode)) {
            return null;
        }
        
        LambdaQueryWrapper<PriceTemplate> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PriceTemplate::getTemplateCode, templateCode);
        return this.getOne(wrapper);
    }

    @Override
    public List<PriceTemplate> getApplicableTemplates(String regionCode, Integer customerLevel, String cargoTypeCode, String vehicleTypeCode) {
        LambdaQueryWrapper<PriceTemplate> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PriceTemplate::getStatus, 1); // 只查询启用的模板
        
        // 根据地区编码筛选
        if (StringUtils.hasText(regionCode)) {
            wrapper.and(w -> w.isNull(PriceTemplate::getApplicableRegionCodes)
                    .or()
                    .like(PriceTemplate::getApplicableRegionCodes, regionCode));
        }
        
        // 根据客户等级筛选
        if (customerLevel != null) {
            wrapper.and(w -> w.isNull(PriceTemplate::getApplicableCustomerLevels)
                    .or()
                    .like(PriceTemplate::getApplicableCustomerLevels, customerLevel.toString()));
        }
        
        // 根据货物类型筛选
        if (StringUtils.hasText(cargoTypeCode)) {
            wrapper.and(w -> w.isNull(PriceTemplate::getApplicableCargoTypes)
                    .or()
                    .like(PriceTemplate::getApplicableCargoTypes, cargoTypeCode));
        }
        
        // 根据车型筛选
        if (StringUtils.hasText(vehicleTypeCode)) {
            wrapper.and(w -> w.isNull(PriceTemplate::getApplicableVehicleTypes)
                    .or()
                    .like(PriceTemplate::getApplicableVehicleTypes, vehicleTypeCode));
        }
        
        // 按优先级和创建时间排序
        wrapper.orderByDesc(PriceTemplate::getPriority)
               .orderByDesc(PriceTemplate::getCreateTime);
        
        return this.list(wrapper);
    }

    @Override
    public boolean enableTemplate(String templateId) {
        if (!StringUtils.hasText(templateId)) {
            return false;
        }
        
        PriceTemplate template = this.getById(templateId);
        if (template == null) {
            return false;
        }
        
        template.setStatus(1);
        template.setUpdateTime(LocalDateTime.now());
        
        return this.updateById(template);
    }

    @Override
    public boolean disableTemplate(String templateId) {
        if (!StringUtils.hasText(templateId)) {
            return false;
        }
        
        PriceTemplate template = this.getById(templateId);
        if (template == null) {
            return false;
        }
        
        template.setStatus(0);
        template.setUpdateTime(LocalDateTime.now());
        
        return this.updateById(template);
    }

    @Override
    public String copyTemplate(String templateId, String newTemplateName) {
        if (!StringUtils.hasText(templateId) || !StringUtils.hasText(newTemplateName)) {
            return null;
        }
        
        PriceTemplate originalTemplate = this.getById(templateId);
        if (originalTemplate == null) {
            return null;
        }
        
        // 创建新模板
        PriceTemplate newTemplate = new PriceTemplate();
        newTemplate.setTemplateCode(generateTemplateCode());
        newTemplate.setTemplateName(newTemplateName);
        newTemplate.setDescription("复制自：" + originalTemplate.getTemplateName());
        newTemplate.setTemplateType(originalTemplate.getTemplateType());
        newTemplate.setBaseFreight(originalTemplate.getBaseFreight());
        newTemplate.setDistanceRate(originalTemplate.getDistanceRate());
        newTemplate.setWeightRate(originalTemplate.getWeightRate());
        newTemplate.setVolumeRate(originalTemplate.getVolumeRate());
        newTemplate.setFuelSurchargeRate(originalTemplate.getFuelSurchargeRate());
        newTemplate.setServiceRate(originalTemplate.getServiceRate());
        newTemplate.setInsuranceRate(originalTemplate.getInsuranceRate());
        newTemplate.setPackagingRate(originalTemplate.getPackagingRate());
        newTemplate.setUrgentRate(originalTemplate.getUrgentRate());
        newTemplate.setSpecialRequirementRate(originalTemplate.getSpecialRequirementRate());
        newTemplate.setCustomerDiscountRate(originalTemplate.getCustomerDiscountRate());
        newTemplate.setRegionalAdjustmentRate(originalTemplate.getRegionalAdjustmentRate());
        newTemplate.setSeasonalAdjustmentRate(originalTemplate.getSeasonalAdjustmentRate());
        newTemplate.setMinAmount(originalTemplate.getMinAmount());
        newTemplate.setMaxAmount(originalTemplate.getMaxAmount());
        newTemplate.setApplicableRegionCodes(originalTemplate.getApplicableRegionCodes());
        newTemplate.setApplicableCustomerLevels(originalTemplate.getApplicableCustomerLevels());
        newTemplate.setApplicableCargoTypes(originalTemplate.getApplicableCargoTypes());
        newTemplate.setApplicableVehicleTypes(originalTemplate.getApplicableVehicleTypes());
        newTemplate.setEffectiveStartTime(originalTemplate.getEffectiveStartTime());
        newTemplate.setEffectiveEndTime(originalTemplate.getEffectiveEndTime());
        newTemplate.setStatus(0); // 新模板默认禁用
        newTemplate.setPriority(originalTemplate.getPriority());
        newTemplate.setRemark("复制自：" + originalTemplate.getTemplateName());
        
        // 保存新模板
        this.save(newTemplate);
        
        log.info("成功复制价格模板，原模板ID：{}，新模板ID：{}", templateId, newTemplate.getId());
        
        return newTemplate.getId().toString();
    }

    @Override
    public boolean validateTemplate(PriceTemplate template) {
        if (template == null) {
            return false;
        }
        
        // 验证必填字段
        if (!StringUtils.hasText(template.getTemplateCode()) || 
            !StringUtils.hasText(template.getTemplateName()) || 
            template.getTemplateType() == null) {
            return false;
        }
        
        // 验证费率字段不能为负数
        if (template.getBaseFreight() != null && template.getBaseFreight().compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }
        
        if (template.getDistanceRate() != null && template.getDistanceRate().compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }
        
        if (template.getWeightRate() != null && template.getWeightRate().compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }
        
        if (template.getVolumeRate() != null && template.getVolumeRate().compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }
        
        // 验证时间范围
        if (template.getEffectiveStartTime() != null && template.getEffectiveEndTime() != null) {
            if (template.getEffectiveStartTime().isAfter(template.getEffectiveEndTime())) {
                return false;
            }
        }
        
        return true;
    }

    @Override
    public Object getTemplateStatistics() {
        // 统计模板总数
        long totalCount = this.count();
        
        // 统计启用模板数
        long enabledCount = this.count(new LambdaQueryWrapper<PriceTemplate>()
                .eq(PriceTemplate::getStatus, 1));
        
        // 统计禁用模板数
        long disabledCount = this.count(new LambdaQueryWrapper<PriceTemplate>()
                .eq(PriceTemplate::getStatus, 0));
        
        // 按类型统计
        long standardCount = this.count(new LambdaQueryWrapper<PriceTemplate>()
                .eq(PriceTemplate::getTemplateType, 1));
        
        long discountCount = this.count(new LambdaQueryWrapper<PriceTemplate>()
                .eq(PriceTemplate::getTemplateType, 2));
        
        long specialCount = this.count(new LambdaQueryWrapper<PriceTemplate>()
                .eq(PriceTemplate::getTemplateType, 3));
        
        return Map.of(
            "totalCount", totalCount,
            "enabledCount", enabledCount,
            "disabledCount", disabledCount,
            "standardCount", standardCount,
            "discountCount", discountCount,
            "specialCount", specialCount
        );
    }

    /**
     * 生成模板编码
     * 
     * @return 模板编码
     */
    private String generateTemplateCode() {
        return "TPL" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 8);
    }
}
