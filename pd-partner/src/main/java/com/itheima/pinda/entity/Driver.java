package com.itheima.pinda.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.itheima.pinda.enums.DriverStatus;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 司机实体
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_driver")
public class Driver implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("name")
    private String name;

    @TableField("id_number")
    private String idNumber;

    @TableField("driver_license_number")
    private String driverLicenseNumber;

    @TableField("driver_license_type")
    private String driverLicenseType;

    @TableField("driver_license_expiry_date")
    private LocalDate driverLicenseExpiryDate;

    @TableField("qualification_number")
    private String qualificationNumber;

    @TableField("qualification_expiry_date")
    private LocalDate qualificationExpiryDate;

    @TableField("phone")
    private String phone;

    @TableField("status")
    private DriverStatus status;

    @TableField("fleet_id")
    private Long fleetId;

    @TableField("current_vehicle_id")
    private Long currentVehicleId;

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

