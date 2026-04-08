package com.itheima.pinda.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.itheima.pinda.enums.VehicleStatus;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 车辆实体
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_vehicle")
public class Vehicle implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("plate_number")
    private String plateNumber;

    @TableField("vehicle_type")
    private String vehicleType;

    @TableField("brand_model")
    private String brandModel;

    @TableField("load_capacity")
    private java.math.BigDecimal loadCapacity;

    @TableField("volume")
    private java.math.BigDecimal volume;

    @TableField("length")
    private java.math.BigDecimal length;

    @TableField("width")
    private java.math.BigDecimal width;

    @TableField("height")
    private java.math.BigDecimal height;

    @TableField("status")
    private VehicleStatus status;

    @TableField("fleet_id")
    private Long fleetId;

    @TableField("current_driver_id")
    private Long currentDriverId;

    @TableField("insurance_expiry_date")
    private LocalDate insuranceExpiryDate;

    @TableField("inspection_expiry_date")
    private LocalDate inspectionExpiryDate;

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField("create_user")
    private Long createUser;

    @TableField("update_user")
    private Long updateUser;

    @TableField("is_deleted")
    @TableLogic
    private Integer isDeleted;
}

