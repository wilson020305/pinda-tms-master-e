package com.itheima.pinda.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.itheima.pinda.enums.AgreementStatus;
import com.itheima.pinda.enums.AgreementType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_partner_agreement")
public class Agreement implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("agreement_code")
    private String agreementCode;

    @TableField("partner_id")
    private Long partnerId;

    @TableField("template_id")
    private Long templateId;

    @TableField("agreement_name")
    private String agreementName;

    @TableField("agreement_type")
    private AgreementType agreementType;

    @TableField("content")
    private String content;

    @TableField("start_date")
    private LocalDate startDate;

    @TableField("end_date")
    private LocalDate endDate;

    @TableField("status")
    private AgreementStatus status;

    @TableField("sign_time")
    private LocalDateTime signTime;

    @TableField("partner_signer")
    private String partnerSigner;

    @TableField("company_signer")
    private String companySigner;

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField("create_user_id")
    private Long createUserId;
}

