package com.itheima.pinda.billing.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * 结算记录实体类
 * 
 * @author itheima
 * @since 2024-01-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("settlement_record")
public class SettlementRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 结算单号
     */
    private String settlementNo;

    /**
     * 客户ID
     */
    private String customerId;

    /**
     * 客户名称
     */
    private String customerName;

    /**
     * 结算金额
     */
    private BigDecimal amount;

    /**
     * 已支付金额
     */
    private BigDecimal paidAmount;

    /**
     * 待支付金额
     */
    private BigDecimal unpaidAmount;

    /**
     * 结算状态：PENDING-待结算，EXECUTED-已结算，CANCELLED-已取消
     */
    private String status;

    /**
     * 结算时间
     */
    private LocalDateTime settlementTime;

    /**
     * 执行时间
     */
    private Date executeTime;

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
    private String createBy;

    /**
     * 更新人
     */
    private String updateBy;

    /**
     * 是否删除：0-未删除，1-已删除
     */
    private Integer deleted;
}


