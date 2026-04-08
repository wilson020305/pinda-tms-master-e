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
 * 角色实体类
 * 
 * @author TMS开发团队
 * @since 2025-08-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_role")
@ApiModel(value = "Role对象", description = "角色")
public class Role implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @ApiModelProperty("主键ID")
    private Long id;

    /**
     * 角色编码
     */
    @TableField("code")
    @ApiModelProperty("角色编码")
    private String code;

    /**
     * 角色名称
     */
    @TableField("name")
    @ApiModelProperty("角色名称")
    private String name;

    /**
     * 角色描述
     */
    @TableField("description")
    @ApiModelProperty("角色描述")
    private String description;

    /**
     * 角色类型：1-系统角色，2-业务角色
     */
    @TableField("type")
    @ApiModelProperty("角色类型：1-系统角色，2-业务角色")
    private Integer type;

    /**
     * 状态：0-禁用，1-启用
     */
    @TableField("status")
    @ApiModelProperty("状态：0-禁用，1-启用")
    private Integer status;

    /**
     * 父角色ID
     */
    @TableField("parent_id")
    @ApiModelProperty("父角色ID")
    private String parentId;

    /**
     * 排序
     */
    @TableField("sort")
    @ApiModelProperty("排序")
    private Integer sort;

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
