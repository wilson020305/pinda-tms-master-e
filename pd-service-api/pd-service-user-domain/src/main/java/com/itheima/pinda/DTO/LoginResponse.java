package com.itheima.pinda.DTO;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 登录响应DTO
 * @author pinda
 * @since 2025-08-12
 */
@Data
@ApiModel(value = "登录响应")
public class LoginResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "用户ID")
    private String userId;

    @ApiModelProperty(value = "用户名")
    private String username;

    @ApiModelProperty(value = "用户姓名")
    private String realName;

    @ApiModelProperty(value = "手机号")
    private String phone;

    @ApiModelProperty(value = "头像")
    private String avatar;

    @ApiModelProperty(value = "JWT Token")
    private String token;

    @ApiModelProperty(value = "刷新Token")
    private String refreshToken;

    @ApiModelProperty(value = "Token过期时间")
    private Long expiresIn;

    @ApiModelProperty(value = "用户角色列表")
    private List<String> roles;

    @ApiModelProperty(value = "用户权限列表")
    private List<String> permissions;

    @ApiModelProperty(value = "登录时间")
    private String loginTime;
}
