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
 * 合作伙伴列表VO
 *
 * @author itheima
 * @since 2025-01-14
 */
@Data
@ApiModel(value = "PartnerVO", description = "合作伙伴列表信息")
public class PartnerVO implements Serializable {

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
     * 完整地址
     */
    @ApiModelProperty(value = "完整地址", example = "北京市北京市朝阳区建国路88号")
    private String fullAddress;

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
     * 最后活跃时间
     */
    @ApiModelProperty(value = "最后活跃时间", example = "2025-01-14 15:30:00")
    private LocalDateTime lastActiveTime;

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
}
