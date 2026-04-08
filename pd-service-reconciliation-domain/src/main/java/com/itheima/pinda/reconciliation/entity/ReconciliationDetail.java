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
import java.time.LocalDateTime;

/**
 * 对账明细实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_reconciliation_detail")
@ApiModel(value = "ReconciliationDetail", description = "对账明细")
public class ReconciliationDetail extends SuperEntity<Long> {

    @ApiModelProperty("对账明细编码")
    @NotBlank(message = "对账明细编码不能为空")
    private String reconciliationDetailCode;

    @ApiModelProperty("对账订单编码")
    @NotBlank(message = "对账订单编码不能为空")
    private String reconciliationOrderCode;

    @ApiModelProperty("订单编码")
    @NotBlank(message = "订单编码不能为空")
    private String orderCode;

    @ApiModelProperty("运单编码")
    private String transportOrderCode;

    @ApiModelProperty("客户编码")
    @NotBlank(message = "客户编码不能为空")
    private String customerCode;

    @ApiModelProperty("客户名称")
    private String customerName;

    @ApiModelProperty("系统订单金额")
    @NotNull(message = "系统订单金额不能为空")
    private BigDecimal systemOrderAmount;

    @ApiModelProperty("客户订单金额")
    private BigDecimal customerOrderAmount;

    @ApiModelProperty("差异金额")
    private BigDecimal differenceAmount;

    @ApiModelProperty("差异类型")
    private String differenceType; // NO_DIFFERENCE-无差异, AMOUNT_DIFFERENCE-金额差异, MISSING_ORDER-缺失订单, EXTRA_ORDER-多余订单

    @ApiModelProperty("差异原因")
    private String differenceReason;

    @ApiModelProperty("处理状态")
    @NotBlank(message = "处理状态不能为空")
    private String processStatus; // PENDING-待处理, PROCESSING-处理中, RESOLVED-已解决, IGNORED-已忽略

    @ApiModelProperty("处理人")
    private String processUser;

    @ApiModelProperty("处理时间")
    private LocalDateTime processTime;

    @ApiModelProperty("处理结果")
    private String processResult;

    @ApiModelProperty("备注")
    private String remark;
}
