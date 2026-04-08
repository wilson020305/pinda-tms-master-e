package com.itheima.pinda.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户实体类 - 简化版，只包含数据库中实际存在的字段
 *
 * @author TMS开发团队
 * @since 2025-08-17
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_user")
@ApiModel(value = "User", description = "用户")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @ApiModelProperty("用户ID")
    private Long id;

    /**
     * 用户名
     */
    @TableField("username")
    @ApiModelProperty("用户名")
    private String username;

    /**
     * 密码
     */
    @TableField("password")
    @ApiModelProperty("密码")
    private String password;

    /**
     * 真实姓名
     */
    @TableField("real_name")
    @ApiModelProperty("真实姓名")
    private String realName;

    /**
     * 手机号
     */
    @TableField("phone")
    @ApiModelProperty("手机号")
    private String phone;

    /**
     * 邮箱
     */
    @TableField("email")
    @ApiModelProperty("邮箱")
    private String email;

    /**
     * 用户状态：1-正常，0-禁用
     */
    @TableField("status")
    @ApiModelProperty("用户状态：1-正常，0-禁用")
    private Integer status;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @ApiModelProperty("创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    @ApiModelProperty("更新时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 是否删除：0-未删除，1-已删除
     */
    @TableField("is_deleted")
    @TableLogic
    @ApiModelProperty("是否删除：0-未删除，1-已删除")
    private Integer isDeleted;

    // ========== 以下是兼容性方法，用于支持旧代码 ==========

    /**
     * 获取昵称 - 兼容方法，返回真实姓名
     */
    public String getNickname() {
        return this.realName;
    }

    /**
     * 设置昵称 - 兼容方法，实际设置真实姓名
     */
    public void setNickname(String nickname) {
        this.realName = nickname;
    }

    /**
     * 获取认证ID - 兼容方法，返回用户ID的字符串形式
     */
    public String getAuthId() {
        return this.id != null ? this.id.toString() : null;
    }

    /**
     * 设置认证ID - 兼容方法，暂不实现
     */
    public void setAuthId(String authId) {
        // 兼容方法，不实际设置
    }

    /**
     * 获取最后登录时间 - 兼容方法，返回更新时间
     */
    public LocalDateTime getLastLoginTime() {
        return this.updateTime;
    }

    /**
     * 设置最后登录时间 - 兼容方法，实际设置更新时间
     */
    public void setLastLoginTime(LocalDateTime lastLoginTime) {
        this.updateTime = lastLoginTime;
    }

    /**
     * 获取用户类型 - 兼容方法，根据用户名推断类型
     */
    public Integer getUserType() {
        if (this.username == null) return 1; // 默认客户

        if (this.username.contains("admin")) return 3; // 管理员
        if (this.username.contains("manager")) return 2; // 客户经理
        if (this.username.contains("dispatcher")) return 4; // 调度员
        return 1; // 默认客户
    }

    /**
     * 设置用户类型 - 兼容方法，暂不实现
     */
    public void setUserType(Integer userType) {
        // 兼容方法，不实际设置
    }

    /**
     * 获取角色编码 - 兼容方法
     */
    public String getRoleCode() {
        Integer type = getUserType();
        switch (type) {
            case 1: return "CUSTOMER";
            case 2: return "CUSTOMER_MANAGER";
            case 3: return "ADMIN";
            case 4: return "DISPATCHER";
            default: return "CUSTOMER";
        }
    }

    /**
     * 设置角色编码 - 兼容方法，暂不实现
     */
    public void setRoleCode(String roleCode) {
        // 兼容方法，不实际设置
    }

    /**
     * 获取角色名称 - 兼容方法
     */
    public String getRoleName() {
        Integer type = getUserType();
        switch (type) {
            case 1: return "客户";
            case 2: return "客户经理";
            case 3: return "管理员";
            case 4: return "调度员";
            default: return "客户";
        }
    }

    /**
     * 设置角色名称 - 兼容方法，暂不实现
     */
    public void setRoleName(String roleName) {
        // 兼容方法，不实际设置
    }
}
