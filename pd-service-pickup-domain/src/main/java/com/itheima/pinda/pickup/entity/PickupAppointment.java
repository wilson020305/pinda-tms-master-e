package com.itheima.pinda.pickup.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.common.entity.SuperEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 提货预约实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_pickup_appointment")
@ApiModel(value = "PickupAppointment", description = "提货预约")
public class PickupAppointment extends SuperEntity<Long> {

    @ApiModelProperty("预约编号")
    @NotBlank(message = "预约编号不能为空")
    private String appointmentCode;

    @ApiModelProperty("客户ID")
    @NotNull(message = "客户ID不能为空")
    private Long customerId;

    @ApiModelProperty("客户名称")
    @NotBlank(message = "客户名称不能为空")
    private String customerName;

    @ApiModelProperty("联系人姓名")
    @NotBlank(message = "联系人姓名不能为空")
    private String contactName;

    @ApiModelProperty("联系人电话")
    @NotBlank(message = "联系人电话不能为空")
    private String contactPhone;

    @ApiModelProperty("提货地点ID")
    @NotNull(message = "提货地点ID不能为空")
    private Long pickupLocationId;

    @ApiModelProperty("提货地点名称")
    @NotBlank(message = "提货地点名称不能为空")
    private String pickupLocationName;

    @ApiModelProperty("提货地址")
    @NotBlank(message = "提货地址不能为空")
    private String pickupAddress;

    @ApiModelProperty("预约时间")
    @NotNull(message = "预约时间不能为空")
    private LocalDateTime appointmentTime;

    @ApiModelProperty("预计提货时间")
    @NotNull(message = "预计提货时间不能为空")
    private LocalDateTime expectedPickupTime;

    @ApiModelProperty("货物信息")
    private String cargoInfo;

    @ApiModelProperty("货物数量")
    private Integer cargoQuantity;

    @ApiModelProperty("货物重量(kg)")
    private Double cargoWeight;

    @ApiModelProperty("货物体积(m³)")
    private Double cargoVolume;

    @ApiModelProperty("特殊要求")
    private String specialRequirements;

    @ApiModelProperty("预约状态")
    private String status; // PENDING-待确认, CONFIRMED-已确认, CANCELLED-已取消, COMPLETED-已完成

    @ApiModelProperty("司机ID")
    private Long driverId;

    @ApiModelProperty("司机姓名")
    private String driverName;

    @ApiModelProperty("车辆ID")
    private Long vehicleId;

    @ApiModelProperty("车牌号")
    private String plateNumber;

    @ApiModelProperty("实际提货时间")
    private LocalDateTime actualPickupTime;

    @ApiModelProperty("备注")
    private String remark;
}
