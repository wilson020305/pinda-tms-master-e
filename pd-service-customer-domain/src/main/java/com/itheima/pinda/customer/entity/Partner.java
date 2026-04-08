package com.itheima.pinda.customer.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 合作伙伴信息实体类
 * 
 * @author TMS开发团队
 * @since 2025-01-14
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_partner")
public class Partner implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 合作伙伴编码
     */
    @NotBlank(message = "合作伙伴编码不能为空")
    @Size(max = 50, message = "合作伙伴编码长度不能超过50个字符")
    @TableField("partner_code")
    private String partnerCode;

    /**
     * 合作伙伴名称
     */
    @NotBlank(message = "合作伙伴名称不能为空")
    @Size(max = 200, message = "合作伙伴名称长度不能超过200个字符")
    @TableField("partner_name")
    private String partnerName;

    /**
     * 合作伙伴类型：carrier-承运商，warehouse-仓储商，supplier-供应商，agent-代理商
     */
    @NotBlank(message = "合作伙伴类型不能为空")
    @Size(max = 20, message = "合作伙伴类型长度不能超过20个字符")
    @TableField("partner_type")
    private String partnerType;

    /**
     * 营业执照号
     */
    @Size(max = 100, message = "营业执照号长度不能超过100个字符")
    @TableField("business_license")
    private String businessLicense;

    /**
     * 税务登记号
     */
    @Size(max = 100, message = "税务登记号长度不能超过100个字符")
    @TableField("tax_number")
    private String taxNumber;

    /**
     * 法人代表
     */
    @Size(max = 50, message = "法人代表长度不能超过50个字符")
    @TableField("legal_person")
    private String legalPerson;

    /**
     * 联系人
     */
    @NotBlank(message = "联系人不能为空")
    @Size(max = 50, message = "联系人长度不能超过50个字符")
    @TableField("contact_person")
    private String contactPerson;

    /**
     * 联系电话
     */
    @NotBlank(message = "联系电话不能为空")
    @Size(max = 20, message = "联系电话长度不能超过20个字符")
    @TableField("contact_phone")
    private String contactPhone;

    /**
     * 联系邮箱
     */
    @Size(max = 100, message = "联系邮箱长度不能超过100个字符")
    @TableField("contact_email")
    private String contactEmail;

    /**
     * 联系地址
     */
    @TableField("contact_address")
    private String contactAddress;

    /**
     * 服务区域
     */
    @TableField("service_area")
    private String serviceArea;

    /**
     * 服务类型
     */
    @Size(max = 200, message = "服务类型长度不能超过200个字符")
    @TableField("service_type")
    private String serviceType;

    /**
     * 合作等级：normal-普通，premium-优质，strategic-战略
     */
    @TableField("cooperation_level")
    private String cooperationLevel;

    /**
     * 状态：active-活跃，inactive-非活跃，suspended-暂停
     */
    @TableField("status")
    private String status;

    /**
     * 信用评级：A+，A，A-，B+，B，B-，C
     */
    @TableField("credit_rating")
    private String creditRating;

    /**
     * 合同开始日期
     */
    @TableField("contract_start_date")
    private LocalDate contractStartDate;

    /**
     * 合同结束日期
     */
    @TableField("contract_end_date")
    private LocalDate contractEndDate;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 创建人
     */
    @TableField("create_user")
    private Long createUser;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新人
     */
    @TableField("update_user")
    private Long updateUser;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 是否删除：0-否，1-是
     */
    @TableLogic
    @TableField("is_deleted")
    private Integer isDeleted;
}
