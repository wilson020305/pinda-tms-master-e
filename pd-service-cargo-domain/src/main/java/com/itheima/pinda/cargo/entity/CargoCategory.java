package com.itheima.pinda.cargo.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.itheima.pinda.base.entity.SuperEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;

/**
 * 货物分类实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("cargo_category")
@ApiModel(value = "CargoCategory", description = "货物分类")
public class CargoCategory extends SuperEntity<Long> {

    // id字段已在SuperEntity中定义，无需重复定义
    
    @ApiModelProperty("分类名称")
    @NotBlank(message = "分类名称不能为空")
    private String name;
    
    @ApiModelProperty("分类编码")
    @NotBlank(message = "分类编码不能为空")
    private String code;
    
    @ApiModelProperty("父分类ID")
    @JsonProperty("parentId")
    private Long parentId;
    
    @ApiModelProperty("分类层级")
    private Integer level;
    
    @ApiModelProperty("排序")
    @JsonProperty("sortOrder")
    private Integer sort;
    
    @ApiModelProperty("分类描述")
    private String description;
    
    @ApiModelProperty("是否危险品")
    @JsonProperty("isDangerous")
    private Boolean isDangerous;
    
    @ApiModelProperty("运输要求")
    @JsonProperty("transportRequirements")
    private String transportRequirements;
    
    @ApiModelProperty("存储要求")
    @JsonProperty("storageRequirements")
    private String storageRequirements;
    
    @ApiModelProperty("状态")
    private String status; // ENABLED-启用, DISABLED-禁用
    
    @ApiModelProperty("图标")
    @JsonProperty("icon")
    private String icon;
    
    @ApiModelProperty("备注")
    private String remark;
}
