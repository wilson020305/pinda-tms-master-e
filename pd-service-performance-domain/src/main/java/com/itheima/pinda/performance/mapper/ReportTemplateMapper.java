package com.itheima.pinda.performance.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.performance.entity.ReportTemplate;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 报表模板Mapper接口
 */
@Mapper
public interface ReportTemplateMapper extends BaseMapper<ReportTemplate> {

    /**
     * 分页查询报表模板
     */
    IPage<ReportTemplate> selectPage(Page<ReportTemplate> page, @Param("params") Map<String, Object> params);

    /**
     * 根据报表类型查询模板
     */
    List<ReportTemplate> selectByReportType(@Param("reportType") String reportType);

    /**
     * 根据模板类型查询模板
     */
    List<ReportTemplate> selectByTemplateType(@Param("templateType") String templateType);
}
