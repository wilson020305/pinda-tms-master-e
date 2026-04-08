package com.itheima.pinda.billing.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.base.entity.SuperEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 结算订单实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_settlement_order")
@ApiModel(value = "SettlementOrder", description = "结算订单")
public class SettlementOrder extends SuperEntity<Long> {

    @ApiModelProperty("结算订单编码")
    @NotBlank(message = "结算订单编码不能为空")
    private String settlementOrderCode;

    @ApiModelProperty("客户编码")
    @NotBlank(message = "客户编码不能为空")
    private String customerCode;

    @ApiModelProperty("客户名称")
    private String customerName;

    @ApiModelProperty("结算类型")
    @NotBlank(message = "结算类型不能为空")
    private String settlementType; // RECEIVABLE-应收结算, PAYABLE-应付结算

    @ApiModelProperty("结算状态")
    @NotBlank(message = "结算状态不能为空")
    private String settlementStatus; // PENDING-待结算, PROCESSING-结算中, COMPLETED-已完成, CANCELLED-已取消

    @ApiModelProperty("结算周期开始日期")
    @NotNull(message = "结算周期开始日期不能为空")
    private LocalDate periodStartDate;

    @ApiModelProperty("结算周期结束日期")
    @NotNull(message = "结算周期结束日期不能为空")
    private LocalDate periodEndDate;

    @ApiModelProperty("订单数量")
    @NotNull(message = "订单数量不能为空")
    private Integer orderCount;

    @ApiModelProperty("总金额")
    @NotNull(message = "总金额不能为空")
    private BigDecimal totalAmount;

    @ApiModelProperty("已结算金额")
    private BigDecimal settledAmount;

    @ApiModelProperty("未结算金额")
    private BigDecimal unsettledAmount;

    @ApiModelProperty("结算方式")
    private String settlementMethod; // MONTHLY-月结, WEEKLY-周结, DAILY-日结

    @ApiModelProperty("结算时间")
    private LocalDateTime settlementTime;

    @ApiModelProperty("结算人")
    private String settlementUser;

    @ApiModelProperty("审核状态")
    private String auditStatus; // PENDING-待审核, APPROVED-已审核, REJECTED-已拒绝

    @ApiModelProperty("审核人")
    private String auditUser;

    @ApiModelProperty("审核时间")
    private LocalDateTime auditTime;

    @ApiModelProperty("审核意见")
    private String auditRemark;

    @ApiModelProperty("备注")
    private String remark;
}
