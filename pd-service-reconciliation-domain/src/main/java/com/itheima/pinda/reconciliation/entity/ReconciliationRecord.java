package com.itheima.pinda.reconciliation.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.base.entity.SuperEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import java.util.Date;

/**
 * 对账记录实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_reconciliation_record")
@ApiModel(value = "ReconciliationRecord", description = "对账记录")
public class ReconciliationRecord extends SuperEntity<Long> {

    @ApiModelProperty("对账记录编码")
    @NotBlank(message = "对账记录编码不能为空")
    private String recordCode;

    @ApiModelProperty("客户ID")
    @NotBlank(message = "客户ID不能为空")
    private String customerId;

    @ApiModelProperty("客户名称")
    private String customerName;

    @ApiModelProperty("对账状态：PENDING-待对账，EXECUTED-已执行，CONFIRMED-已确认")
    private String status;

    @ApiModelProperty("执行时间")
    private Date executeTime;

    @ApiModelProperty("确认时间")
    private Date confirmTime;

    @ApiModelProperty("备注")
    private String remark;
}

