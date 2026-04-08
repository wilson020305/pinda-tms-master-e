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
 * 路线偏离预警实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_route_deviation")
@ApiModel(value = "RouteDeviation", description = "路线偏离预警")
public class RouteDeviation extends SuperEntity<Long> {

    @ApiModelProperty(value = "偏离事件编码")
    @NotBlank(message = "偏离事件编码不能为空")
    private String deviationCode;

    @ApiModelProperty(value = "任务ID")
    @NotNull(message = "任务ID不能为空")
    private Long taskId;

    @ApiModelProperty(value = "任务编码")
    private String taskCode;

    @ApiModelProperty(value = "车辆ID")
    @NotNull(message = "车辆ID不能为空")
    private Long vehicleId;

    @ApiModelProperty(value = "车牌号")
    private String plateNumber;

    @ApiModelProperty(value = "司机ID")
    private Long driverId;

    @ApiModelProperty(value = "司机姓名")
    private String driverName;

    @ApiModelProperty(value = "司机手机号")
    private String driverPhone;

    @ApiModelProperty(value = "预定路线ID")
    private Long plannedRouteId;

    @ApiModelProperty(value = "预定路线名称")
    private String plannedRouteName;

    @ApiModelProperty(value = "偏离位置纬度")
    @NotNull(message = "偏离位置纬度不能为空")
    private Double latitude;

    @ApiModelProperty(value = "偏离位置经度")
    @NotNull(message = "偏离位置经度不能为空")
    private Double longitude;

    @ApiModelProperty(value = "偏离位置地址")
    private String address;

    @ApiModelProperty(value = "偏离距离（米）")
    @NotNull(message = "偏离距离不能为空")
    private Double deviationDistance;

    @ApiModelProperty(value = "偏离角度（度）")
    private Double deviationAngle;

    @ApiModelProperty(value = "偏离类型：DISTANCE-距离偏离，ANGLE-角度偏离，BOTH-双重偏离")
    @NotBlank(message = "偏离类型不能为空")
    private String deviationType;

    @ApiModelProperty(value = "偏离严重程度：LOW-轻微，MEDIUM-中等，HIGH-严重")
    private String severity;

    @ApiModelProperty(value = "偏离时间")
    @NotNull(message = "偏离时间不能为空")
    private LocalDateTime deviationTime;

    @ApiModelProperty(value = "恢复时间")
    private LocalDateTime recoveryTime;

    @ApiModelProperty(value = "偏离持续时间（分钟）")
    private Integer duration;

    @ApiModelProperty(value = "偏离原因")
    private String deviationReason;

    @ApiModelProperty(value = "司机说明")
    private String driverExplanation;

    @ApiModelProperty(value = "事件状态：ACTIVE-活跃，RESOLVED-已解决，IGNORED-已忽略")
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
