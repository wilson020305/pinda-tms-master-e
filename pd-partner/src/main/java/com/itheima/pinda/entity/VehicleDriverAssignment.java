package com.itheima.pinda.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 车辆-司机分配记录
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_vehicle_driver_assignment")
public class VehicleDriverAssignment implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("vehicle_id")
    private Long vehicleId;

    @TableField("driver_id")
    private Long driverId;

    @TableField("assignment_date")
    private LocalDateTime assignmentDate;

    @TableField("unassignment_date")
    private LocalDateTime unassignmentDate;

    @TableField("assignment_type")
    private String assignmentType;

    @TableField("status")
    private String status; // ACTIVE / INACTIVE

    @TableField("remark")
    private String remark;

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField("create_user")
    private Long createUser;

    @TableField("update_user")
    private Long updateUser;
}

