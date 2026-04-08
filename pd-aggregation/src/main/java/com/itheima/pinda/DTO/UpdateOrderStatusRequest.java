package com.itheima.pinda.DTO;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 更新订单状态请求
 * 
 * @author TMS开发团队
 * @since 2025-08-18
 */
@Data
@ApiModel(value = "UpdateOrderStatusRequest", description = "更新订单状态请求")
public class UpdateOrderStatusRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("订单ID")
    @NotBlank(message = "订单ID不能为空")
    private String orderId;

    @ApiModelProperty("新状态：1-待发货，2-运输中，3-已到达，4-已签收，5-异常，6-已取消")
    @NotNull(message = "订单状态不能为空")
    private Integer status;

    @ApiModelProperty("状态更新原因")
    private String reason;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("操作人ID")
    private String operatorId;

    @ApiModelProperty("操作人姓名")
    private String operatorName;

    @ApiModelProperty("当前位置")
    private String currentLocation;

    @ApiModelProperty("下一站点")
    private String nextStation;

    @ApiModelProperty("预计到达时间")
    private String estimatedArrivalTime;

    @ApiModelProperty("实际发货时间")
    private String actualDepartureTime;

    @ApiModelProperty("实际到达时间")
    private String actualArrivalTime;

    @ApiModelProperty("签收人姓名")
    private String signedBy;

    @ApiModelProperty("签收时间")
    private String signedTime;

    @ApiModelProperty("异常类型：1-货物损坏，2-货物丢失，3-地址错误，4-收件人拒收，5-其他")
    private Integer exceptionType;

    @ApiModelProperty("异常描述")
    private String exceptionDescription;

    @ApiModelProperty("处理方案")
    private String solutionPlan;

    @ApiModelProperty("是否需要客户确认")
    private Boolean needCustomerConfirm;

    @ApiModelProperty("附件URL列表（多个用逗号分隔）")
    private String attachmentUrls;
}
