package com.itheima.pinda.payable.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 应付记录实体类
 * 
 * @author TMS开发团队
 * @since 2025-08-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("pd_payable_record")
public class PayableRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private String id;

    /**
     * 应付编号
     */
    private String payableNo;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 订单号
     */
    private String orderNo;

    /**
     * 合作伙伴ID（承运商、供应商等）
     */
    private String partnerId;

    /**
     * 合作伙伴名称
     */
    private String partnerName;

    /**
     * 合作伙伴类型：CARRIER-承运商，SUPPLIER-供应商
     */
    private String partnerType;

    /**
     * 应付类型：FREIGHT-运费，SERVICE-服务费，FUEL-燃油费，OTHER-其他
     */
    private String payableType;

    /**
     * 应付金额
     */
    private BigDecimal payableAmount;

    /**
     * 已付金额
     */
    private BigDecimal paidAmount;

    /**
     * 未付金额
     */
    private BigDecimal unpaidAmount;

    /**
     * 付款状态：1-未付款，2-部分付款，3-已付清
     */
    private Integer paymentStatus;

    /**
     * 账期（天）
     */
    private Integer paymentTerms;

    /**
     * 应付日期
     */
    private LocalDateTime payableDate;

    /**
     * 到期日期
     */
    private LocalDateTime dueDate;

    /**
     * 最后付款日期
     */
    private LocalDateTime lastPaymentDate;

    /**
     * 发票号
     */
    private String invoiceNo;

    /**
     * 发票金额
     */
    private BigDecimal invoiceAmount;

    /**
     * 税额
     */
    private BigDecimal taxAmount;

    /**
     * 税率
     */
    private BigDecimal taxRate;

    /**
     * 币种：CNY-人民币，USD-美元，EUR-欧元
     */
    private String currency;

    /**
     * 汇率
     */
    private BigDecimal exchangeRate;

    /**
     * 结算方式：MONTHLY-月结，WEEKLY-周结，IMMEDIATE-即时结算
     */
    private String settlementMethod;

    /**
     * 审核状态：0-待审核，1-审核通过，2-审核驳回
     */
    private Integer auditStatus;

    /**
     * 审核人
     */
    private String auditUser;

    /**
     * 审核时间
     */
    private LocalDateTime auditTime;

    /**
     * 审核意见
     */
    private String auditComment;

    /**
     * 业务状态：1-草稿，2-待审核，3-已确认，4-已付款，5-已取消
     */
    private Integer businessStatus;

    /**
     * 会计科目代码
     */
    private String accountCode;

    /**
     * 成本中心
     */
    private String costCenter;

    /**
     * 预算科目
     */
    private String budgetSubject;

    /**
     * 付款方式：CASH-现金，BANK-银行转账，CHECK-支票，ONLINE-在线支付
     */
    private String paymentMethod;

    /**
     * 收款银行账户
     */
    private String bankAccount;

    /**
     * 收款银行名称
     */
    private String bankName;

    /**
     * 版本号（乐观锁）
     */
    private Integer version;

    /**
     * 数据来源：MANUAL-手工录入，SYSTEM-系统生成，IMPORT-导入
     */
    private String dataSource;

    /**
     * 外部系统单号
     */
    private String externalNo;

    /**
     * 优先级：1-低，2-中，3-高，4-紧急
     */
    private Integer priority;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 创建人
     */
    private String createUser;

    /**
     * 更新人
     */
    private String updateUser;

    /**
     * 是否删除：0-未删除，1-已删除
     */
    private Integer isDeleted;
}
