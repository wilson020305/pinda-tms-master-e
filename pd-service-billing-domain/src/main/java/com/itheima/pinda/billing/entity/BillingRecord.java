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

/**
 * 计费记录实体类
 * 
 * @author itheima
 * @since 2024-01-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("billing_record")
public class BillingRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 客户ID
     */
    private String customerId;

    /**
     * 计费类型：1-运费，2-保险费，3-包装费，4-其他费用
     */
    private Integer billingType;

    /**
     * 计费名称
     */
    private String billingName;

    /**
     * 计费金额
     */
    private BigDecimal amount;

    /**
     * 计费单位
     */
    private String unit;

    /**
     * 数量
     */
    private BigDecimal quantity;

    /**
     * 单价
     */
    private BigDecimal unitPrice;

    /**
     * 计费状态：0-待计费，1-已计费，2-已结算
     */
    private Integer status;

    /**
     * 计费时间
     */
    private LocalDateTime billingTime;

    /**
     * 结算时间
     */
    private LocalDateTime settlementTime;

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


