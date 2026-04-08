package com.itheima.pinda.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 司机作业单实体类
 *
 * @author TMS开发团队
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_driver_job")
public class DriverJob implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    @TableField("start_agency_id")
    private String startAgencyId;

    @TableField("end_agency_id")
    private String endAgencyId;

    @TableField("status")
    private Integer status;

    @TableField("driver_id")
    private String driverId;

    @TableField("task_transport_id")
    private String taskTransportId;

    @TableField("start_handover")
    private String startHandover;

    @TableField("finish_handover")
    private String finishHandover;

    @TableField("plan_departure_time")
    private LocalDateTime planDepartureTime;

    @TableField("actual_departure_time")
    private LocalDateTime actualDepartureTime;

    @TableField("plan_arrival_time")
    private LocalDateTime planArrivalTime;

    @TableField("actual_arrival_time")
    private LocalDateTime actualArrivalTime;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("is_deleted")
    private Integer isDeleted;
}
