package com.itheima.pinda.rate.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.base.entity.SuperEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 价格模板规则关联实体
 * 用于管理价格模板与费率规则的关联关系
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_price_template_rule")
@ApiModel(value = "PriceTemplateRule", description = "价格模板规则关联")
public class PriceTemplateRule extends SuperEntity<Long> {

    @ApiModelProperty("关联ID")
    @NotBlank(message = "关联ID不能为空")
    private String id;

    @ApiModelProperty("价格模板ID")
    @NotBlank(message = "价格模板ID不能为空")
    private String templateId;

    @ApiModelProperty("费率规则ID")
    @NotBlank(message = "费率规则ID不能为空")
    private String ruleId;

    @ApiModelProperty("规则顺序")
    @NotNull(message = "规则顺序不能为空")
    private Integer ruleOrder;

    @ApiModelProperty("规则权重")
    private Integer ruleWeight;

    @ApiModelProperty("是否启用：1-启用，0-禁用")
    @NotNull(message = "启用状态不能为空")
    private Integer isEnabled;

    @ApiModelProperty("备注")
    private String remark;
}
