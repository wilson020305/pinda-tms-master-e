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
 * 取派件任务实体类
 *
 * @author TMS开发团队
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_task_pickup_dispatch")
public class TaskPickupDispatch implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    @TableField("order_id")
    private String orderId;

    @TableField("task_type")
    private Integer taskType;

    @TableField("status")
    private Integer status;

    @TableField("sign_status")
    private Integer signStatus;

    @TableField("agency_id")
    private String agencyId;

    @TableField("courier_id")
    private String courierId;

    @TableField("estimated_start_time")
    private LocalDateTime estimatedStartTime;

    @TableField("actual_start_time")
    private LocalDateTime actualStartTime;

    @TableField("estimated_end_time")
    private LocalDateTime estimatedEndTime;

    @TableField("actual_end_time")
    private LocalDateTime actualEndTime;

    @TableField("confirm_time")
    private LocalDateTime confirmTime;

    @TableField("cancel_time")
    private LocalDateTime cancelTime;

    @TableField("assigned_status")
    private Integer assignedStatus;

    @TableField("mark")
    private String mark;

    @TableField("create_time")
    private LocalDateTime createTime;
    
    @TableField("update_time")
    private LocalDateTime updateTime;
    
    @TableField("is_deleted")
    private Integer isDeleted;
}
