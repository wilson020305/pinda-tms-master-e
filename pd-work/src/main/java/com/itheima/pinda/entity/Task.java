package com.itheima.pinda.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 任务实体类
 * 
 * @author TMS开发团队
 * @since 2025-08-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_task")
@ApiModel(value = "Task对象", description = "任务")
public class Task implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "任务ID")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    @ApiModelProperty(value = "任务名称")
    @TableField("name")
    @NotBlank(message = "任务名称不能为空")
    private String name;

    @ApiModelProperty(value = "任务描述")
    @TableField("description")
    private String description;

    @ApiModelProperty(value = "任务类型")
    @TableField("type")
    @NotBlank(message = "任务类型不能为空")
    private String type;

    @ApiModelProperty(value = "任务状态")
    @TableField("status")
    @NotBlank(message = "任务状态不能为空")
    private String status;

    @ApiModelProperty(value = "优先级")
    @TableField("priority")
    private Integer priority;

    @ApiModelProperty(value = "工作流ID")
    @TableField("workflow_id")
    private String workflowId;

    @ApiModelProperty(value = "工作流实例ID")
    @TableField("workflow_instance_id")
    private String workflowInstanceId;

    @ApiModelProperty(value = "父任务ID")
    @TableField("parent_task_id")
    private String parentTaskId;

    @ApiModelProperty(value = "任务配置JSON")
    @TableField("configuration")
    private String configuration;

    @ApiModelProperty(value = "输入参数JSON")
    @TableField("input_parameters")
    private String inputParameters;

    @ApiModelProperty(value = "输出结果JSON")
    @TableField("output_result")
    private String outputResult;

    @ApiModelProperty(value = "错误信息")
    @TableField("error_message")
    private String errorMessage;

    @ApiModelProperty(value = "执行人ID")
    @TableField("executor_id")
    private String executorId;

    @ApiModelProperty(value = "执行人姓名")
    @TableField("executor_name")
    private String executorName;

    @ApiModelProperty(value = "分配人ID")
    @TableField("assignee_id")
    private String assigneeId;

    @ApiModelProperty(value = "分配人姓名")
    @TableField("assignee_name")
    private String assigneeName;

    @ApiModelProperty(value = "计划开始时间")
    @TableField("planned_start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime plannedStartTime;

    @ApiModelProperty(value = "计划结束时间")
    @TableField("planned_end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime plannedEndTime;

    @ApiModelProperty(value = "实际开始时间")
    @TableField("actual_start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime actualStartTime;

    @ApiModelProperty(value = "实际结束时间")
    @TableField("actual_end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime actualEndTime;

    @ApiModelProperty(value = "超时时间（分钟）")
    @TableField("timeout_minutes")
    private Integer timeoutMinutes;

    @ApiModelProperty(value = "重试次数")
    @TableField("retry_count")
    private Integer retryCount;

    @ApiModelProperty(value = "最大重试次数")
    @TableField("max_retry_count")
    private Integer maxRetryCount;

    @ApiModelProperty(value = "创建人ID")
    @TableField("creator_id")
    private String creatorId;

    @ApiModelProperty(value = "创建人姓名")
    @TableField("creator_name")
    private String creatorName;

    @ApiModelProperty(value = "更新人ID")
    @TableField("updater_id")
    private String updaterId;

    @ApiModelProperty(value = "更新人姓名")
    @TableField("updater_name")
    private String updaterName;

    @ApiModelProperty(value = "创建时间")
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @ApiModelProperty(value = "更新时间")
    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @ApiModelProperty(value = "删除标记：0-未删除，1-已删除")
    @TableField("deleted")
    private Integer deleted;

    @ApiModelProperty(value = "租户ID")
    @TableField("tenant_id")
    private String tenantId;

    @ApiModelProperty(value = "备注")
    @TableField("remark")
    private String remark;

    @ApiModelProperty(value = "标签")
    @TableField("tags")
    private String tags;

    @ApiModelProperty(value = "执行进度（0-100）")
    @TableField("progress")
    private Integer progress;

    @ApiModelProperty(value = "执行日志")
    @TableField("execution_log")
    private String executionLog;

    // 任务状态常量
    public static final String STATUS_PENDING = "PENDING";
    public static final String STATUS_RUNNING = "RUNNING";
    public static final String STATUS_COMPLETED = "COMPLETED";
    public static final String STATUS_FAILED = "FAILED";
    public static final String STATUS_CANCELLED = "CANCELLED";
    public static final String STATUS_PAUSED = "PAUSED";
    public static final String STATUS_TIMEOUT = "TIMEOUT";

    // 任务类型常量
    public static final String TYPE_ORDER_PROCESS = "ORDER_PROCESS";
    public static final String TYPE_TRANSPORT = "TRANSPORT";
    public static final String TYPE_PICKUP = "PICKUP";
    public static final String TYPE_DELIVERY = "DELIVERY";
    public static final String TYPE_BILLING = "BILLING";
    public static final String TYPE_NOTIFICATION = "NOTIFICATION";
    public static final String TYPE_APPROVAL = "APPROVAL";
    public static final String TYPE_AUDIT = "AUDIT";

    // 优先级常量
    public static final int PRIORITY_LOW = 1;
    public static final int PRIORITY_NORMAL = 2;
    public static final int PRIORITY_HIGH = 3;
    public static final int PRIORITY_URGENT = 4;
    public static final int PRIORITY_CRITICAL = 5;

    /**
     * 判断任务是否正在运行
     */
    public boolean isRunning() {
        return STATUS_RUNNING.equals(this.status);
    }

    /**
     * 判断任务是否已完成
     */
    public boolean isCompleted() {
        return STATUS_COMPLETED.equals(this.status);
    }

    /**
     * 判断任务是否失败
     */
    public boolean isFailed() {
        return STATUS_FAILED.equals(this.status);
    }

    /**
     * 判断任务是否可以重试
     */
    public boolean canRetry() {
        return isFailed() && 
               this.retryCount != null && 
               this.maxRetryCount != null && 
               this.retryCount < this.maxRetryCount;
    }

    /**
     * 判断任务是否超时
     */
    public boolean isTimeout() {
        if (this.actualStartTime == null || this.timeoutMinutes == null) {
            return false;
        }
        LocalDateTime timeoutTime = this.actualStartTime.plusMinutes(this.timeoutMinutes);
        return LocalDateTime.now().isAfter(timeoutTime) && !isCompleted();
    }

    /**
     * 获取执行时长（分钟）
     */
    public Long getExecutionDuration() {
        if (this.actualStartTime == null) {
            return null;
        }
        LocalDateTime endTime = this.actualEndTime != null ? this.actualEndTime : LocalDateTime.now();
        return java.time.Duration.between(this.actualStartTime, endTime).toMinutes();
    }

    /**
     * 开始执行任务
     */
    public void startExecution() {
        this.status = STATUS_RUNNING;
        this.actualStartTime = LocalDateTime.now();
        this.progress = 0;
    }

    /**
     * 完成任务
     */
    public void completeTask() {
        this.status = STATUS_COMPLETED;
        this.actualEndTime = LocalDateTime.now();
        this.progress = 100;
    }

    /**
     * 任务失败
     */
    public void failTask(String errorMessage) {
        this.status = STATUS_FAILED;
        this.actualEndTime = LocalDateTime.now();
        this.errorMessage = errorMessage;
    }

    /**
     * 取消任务
     */
    public void cancelTask() {
        this.status = STATUS_CANCELLED;
        this.actualEndTime = LocalDateTime.now();
    }

    /**
     * 增加重试次数
     */
    public void incrementRetryCount() {
        this.retryCount = (this.retryCount == null ? 0 : this.retryCount) + 1;
    }

    /**
     * 更新进度
     */
    public void updateProgress(int progress) {
        this.progress = Math.max(0, Math.min(100, progress));
    }
}
