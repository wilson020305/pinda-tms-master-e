package com.itheima.pinda.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.itheima.pinda.enums.TaskType;
import com.itheima.pinda.enums.PriorityLevel;
import com.itheima.pinda.enums.TaskStatus;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 调度任务实体类
 *
 * @author itheima
 * @since 2025-01-14
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_dispatch_task")
public class DispatchTask implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 调度任务ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 任务编码
     */
    @TableField("task_code")
    private String taskCode;

    /**
     * 任务名称
     */
    @TableField("task_name")
    private String taskName;

    /**
     * 任务类型
     */
    @TableField("task_type")
    private TaskType taskType;

    /**
     * 优先级
     */
    @TableField("priority_level")
    private PriorityLevel priorityLevel;

    /**
     * 订单数量
     */
    @TableField("order_count")
    private Integer orderCount;

    /**
     * 车辆数量
     */
    @TableField("vehicle_count")
    private Integer vehicleCount;

    /**
     * 司机数量
     */
    @TableField("driver_count")
    private Integer driverCount;

    /**
     * 任务状态
     */
    @TableField("status")
    private TaskStatus status;

    /**
     * 算法类型
     */
    @TableField("algorithm_type")
    private String algorithmType;

    /**
     * 优化目标（JSON格式）
     */
    @TableField("optimization_objectives")
    private String optimizationObjectives;

    /**
     * 约束条件配置（JSON格式）
     */
    @TableField("constraints_config")
    private String constraintsConfig;

    /**
     * 开始时间
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

    /**
     * 执行时长（秒）
     */
    @TableField("execution_duration")
    private Integer executionDuration;

    /**
     * 总距离（公里）
     */
    @TableField("total_distance")
    private BigDecimal totalDistance;

    /**
     * 总成本（元）
     */
    @TableField("total_cost")
    private BigDecimal totalCost;

    /**
     * 优化评分
     */
    @TableField("optimization_score")
    private BigDecimal optimizationScore;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 创建人ID
     */
    @TableField(value = "create_user_id", fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 获取执行时长（分钟）
     */
    public Integer getExecutionDurationMinutes() {
        return executionDuration != null ? executionDuration / 60 : null;
    }

    /**
     * 设置执行时长（分钟）
     */
    public void setExecutionDurationMinutes(Integer minutes) {
        this.executionDuration = minutes != null ? minutes * 60 : null;
    }

    /**
     * 获取任务类型文本
     */
    public String getTaskTypeText() {
        return taskType != null ? taskType.getName() : null;
    }

    /**
     * 获取优先级文本
     */
    public String getPriorityLevelText() {
        return priorityLevel != null ? priorityLevel.getName() : null;
    }

    /**
     * 获取状态文本
     */
    public String getStatusText() {
        return status != null ? status.getName() : null;
    }

    /**
     * 检查任务是否已完成
     */
    public boolean isCompleted() {
        return TaskStatus.COMPLETED.equals(status);
    }

    /**
     * 检查任务是否正在执行
     */
    public boolean isProcessing() {
        return TaskStatus.PROCESSING.equals(status);
    }

    /**
     * 检查任务是否失败
     */
    public boolean isFailed() {
        return TaskStatus.FAILED.equals(status);
    }
}
