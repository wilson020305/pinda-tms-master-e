package com.itheima.pinda.pickup.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.common.entity.SuperEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 提货确认实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_pickup_confirmation")
@ApiModel(value = "PickupConfirmation", description = "提货确认")
public class PickupConfirmation extends SuperEntity<Long> {

    @ApiModelProperty("预约ID")
    @NotNull(message = "预约ID不能为空")
    private Long appointmentId;

    @ApiModelProperty("预约编号")
    private String appointmentCode;

    @ApiModelProperty("确认类型")
    @NotNull(message = "确认类型不能为空")
    private String confirmType; // DRIVER-司机确认, CUSTOMER-客户确认

    @ApiModelProperty("确认人ID")
    @NotNull(message = "确认人ID不能为空")
    private Long confirmUserId;

    @ApiModelProperty("确认人姓名")
    private String confirmUserName;

    @ApiModelProperty("确认时间")
    @NotNull(message = "确认时间不能为空")
    private LocalDateTime confirmTime;

    @ApiModelProperty("确认状态")
    @NotNull(message = "确认状态不能为空")
    private String status; // CONFIRMED-已确认, REJECTED-已拒绝

    @ApiModelProperty("确认备注")
    private String confirmRemark;

    @ApiModelProperty("实际提货时间")
    private LocalDateTime actualPickupTime;

    @ApiModelProperty("实际货物数量")
    private Integer actualCargoQuantity;

    @ApiModelProperty("实际货物重量(kg)")
    private Double actualCargoWeight;

    @ApiModelProperty("实际货物体积(m³)")
    private Double actualCargoVolume;

    @ApiModelProperty("货物状态")
    private String cargoStatus; // GOOD-完好, DAMAGED-损坏, LOST-丢失

    @ApiModelProperty("损坏描述")
    private String damageDescription;

    @ApiModelProperty("拒绝原因")
    private String rejectReason;
}
