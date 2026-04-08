package com.itheima.pinda.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.itheima.pinda.enums.ApplicationStatus;
import com.itheima.pinda.enums.PartnerType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_partner_application")
public class Application implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("application_code")
    private String applicationCode;

    @TableField("partner_name")
    private String partnerName;

    @TableField("partner_type")
    private PartnerType partnerType;

    @TableField("business_license")
    private String businessLicense;

    @TableField("contact_person")
    private String contactPerson;

    @TableField("contact_phone")
    private String contactPhone;

    @TableField("contact_email")
    private String contactEmail;

    @TableField("province")
    private String province;

    @TableField("city")
    private String city;

    @TableField("district")
    private String district;

    @TableField("address_detail")
    private String addressDetail;

    @TableField("business_scope")
    private String businessScope;

    @TableField("description")
    private String description;

    @TableField("status")
    private ApplicationStatus status;

    @TableField("review_time")
    private LocalDateTime reviewTime;

    @TableField("review_user_id")
    private Long reviewUserId;

    @TableField("review_comment")
    private String reviewComment;

    @TableField("partner_id")
    private Long partnerId;

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}

