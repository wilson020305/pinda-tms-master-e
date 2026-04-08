package com.itheima.pinda.DTO;

import lombok.Data;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 登录请求DTO
 * 
 * @author pinda-tms
 */
@Data
@ApiModel(value = "登录请求", description = "用户登录请求参数")
public class LoginRequest {
    
    @ApiModelProperty(value = "用户名", required = true, example = "admin")
    private String username;
    
    @ApiModelProperty(value = "密码", required = true, example = "123456")
    private String password;
    
    @ApiModelProperty(value = "验证码", required = false)
    private String captcha;
    
    @ApiModelProperty(value = "验证码标识", required = false)
    private String captchaKey;
}
