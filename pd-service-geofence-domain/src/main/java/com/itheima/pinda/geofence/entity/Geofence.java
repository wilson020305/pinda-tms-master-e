package com.itheima.pinda.geofence.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.base.entity.SuperEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * 地理围栏实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_geofence")
@ApiModel(value = "Geofence", description = "地理围栏")
public class Geofence extends SuperEntity<Long> {

    @ApiModelProperty(value = "围栏编码")
    @NotBlank(message = "围栏编码不能为空")
    @Size(max = 50, message = "围栏编码长度不能超过50个字符")
    private String geofenceCode;

    @ApiModelProperty(value = "围栏名称")
    @NotBlank(message = "围栏名称不能为空")
    @Size(max = 100, message = "围栏名称长度不能超过100个字符")
    private String geofenceName;

    @ApiModelProperty(value = "围栏类型：CIRCLE-圆形，POLYGON-多边形，ROUTE-路线围栏")
    @NotBlank(message = "围栏类型不能为空")
    private String geofenceType;

    @ApiModelProperty(value = "围栏描述")
    @Size(max = 500, message = "围栏描述长度不能超过500个字符")
    private String description;

    @ApiModelProperty(value = "中心点纬度")
    private Double centerLatitude;

    @ApiModelProperty(value = "中心点经度")
    private Double centerLongitude;

    @ApiModelProperty(value = "圆形围栏半径（米）")
    private Double radius;

    @ApiModelProperty(value = "多边形围栏坐标点（JSON格式）")
    private String polygonCoordinates;

    @ApiModelProperty(value = "路线围栏坐标点（JSON格式）")
    private String routeCoordinates;

    @ApiModelProperty(value = "路线围栏宽度（米）")
    private Double routeWidth;

    @ApiModelProperty(value = "监控状态：ENABLED-启用，DISABLED-禁用")
    @NotBlank(message = "监控状态不能为空")
    private String monitorStatus;

    @ApiModelProperty(value = "进入围栏通知：ENABLED-启用，DISABLED-禁用")
    private String enterNotification;

    @ApiModelProperty(value = "离开围栏通知：ENABLED-启用，DISABLED-禁用")
    private String exitNotification;

    @ApiModelProperty(value = "停留时间监控：ENABLED-启用，DISABLED-禁用")
    private String dwellNotification;

    @ApiModelProperty(value = "停留时间阈值（分钟）")
    private Integer dwellThreshold;

    @ApiModelProperty(value = "通知方式：SMS-短信，PUSH-推送，EMAIL-邮件，ALL-全部")
    private String notificationMethod;

    @ApiModelProperty(value = "通知接收人（JSON格式）")
    private String notificationReceivers;

    @ApiModelProperty(value = "关联车辆ID列表（JSON格式）")
    private String vehicleIds;

    @ApiModelProperty(value = "关联司机ID列表（JSON格式）")
    private String driverIds;

    @ApiModelProperty(value = "关联任务ID列表（JSON格式）")
    private String taskIds;

    @ApiModelProperty(value = "围栏颜色")
    private String color;

    @ApiModelProperty(value = "围栏透明度")
    private Double opacity;

    @ApiModelProperty(value = "创建人ID")
    private Long createUserId;

    @ApiModelProperty(value = "创建人姓名")
    private String createUserName;

    @ApiModelProperty(value = "更新人ID")
    private Long updateUserId;

    @ApiModelProperty(value = "更新人姓名")
    private String updateUserName;

    @ApiModelProperty(value = "创建时间")
    private LocalDateTime createTime;

    @ApiModelProperty(value = "更新时间")
    private LocalDateTime updateTime;

    @ApiModelProperty(value = "备注")
    @Size(max = 500, message = "备注长度不能超过500个字符")
    private String remark;
}
