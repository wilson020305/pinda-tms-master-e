package com.itheima.pinda.dto;

import com.itheima.pinda.enums.PartnerType;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.io.Serializable;

/**
 * 合作伙伴创建DTO
 *
 * @author itheima
 * @since 2025-01-14
 */
@Data
@ApiModel(value = "PartnerCreateDTO", description = "合作伙伴创建参数")
public class PartnerCreateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 合作伙伴名称
     */
    @ApiModelProperty(value = "合作伙伴名称", required = true, example = "北京物流有限公司")
    @NotBlank(message = "合作伙伴名称不能为空")
    private String partnerName;

    /**
     * 合作伙伴类型
     */
    @ApiModelProperty(value = "合作伙伴类型", required = true, example = "CARRIER")
    @NotNull(message = "合作伙伴类型不能为空")
    private PartnerType partnerType;

    /**
     * 营业执照号
     */
    @ApiModelProperty(value = "营业执照号", example = "91110000123456789X")
    private String businessLicense;

    /**
     * 联系人
     */
    @ApiModelProperty(value = "联系人", required = true, example = "张三")
    @NotBlank(message = "联系人不能为空")
    private String contactPerson;

    /**
     * 联系电话
     */
    @ApiModelProperty(value = "联系电话", required = true, example = "13800138000")
    @NotBlank(message = "联系电话不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "联系电话格式不正确")
    private String contactPhone;

    /**
     * 联系邮箱
     */
    @ApiModelProperty(value = "联系邮箱", example = "zhangsan@example.com")
    @Email(message = "邮箱格式不正确")
    private String contactEmail;

    /**
     * 省份
     */
    @ApiModelProperty(value = "省份", example = "北京市")
    private String province;

    /**
     * 城市
     */
    @ApiModelProperty(value = "城市", example = "北京市")
    private String city;

    /**
     * 区县
     */
    @ApiModelProperty(value = "区县", example = "朝阳区")
    private String district;

    /**
     * 详细地址
     */
    @ApiModelProperty(value = "详细地址", example = "建国路88号")
    private String addressDetail;

    /**
     * 经营范围
     */
    @ApiModelProperty(value = "经营范围", example = "货物运输")
    private String businessScope;

    /**
     * 描述信息
     */
    @ApiModelProperty(value = "描述信息", example = "专业从事货物运输服务")
    private String description;
}
