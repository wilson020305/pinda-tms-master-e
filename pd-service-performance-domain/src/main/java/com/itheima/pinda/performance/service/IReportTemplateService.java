package com.itheima.pinda.performance.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.performance.entity.ReportTemplate;

import java.util.List;
import java.util.Map;

/**
 * 报表模板Service接口
 */
public interface IReportTemplateService extends IService<ReportTemplate> {

    /**
     * 分页查询报表模板
     */
    IPage<ReportTemplate> page(Map<String, Object> params);

    /**
     * 根据报表类型查询模板
     */
    List<ReportTemplate> listByReportType(String reportType);

    /**
     * 根据模板类型查询模板
     */
    List<ReportTemplate> listByTemplateType(String templateType);

    /**
     * 启用模板
     */
    void enableTemplate(Long id);

    /**
     * 禁用模板
     */
    void disableTemplate(Long id);

    /**
     * 生成模板编码
     */
    String generateTemplateCode();
}
