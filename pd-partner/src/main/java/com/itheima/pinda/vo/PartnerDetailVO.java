package com.itheima.pinda.vo;

import com.itheima.pinda.enums.CreditLevel;
import com.itheima.pinda.enums.PartnerStatus;
import com.itheima.pinda.enums.PartnerType;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 合作伙伴详情VO
 *
 * @author itheima
 * @since 2025-01-14
 */
@Data
@ApiModel(value = "PartnerDetailVO", description = "合作伙伴详情信息")
public class PartnerDetailVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 合作伙伴ID
     */
    @ApiModelProperty(value = "合作伙伴ID", example = "1")
    private Long id;

    /**
     * 合作伙伴编码
     */
    @ApiModelProperty(value = "合作伙伴编码", example = "CUST001")
    private String partnerCode;

    /**
     * 合作伙伴名称
     */
    @ApiModelProperty(value = "合作伙伴名称", example = "北京物流有限公司")
    private String partnerName;

    /**
     * 合作伙伴类型
     */
    @ApiModelProperty(value = "合作伙伴类型", example = "CARRIER")
    private PartnerType partnerType;

    /**
     * 合作伙伴类型文本
     */
    @ApiModelProperty(value = "合作伙伴类型文本", example = "承运商")
    private String partnerTypeText;

    /**
     * 营业执照号
     */
    @ApiModelProperty(value = "营业执照号", example = "91110000123456789X")
    private String businessLicense;

    /**
     * 联系人
     */
    @ApiModelProperty(value = "联系人", example = "张三")
    private String contactPerson;

    /**
     * 联系电话
     */
    @ApiModelProperty(value = "联系电话", example = "13800138000")
    private String contactPhone;

    /**
     * 联系邮箱
     */
    @ApiModelProperty(value = "联系邮箱", example = "zhangsan@example.com")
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
     * 完整地址
     */
    @ApiModelProperty(value = "完整地址", example = "北京市北京市朝阳区建国路88号")
    private String fullAddress;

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

    /**
     * 状态
     */
    @ApiModelProperty(value = "状态", example = "ACTIVE")
    private PartnerStatus status;

    /**
     * 状态文本
     */
    @ApiModelProperty(value = "状态文本", example = "正常")
    private String statusText;

    /**
     * 信用等级
     */
    @ApiModelProperty(value = "信用等级", example = "A")
    private CreditLevel creditLevel;

    /**
     * 信用等级文本
     */
    @ApiModelProperty(value = "信用等级文本", example = "优秀")
    private String creditLevelText;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", example = "2025-01-14 09:00:00")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间", example = "2025-01-14 15:30:00")
    private LocalDateTime updateTime;

    /**
     * 设置类型文本
     */
    public void setPartnerTypeText() {
        if (this.partnerType != null) {
            this.partnerTypeText = this.partnerType.getName();
        }
    }

    /**
     * 设置状态文本
     */
    public void setStatusText() {
        if (this.status != null) {
            this.statusText = this.status.getName();
        }
    }

    /**
     * 设置信用等级文本
     */
    public void setCreditLevelText() {
        if (this.creditLevel != null) {
            this.creditLevelText = this.creditLevel.getName();
        }
    }

    /**
     * 设置完整地址
     */
    public void setFullAddress() {
        StringBuilder address = new StringBuilder();
        if (province != null) address.append(province);
        if (city != null) address.append(city);
        if (district != null) address.append(district);
        if (addressDetail != null) address.append(addressDetail);
        this.fullAddress = address.toString();
    }
}
