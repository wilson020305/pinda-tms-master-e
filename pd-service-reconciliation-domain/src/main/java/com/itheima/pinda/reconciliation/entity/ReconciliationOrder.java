package com.itheima.pinda.reconciliation.entity;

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
 * 对账订单实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_reconciliation_order")
@ApiModel(value = "ReconciliationOrder", description = "对账订单")
public class ReconciliationOrder extends SuperEntity<Long> {

    @ApiModelProperty("对账订单编码")
    @NotBlank(message = "对账订单编码不能为空")
    private String reconciliationOrderCode;

    @ApiModelProperty("客户编码")
    @NotBlank(message = "客户编码不能为空")
    private String customerCode;

    @ApiModelProperty("客户名称")
    private String customerName;

    @ApiModelProperty("对账类型")
    @NotBlank(message = "对账类型不能为空")
    private String reconciliationType; // RECEIVABLE-应收对账, PAYABLE-应付对账

    @ApiModelProperty("对账状态")
    @NotBlank(message = "对账状态不能为空")
    private String reconciliationStatus; // PENDING-待对账, PROCESSING-对账中, COMPLETED-已完成, DISPUTED-有争议

    @ApiModelProperty("对账周期开始日期")
    @NotNull(message = "对账周期开始日期不能为空")
    private LocalDate periodStartDate;

    @ApiModelProperty("对账周期结束日期")
    @NotNull(message = "对账周期结束日期不能为空")
    private LocalDate periodEndDate;

    @ApiModelProperty("系统订单数量")
    @NotNull(message = "系统订单数量不能为空")
    private Integer systemOrderCount;

    @ApiModelProperty("系统订单金额")
    @NotNull(message = "系统订单金额不能为空")
    private BigDecimal systemOrderAmount;

    @ApiModelProperty("客户订单数量")
    private Integer customerOrderCount;

    @ApiModelProperty("客户订单金额")
    private BigDecimal customerOrderAmount;

    @ApiModelProperty("差异订单数量")
    private Integer differenceOrderCount;

    @ApiModelProperty("差异金额")
    private BigDecimal differenceAmount;

    @ApiModelProperty("对账时间")
    private LocalDateTime reconciliationTime;

    @ApiModelProperty("对账人")
    private String reconciliationUser;

    @ApiModelProperty("确认状态")
    private String confirmStatus; // PENDING-待确认, CONFIRMED-已确认, REJECTED-已拒绝

    @ApiModelProperty("确认人")
    private String confirmUser;

    @ApiModelProperty("确认时间")
    private LocalDateTime confirmTime;

    @ApiModelProperty("确认意见")
    private String confirmRemark;

    @ApiModelProperty("备注")
    private String remark;
}
