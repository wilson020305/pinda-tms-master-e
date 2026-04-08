package com.itheima.pinda.pickup.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.common.entity.SuperEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 货物拍照实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_cargo_photo")
@ApiModel(value = "CargoPhoto", description = "货物拍照")
public class CargoPhoto extends SuperEntity<Long> {

    @ApiModelProperty("预约ID")
    @NotNull(message = "预约ID不能为空")
    private Long appointmentId;

    @ApiModelProperty("预约编号")
    private String appointmentCode;

    @ApiModelProperty("照片类型")
    @NotBlank(message = "照片类型不能为空")
    private String photoType; // PICKUP-提货照片, DAMAGE-损坏照片, DELIVERY-交货照片

    @ApiModelProperty("照片URL")
    @NotBlank(message = "照片URL不能为空")
    private String photoUrl;

    @ApiModelProperty("照片名称")
    private String photoName;

    @ApiModelProperty("照片大小(字节)")
    private Long photoSize;

    @ApiModelProperty("照片格式")
    private String photoFormat; // JPG, PNG, JPEG

    @ApiModelProperty("拍摄人ID")
    @NotNull(message = "拍摄人ID不能为空")
    private Long photographerId;

    @ApiModelProperty("拍摄人姓名")
    private String photographerName;

    @ApiModelProperty("拍摄时间")
    @NotNull(message = "拍摄时间不能为空")
    private java.time.LocalDateTime shootTime;

    @ApiModelProperty("拍摄地点")
    private String shootLocation;

    @ApiModelProperty("GPS坐标")
    private String gpsCoordinates;

    @ApiModelProperty("照片描述")
    private String description;

    @ApiModelProperty("损坏程度")
    private String damageLevel; // NONE-无损坏, MINOR-轻微, MODERATE-中等, SEVERE-严重

    @ApiModelProperty("损坏部位")
    private String damageLocation;

    @ApiModelProperty("是否已处理")
    private Boolean isProcessed;

    @ApiModelProperty("处理状态")
    private String processStatus; // PENDING-待处理, PROCESSING-处理中, COMPLETED-已完成
}
