package com.itheima.pinda.geofence.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.base.entity.SuperEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 地理围栏监控事件实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_geofence_event")
@ApiModel(value = "GeofenceEvent", description = "地理围栏监控事件")
public class GeofenceEvent extends SuperEntity<Long> {

    @ApiModelProperty(value = "事件编码")
    @NotBlank(message = "事件编码不能为空")
    private String eventCode;

    @ApiModelProperty(value = "围栏ID")
    @NotNull(message = "围栏ID不能为空")
    private Long geofenceId;

    @ApiModelProperty(value = "围栏编码")
    private String geofenceCode;

    @ApiModelProperty(value = "围栏名称")
    private String geofenceName;

    @ApiModelProperty(value = "事件类型：ENTER-进入，EXIT-离开，DWELL-停留")
    @NotBlank(message = "事件类型不能为空")
    private String eventType;

    @ApiModelProperty(value = "车辆ID")
    private Long vehicleId;

    @ApiModelProperty(value = "车牌号")
    private String plateNumber;

    @ApiModelProperty(value = "司机ID")
    private Long driverId;

    @ApiModelProperty(value = "司机姓名")
    private String driverName;

    @ApiModelProperty(value = "司机手机号")
    private String driverPhone;

    @ApiModelProperty(value = "任务ID")
    private Long taskId;

    @ApiModelProperty(value = "任务编码")
    private String taskCode;

    @ApiModelProperty(value = "触发位置纬度")
    @NotNull(message = "触发位置纬度不能为空")
    private Double latitude;

    @ApiModelProperty(value = "触发位置经度")
    @NotNull(message = "触发位置经度不能为空")
    private Double longitude;

    @ApiModelProperty(value = "触发位置地址")
    private String address;

    @ApiModelProperty(value = "触发时间")
    @NotNull(message = "触发时间不能为空")
    private LocalDateTime triggerTime;

    @ApiModelProperty(value = "停留时长（分钟）")
    private Integer dwellDuration;

    @ApiModelProperty(value = "事件状态：PENDING-待处理，PROCESSED-已处理，IGNORED-已忽略")
    private String status;

    @ApiModelProperty(value = "通知状态：PENDING-待发送，SENT-已发送，FAILED-发送失败")
    private String notificationStatus;

    @ApiModelProperty(value = "通知发送时间")
    private LocalDateTime notificationTime;

    @ApiModelProperty(value = "通知失败原因")
    private String notificationFailReason;

    @ApiModelProperty(value = "处理人ID")
    private Long processUserId;

    @ApiModelProperty(value = "处理人姓名")
    private String processUserName;

    @ApiModelProperty(value = "处理时间")
    private LocalDateTime processTime;

    @ApiModelProperty(value = "处理备注")
    private String processRemark;

    @ApiModelProperty(value = "创建时间")
    private LocalDateTime createTime;

    @ApiModelProperty(value = "更新时间")
    private LocalDateTime updateTime;

    @ApiModelProperty(value = "备注")
    private String remark;
}
