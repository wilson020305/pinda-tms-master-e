package com.itheima.pinda.cargo.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * 货物分类实体
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("cargo_category")
@ApiModel(value = "货物分类", description = "货物分类信息")
public class CargoCategory {
    
    @ApiModelProperty("分类ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    @ApiModelProperty("分类编码")
    @NotBlank(message = "分类编码不能为空")
    @Size(max = 50, message = "分类编码长度不能超过50个字符")
    @TableField("code")
    private String code;
    
    @ApiModelProperty("分类名称")
    @NotBlank(message = "分类名称不能为空")
    @Size(max = 100, message = "分类名称长度不能超过100个字符")
    @TableField("name")
    private String name;
    
    @ApiModelProperty("分类描述")
    @Size(max = 500, message = "分类描述长度不能超过500个字符")
    @TableField("description")
    private String description;
    
    @ApiModelProperty("父级分类ID")
    @TableField("parent_id")
    @JsonProperty("parentId")
    private Long parentId;
    
    @ApiModelProperty("分类层级")
    @TableField("level")
    private Integer level;
    
    @ApiModelProperty("排序号")
    @TableField("sort_order")
    @JsonProperty("sortOrder")
    private Integer sortOrder;
    
    @ApiModelProperty("是否危险品")
    @TableField("is_dangerous")
    @JsonProperty("isDangerous")
    private Boolean isDangerous;
    
    @ApiModelProperty("危险等级")
    @TableField("danger_level")
    @JsonProperty("dangerLevel")
    private String dangerLevel;
    
    @ApiModelProperty("状态")
    @TableField("status")
    private String status;
    
    @ApiModelProperty("图标")
    @TableField("icon")
    @JsonProperty("icon")
    private String icon;
    
    @ApiModelProperty("创建时间")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonProperty("createTime")
    private LocalDateTime createTime;
    
    @ApiModelProperty("更新时间")
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonProperty("updateTime")
    private LocalDateTime updateTime;
    
    @ApiModelProperty("创建人")
    @TableField(value = "create_user", fill = FieldFill.INSERT)
    @JsonProperty("createUser")
    private Long createUser;
    
    @ApiModelProperty("更新人")
    @TableField(value = "update_user", fill = FieldFill.INSERT_UPDATE)
    @JsonProperty("updateUser")
    private Long updateUser;
    
    @ApiModelProperty("是否删除")
    @TableLogic
    @TableField("deleted")
    private Integer deleted;
}
