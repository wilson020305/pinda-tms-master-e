package com.itheima.pinda.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 权限实体类
 * 
 * @author TMS开发团队
 * @since 2025-08-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_permission")
@ApiModel(value = "Permission对象", description = "权限")
public class Permission implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @ApiModelProperty("主键ID")
    private String id;

    /**
     * 权限编码
     */
    @TableField("code")
    @ApiModelProperty("权限编码")
    private String code;

    /**
     * 权限名称
     */
    @TableField("name")
    @ApiModelProperty("权限名称")
    private String name;

    /**
     * 权限描述
     */
    @TableField("description")
    @ApiModelProperty("权限描述")
    private String description;

    /**
     * 权限类型：1-菜单，2-按钮，3-数据
     */
    @TableField("type")
    @ApiModelProperty("权限类型：1-菜单，2-按钮，3-数据")
    private Integer type;

    /**
     * 状态：0-禁用，1-启用
     */
    @TableField("status")
    @ApiModelProperty("状态：0-禁用，1-启用")
    private Integer status;

    /**
     * 父权限ID
     */
    @TableField("parent_id")
    @ApiModelProperty("父权限ID")
    private String parentId;

    /**
     * 权限路径
     */
    @TableField("path")
    @ApiModelProperty("权限路径")
    private String path;

    /**
     * 权限URL
     */
    @TableField("url")
    @ApiModelProperty("权限URL")
    private String url;

    /**
     * 权限图标
     */
    @TableField("icon")
    @ApiModelProperty("权限图标")
    private String icon;

    /**
     * 排序
     */
    @TableField("sort")
    @ApiModelProperty("排序")
    private Integer sort;

    /**
     * 组件名称
     */
    @TableField("component")
    @ApiModelProperty("组件名称")
    private String component;

    /**
     * 是否外链：0-否，1-是
     */
    @TableField("is_external")
    @ApiModelProperty("是否外链：0-否，1-是")
    private Integer isExternal;

    /**
     * 是否缓存：0-否，1-是
     */
    @TableField("is_cache")
    @ApiModelProperty("是否缓存：0-否，1-是")
    private Integer isCache;

    /**
     * 是否显示：0-否，1-是
     */
    @TableField("is_visible")
    @ApiModelProperty("是否显示：0-否，1-是")
    private Integer isVisible;

    /**
     * 备注
     */
    @TableField("remark")
    @ApiModelProperty("备注")
    private String remark;

    /**
     * 创建时间
     */
    @TableField("create_time")
    @ApiModelProperty("创建时间")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField("update_time")
    @ApiModelProperty("更新时间")
    private LocalDateTime updateTime;

    /**
     * 创建人
     */
    @TableField("create_user")
    @ApiModelProperty("创建人")
    private String createUser;

    /**
     * 更新人
     */
    @TableField("update_user")
    @ApiModelProperty("更新人")
    private String updateUser;

    /**
     * 是否删除：0-未删除，1-已删除
     */
    @TableField("is_deleted")
    @ApiModelProperty("是否删除：0-未删除，1-已删除")
    private Integer isDeleted;
}
