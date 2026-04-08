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
 * 通知记录实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_notification_record")
@ApiModel(value = "NotificationRecord", description = "通知记录")
public class NotificationRecord extends SuperEntity<Long> {

    @ApiModelProperty(value = "通知编码")
    @NotBlank(message = "通知编码不能为空")
    private String notificationCode;

    @ApiModelProperty(value = "通知类型：GEOFENCE_ENTER-围栏进入，GEOFENCE_EXIT-围栏离开，GEOFENCE_DWELL-围栏停留，ROUTE_DEVIATION-路线偏离")
    @NotBlank(message = "通知类型不能为空")
    private String notificationType;

    @ApiModelProperty(value = "关联事件ID")
    private Long eventId;

    @ApiModelProperty(value = "关联事件编码")
    private String eventCode;

    @ApiModelProperty(value = "围栏ID")
    private Long geofenceId;

    @ApiModelProperty(value = "围栏名称")
    private String geofenceName;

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

    @ApiModelProperty(value = "通知方式：SMS-短信，PUSH-推送，EMAIL-邮件")
    @NotBlank(message = "通知方式不能为空")
    private String notificationMethod;

    @ApiModelProperty(value = "接收人类型：DRIVER-司机，MANAGER-管理员，CUSTOMER-客户，ALL-全部")
    private String receiverType;

    @ApiModelProperty(value = "接收人ID")
    private Long receiverId;

    @ApiModelProperty(value = "接收人姓名")
    private String receiverName;

    @ApiModelProperty(value = "接收人手机号")
    private String receiverPhone;

    @ApiModelProperty(value = "接收人邮箱")
    private String receiverEmail;

    @ApiModelProperty(value = "通知标题")
    private String title;

    @ApiModelProperty(value = "通知内容")
    @NotBlank(message = "通知内容不能为空")
    private String content;

    @ApiModelProperty(value = "通知模板ID")
    private String templateId;

    @ApiModelProperty(value = "通知参数（JSON格式）")
    private String parameters;

    @ApiModelProperty(value = "发送状态：PENDING-待发送，SENDING-发送中，SENT-已发送，FAILED-发送失败")
    private String status;

    @ApiModelProperty(value = "发送时间")
    private LocalDateTime sendTime;

    @ApiModelProperty(value = "送达时间")
    private LocalDateTime deliveryTime;

    @ApiModelProperty(value = "读取时间")
    private LocalDateTime readTime;

    @ApiModelProperty(value = "失败原因")
    private String failReason;

    @ApiModelProperty(value = "重试次数")
    private Integer retryCount;

    @ApiModelProperty(value = "最大重试次数")
    private Integer maxRetryCount;

    @ApiModelProperty(value = "下次重试时间")
    private LocalDateTime nextRetryTime;

    @ApiModelProperty(value = "外部通知ID")
    private String externalNotificationId;

    @ApiModelProperty(value = "外部通知状态")
    private String externalStatus;

    @ApiModelProperty(value = "优先级：LOW-低，NORMAL-普通，HIGH-高，URGENT-紧急")
    private String priority;

    @ApiModelProperty(value = "过期时间")
    private LocalDateTime expireTime;

    @ApiModelProperty(value = "创建时间")
    private LocalDateTime createTime;

    @ApiModelProperty(value = "更新时间")
    private LocalDateTime updateTime;

    @ApiModelProperty(value = "备注")
    private String remark;
}
