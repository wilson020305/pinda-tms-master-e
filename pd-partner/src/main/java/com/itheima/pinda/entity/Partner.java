package com.itheima.pinda.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.itheima.pinda.enums.PartnerStatus;
import com.itheima.pinda.enums.PartnerType;
import com.itheima.pinda.enums.CreditLevel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 合作伙伴实体类
 *
 * @author itheima
 * @since 2025-01-14
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_partner")
public class Partner implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 合作伙伴ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 合作伙伴编码
     */
    @TableField("partner_code")
    private String partnerCode;

    /**
     * 合作伙伴名称
     */
    @TableField("partner_name")
    private String partnerName;

    /**
     * 合作伙伴类型
     */
    @TableField("partner_type")
    private PartnerType partnerType;

    /**
     * 营业执照号
     */
    @TableField("business_license")
    private String businessLicense;

    /**
     * 联系人
     */
    @TableField("contact_person")
    private String contactPerson;

    /**
     * 联系电话
     */
    @TableField("contact_phone")
    private String contactPhone;

    /**
     * 联系邮箱
     */
    @TableField("contact_email")
    private String contactEmail;

    /**
     * 省份
     */
    @TableField("province")
    private String province;

    /**
     * 城市
     */
    @TableField("city")
    private String city;

    /**
     * 区县
     */
    @TableField("district")
    private String district;

    /**
     * 详细地址
     */
    @TableField("address_detail")
    private String addressDetail;

    /**
     * 经营范围
     */
    @TableField("business_scope")
    private String businessScope;

    /**
     * 描述信息
     */
    @TableField("description")
    private String description;

    /**
     * 状态
     */
    @TableField("status")
    private PartnerStatus status;

    /**
     * 信用等级
     */
    @TableField("credit_level")
    private CreditLevel creditLevel;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 创建人ID
     */
    @TableField(value = "create_user_id", fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 更新人ID
     */
    @TableField(value = "update_user_id", fill = FieldFill.INSERT_UPDATE)
    private Long updateUserId;

    /**
     * 是否删除：0-未删除，1-已删除
     */
    @TableField("is_deleted")
    @TableLogic
    private Integer isDeleted;

    /**
     * 获取完整地址
     */
    public String getFullAddress() {
        StringBuilder address = new StringBuilder();
        if (province != null) address.append(province);
        if (city != null) address.append(city);
        if (district != null) address.append(district);
        if (addressDetail != null) address.append(addressDetail);
        return address.toString();
    }
}
