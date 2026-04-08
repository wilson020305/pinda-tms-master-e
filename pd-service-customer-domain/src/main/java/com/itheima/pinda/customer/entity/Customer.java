package com.itheima.pinda.customer.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 客户信息实体类
 * 
 * @author TMS开发团队
 * @since 2025-01-14
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_customer")
public class Customer implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 客户编码
     */
    @NotBlank(message = "客户编码不能为空")
    @Size(max = 50, message = "客户编码长度不能超过50个字符")
    @TableField("customer_code")
    private String customerCode;

    /**
     * 客户名称
     */
    @NotBlank(message = "客户名称不能为空")
    @Size(max = 200, message = "客户名称长度不能超过200个字符")
    @TableField("customer_name")
    private String customerName;

    /**
     * 客户类型：enterprise-企业客户，personal-个人客户，vip-VIP客户
     */
    @NotBlank(message = "客户类型不能为空")
    @Size(max = 20, message = "客户类型长度不能超过20个字符")
    @TableField("customer_type")
    private String customerType;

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
     * 信用额度
     */
    @TableField("credit_limit")
    private BigDecimal creditLimit;

    /**
     * 付款条件
     */
    @Size(max = 100, message = "付款条件长度不能超过100个字符")
    @TableField("payment_terms")
    private String paymentTerms;

    /**
     * 客户等级：normal-普通，silver-银牌，gold-金牌，platinum-白金
     */
    @TableField("customer_level")
    private String customerLevel;

    /**
     * 状态：active-活跃，inactive-非活跃，suspended-暂停
     */
    @TableField("status")
    private String status;

    /**
     * 客户来源
     */
    @Size(max = 50, message = "客户来源长度不能超过50个字符")
    @TableField("source")
    private String source;

    /**
     * 所属行业
     */
    @Size(max = 100, message = "所属行业长度不能超过100个字符")
    @TableField("industry")
    private String industry;

    /**
     * 年营业额
     */
    @TableField("annual_revenue")
    private BigDecimal annualRevenue;

    /**
     * 员工数量
     */
    @TableField("employee_count")
    private Integer employeeCount;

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
