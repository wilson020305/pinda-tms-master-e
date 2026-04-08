package com.itheima.pinda.payable.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 应付账款记录实体
 * 
 * @author TMS开发团队
 * @since 2025-08-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("pd_payable_record")
@ApiModel(value = "PayableRecord", description = "应付账款记录")
public class PayableRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    @ApiModelProperty("主键ID")
    private String id;

    /**
     * 订单ID
     */
    @NotBlank(message = "订单ID不能为空")
    @ApiModelProperty("订单ID")
    private String orderId;

    /**
     * 运单ID
     */
    @ApiModelProperty("运单ID")
    private String transportOrderId;

    /**
     * 供应商ID
     */
    @NotBlank(message = "供应商ID不能为空")
    @ApiModelProperty("供应商ID")
    private String supplierId;

    /**
     * 供应商名称
     */
    @ApiModelProperty("供应商名称")
    private String supplierName;

    /**
     * 应付金额
     */
    @NotNull(message = "应付金额不能为空")
    @ApiModelProperty("应付金额")
    private BigDecimal payableAmount;

    /**
     * 已付金额
     */
    @ApiModelProperty("已付金额")
    private BigDecimal paidAmount;

    /**
     * 未付金额
     */
    @ApiModelProperty("未付金额")
    private BigDecimal unpaidAmount;

    /**
     * 账款类型：1-运费，2-服务费，3-其他
     */
    @NotNull(message = "账款类型不能为空")
    @ApiModelProperty("账款类型：1-运费，2-服务费，3-其他")
    private Integer payableType;

    /**
     * 状态：1-待付款，2-部分付款，3-已付款，4-已取消
     */
    @ApiModelProperty("状态：1-待付款，2-部分付款，3-已付款，4-已取消")
    private Integer status;

    /**
     * 账期（天）
     */
    @ApiModelProperty("账期（天）")
    private Integer paymentTerm;

    /**
     * 到期日期
     */
    @ApiModelProperty("到期日期")
    private LocalDateTime dueDate;

    /**
     * 备注
     */
    @ApiModelProperty("备注")
    private String remark;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @ApiModelProperty("更新时间")
    private LocalDateTime updateTime;

    /**
     * 创建人
     */
    @ApiModelProperty("创建人")
    private String createUser;

    /**
     * 更新人
     */
    @ApiModelProperty("更新人")
    private String updateUser;
}
