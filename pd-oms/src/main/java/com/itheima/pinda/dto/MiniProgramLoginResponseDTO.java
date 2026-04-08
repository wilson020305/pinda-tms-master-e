package com.itheima.pinda.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 小程序登录响应信息
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@Builder
@ApiModel(value = "MiniProgramLoginResponseDTO", description = "小程序登录响应信息")
public class MiniProgramLoginResponseDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @ApiModelProperty(value = "用户ID")
    private String userId;
    
    @ApiModelProperty(value = "用户昵称")
    private String nickName;
    
    @ApiModelProperty(value = "用户头像")
    private String avatarUrl;
    
    @ApiModelProperty(value = "手机号")
    private String phone;
    
    @ApiModelProperty(value = "用户角色")
    private String userRole;
    
    @ApiModelProperty(value = "JWT Token")
    private String token;
    
    @ApiModelProperty(value = "Token过期时间（毫秒）")
    private Long expireTime;
    
    @ApiModelProperty(value = "是否首次登录")
    private Boolean isFirstLogin;
}
