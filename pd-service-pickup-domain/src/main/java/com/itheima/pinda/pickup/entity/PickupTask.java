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
 * 提货任务实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_pickup_task")
@ApiModel(value = "PickupTask", description = "提货任务")
public class PickupTask extends SuperEntity<Long> {

    @ApiModelProperty("任务编号")
    private String taskCode;

    @ApiModelProperty("预约ID")
    @NotNull(message = "预约ID不能为空")
    private Long appointmentId;

    @ApiModelProperty("预约编号")
    private String appointmentCode;

    @ApiModelProperty("司机ID")
    @NotNull(message = "司机ID不能为空")
    private Long driverId;

    @ApiModelProperty("司机姓名")
    private String driverName;

    @ApiModelProperty("司机电话")
    private String driverPhone;

    @ApiModelProperty("车辆ID")
    @NotNull(message = "车辆ID不能为空")
    private Long vehicleId;

    @ApiModelProperty("车牌号")
    private String plateNumber;

    @ApiModelProperty("任务状态")
    @NotNull(message = "任务状态不能为空")
    private String status; // ASSIGNED-已分配, ACCEPTED-已接受, STARTED-已开始, COMPLETED-已完成, CANCELLED-已取消

    @ApiModelProperty("任务优先级")
    private String priority; // HIGH-高, MEDIUM-中, LOW-低

    @ApiModelProperty("分配时间")
    private LocalDateTime assignTime;

    @ApiModelProperty("接受时间")
    private LocalDateTime acceptTime;

    @ApiModelProperty("开始时间")
    private LocalDateTime startTime;

    @ApiModelProperty("完成时间")
    private LocalDateTime completeTime;

    @ApiModelProperty("预计到达时间")
    private LocalDateTime estimatedArrivalTime;

    @ApiModelProperty("实际到达时间")
    private LocalDateTime actualArrivalTime;

    @ApiModelProperty("任务描述")
    private String taskDescription;

    @ApiModelProperty("提货地点")
    private String pickupLocation;

    @ApiModelProperty("提货地址")
    private String pickupAddress;

    @ApiModelProperty("联系人")
    private String contactPerson;

    @ApiModelProperty("联系电话")
    private String contactPhone;

    @ApiModelProperty("货物信息")
    private String cargoInfo;

    @ApiModelProperty("特殊要求")
    private String specialRequirements;

    @ApiModelProperty("推送状态")
    private String pushStatus; // PENDING-待推送, SENT-已发送, READ-已读, FAILED-发送失败

    @ApiModelProperty("推送时间")
    private LocalDateTime pushTime;

    @ApiModelProperty("推送次数")
    private Integer pushCount;

    @ApiModelProperty("最后推送时间")
    private LocalDateTime lastPushTime;

    @ApiModelProperty("推送失败原因")
    private String pushFailReason;

    @ApiModelProperty("备注")
    private String remark;
}
