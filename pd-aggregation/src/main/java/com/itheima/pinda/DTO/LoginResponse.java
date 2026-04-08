package com.itheima.pinda.DTO;

import lombok.Data;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

/**
 * 登录响应DTO
 * 
 * @author pinda-tms
 */
@Data
@ApiModel(value = "登录响应", description = "用户登录成功后的响应信息")
public class LoginResponse {
    
    @ApiModelProperty(value = "用户ID", example = "1")
    private Long userId;
    
    @ApiModelProperty(value = "用户名", example = "admin")
    private String username;
    
    @ApiModelProperty(value = "昵称", example = "管理员")
    private String nickname;
    
    @ApiModelProperty(value = "邮箱", example = "admin@example.com")
    private String email;
    
    @ApiModelProperty(value = "手机号", example = "13800138000")
    private String mobile;
    
    @ApiModelProperty(value = "用户状态", example = "1")
    private Integer status;
    
    @ApiModelProperty(value = "访问令牌")
    private String token;
    
    @ApiModelProperty(value = "刷新令牌")
    private String refreshToken;
    
    @ApiModelProperty(value = "权限列表")
    private List<String> permissions;
    
    @ApiModelProperty(value = "角色列表")
    private List<String> roles;
    
    @ApiModelProperty(value = "登录时间")
    private Long loginTime;
    
    @ApiModelProperty(value = "过期时间")
    private Long expireTime;
}
