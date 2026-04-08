package com.itheima.pinda.rate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.rate.entity.PriceTemplate;

import java.util.List;

/**
 * 价格模板服务接口
 * 用于管理价格模板的CRUD操作
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
public interface IPriceTemplateService extends IService<PriceTemplate> {

    /**
     * 分页查询价格模板
     * 
     * @param page 分页参数
     * @param templateName 模板名称
     * @param templateType 模板类型
     * @param status 状态
     * @return 分页结果
     */
    IPage<PriceTemplate> pageQuery(IPage<PriceTemplate> page, String templateName, Integer templateType, Integer status);

    /**
     * 根据模板编码查询价格模板
     * 
     * @param templateCode 模板编码
     * @return 价格模板
     */
    PriceTemplate getByTemplateCode(String templateCode);

    /**
     * 根据适用条件查询价格模板
     * 
     * @param regionCode 地区编码
     * @param customerLevel 客户等级
     * @param cargoTypeCode 货物类型编码
     * @param vehicleTypeCode 车型编码
     * @return 适用的价格模板列表
     */
    List<PriceTemplate> getApplicableTemplates(String regionCode, Integer customerLevel, String cargoTypeCode, String vehicleTypeCode);

    /**
     * 启用价格模板
     * 
     * @param templateId 模板ID
     * @return 是否成功
     */
    boolean enableTemplate(String templateId);

    /**
     * 禁用价格模板
     * 
     * @param templateId 模板ID
     * @return 是否成功
     */
    boolean disableTemplate(String templateId);

    /**
     * 复制价格模板
     * 
     * @param templateId 原模板ID
     * @param newTemplateName 新模板名称
     * @return 新模板ID
     */
    String copyTemplate(String templateId, String newTemplateName);

    /**
     * 验证价格模板配置
     * 
     * @param template 价格模板
     * @return 验证结果
     */
    boolean validateTemplate(PriceTemplate template);

    /**
     * 获取价格模板统计信息
     * 
     * @return 统计信息
     */
    Object getTemplateStatistics();
}
