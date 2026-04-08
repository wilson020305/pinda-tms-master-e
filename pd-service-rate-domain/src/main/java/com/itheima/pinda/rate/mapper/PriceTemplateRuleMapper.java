package com.itheima.pinda.rate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.rate.entity.PriceTemplateRule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 价格模板规则关联Mapper接口
 * 用于数据访问操作
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
@Mapper
public interface PriceTemplateRuleMapper extends BaseMapper<PriceTemplateRule> {

    /**
     * 根据价格模板ID查询关联的规则
     * 
     * @param templateId 价格模板ID
     * @return 规则关联列表
     */
    List<PriceTemplateRule> selectByTemplateId(@Param("templateId") String templateId);

    /**
     * 根据费率规则ID查询关联的模板
     * 
     * @param ruleId 费率规则ID
     * @return 模板关联列表
     */
    List<PriceTemplateRule> selectByRuleId(@Param("ruleId") String ruleId);

    /**
     * 根据模板ID和规则ID查询关联
     * 
     * @param templateId 价格模板ID
     * @param ruleId 费率规则ID
     * @return 关联记录
     */
    PriceTemplateRule selectByTemplateAndRule(@Param("templateId") String templateId, 
                                            @Param("ruleId") String ruleId);

    /**
     * 根据模板ID删除所有关联
     * 
     * @param templateId 价格模板ID
     * @return 删除记录数
     */
    int deleteByTemplateId(@Param("templateId") String templateId);

    /**
     * 根据规则ID删除所有关联
     * 
     * @param ruleId 费率规则ID
     * @return 删除记录数
     */
    int deleteByRuleId(@Param("ruleId") String ruleId);

    /**
     * 批量插入模板规则关联
     * 
     * @param templateRules 模板规则关联列表
     * @return 插入记录数
     */
    int batchInsert(@Param("templateRules") List<PriceTemplateRule> templateRules);

    /**
     * 更新规则顺序
     * 
     * @param templateId 价格模板ID
     * @param ruleId 费率规则ID
     * @param ruleOrder 规则顺序
     * @return 更新记录数
     */
    int updateRuleOrder(@Param("templateId") String templateId, 
                       @Param("ruleId") String ruleId, 
                       @Param("ruleOrder") Integer ruleOrder);

    /**
     * 更新规则权重
     * 
     * @param templateId 价格模板ID
     * @param ruleId 费率规则ID
     * @param ruleWeight 规则权重
     * @return 更新记录数
     */
    int updateRuleWeight(@Param("templateId") String templateId, 
                        @Param("ruleId") String ruleId, 
                        @Param("ruleWeight") Integer ruleWeight);

    /**
     * 启用/禁用规则关联
     * 
     * @param templateId 价格模板ID
     * @param ruleId 费率规则ID
     * @param isEnabled 是否启用
     * @return 更新记录数
     */
    int updateEnabledStatus(@Param("templateId") String templateId, 
                           @Param("ruleId") String ruleId, 
                           @Param("isEnabled") Integer isEnabled);
}
