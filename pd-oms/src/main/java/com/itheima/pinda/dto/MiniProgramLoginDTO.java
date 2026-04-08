package com.itheima.pinda.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;
import java.io.Serializable;

/**
 * 小程序登录参数
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@Builder
@ApiModel(value = "MiniProgramLoginDTO", description = "小程序登录参数")
public class MiniProgramLoginDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @ApiModelProperty(value = "微信授权码", required = true)
    @NotEmpty(message = "微信授权码不能为空")
    private String code;
    
    @ApiModelProperty(value = "用户昵称")
    private String nickName;
    
    @ApiModelProperty(value = "用户头像")
    private String avatarUrl;
    
    @ApiModelProperty(value = "性别 0-未知 1-男 2-女")
    private Integer gender;
    
    @ApiModelProperty(value = "国家")
    private String country;
    
    @ApiModelProperty(value = "省份")
    private String province;
    
    @ApiModelProperty(value = "城市")
    private String city;
    
    @ApiModelProperty(value = "语言")
    private String language;
}
