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
 * 工作流实体类
 * 
 * @author TMS开发团队
 * @since 2025-08-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("pd_workflow")
@ApiModel(value = "Workflow对象", description = "工作流")
public class Workflow implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "工作流ID")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    @ApiModelProperty(value = "工作流名称")
    @TableField("name")
    @NotBlank(message = "工作流名称不能为空")
    private String name;

    @ApiModelProperty(value = "工作流描述")
    @TableField("description")
    private String description;

    @ApiModelProperty(value = "工作流类型")
    @TableField("type")
    @NotBlank(message = "工作流类型不能为空")
    private String type;

    @ApiModelProperty(value = "工作流状态：DRAFT-草稿，ACTIVE-激活，INACTIVE-停用，DELETED-已删除")
    @TableField("status")
    @NotBlank(message = "工作流状态不能为空")
    private String status;

    @ApiModelProperty(value = "工作流版本")
    @TableField("version")
    @NotNull(message = "工作流版本不能为空")
    private Integer version;

    @ApiModelProperty(value = "工作流定义JSON")
    @TableField("definition")
    private String definition;

    @ApiModelProperty(value = "工作流配置JSON")
    @TableField("configuration")
    private String configuration;

    @ApiModelProperty(value = "是否启用")
    @TableField("enabled")
    private Boolean enabled;

    @ApiModelProperty(value = "优先级")
    @TableField("priority")
    private Integer priority;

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

    @ApiModelProperty(value = "分类")
    @TableField("category")
    private String category;

    @ApiModelProperty(value = "执行次数")
    @TableField("execution_count")
    private Integer executionCount;

    @ApiModelProperty(value = "成功次数")
    @TableField("success_count")
    private Integer successCount;

    @ApiModelProperty(value = "失败次数")
    @TableField("failure_count")
    private Integer failureCount;

    @ApiModelProperty(value = "最后执行时间")
    @TableField("last_execution_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime lastExecutionTime;

    @ApiModelProperty(value = "最后执行状态")
    @TableField("last_execution_status")
    private String lastExecutionStatus;

    @ApiModelProperty(value = "平均执行时间（毫秒）")
    @TableField("avg_execution_time")
    private Long avgExecutionTime;

    // 工作流状态常量
    public static final String STATUS_DRAFT = "DRAFT";
    public static final String STATUS_ACTIVE = "ACTIVE";
    public static final String STATUS_INACTIVE = "INACTIVE";
    public static final String STATUS_DELETED = "DELETED";

    // 工作流类型常量
    public static final String TYPE_ORDER_PROCESS = "ORDER_PROCESS";
    public static final String TYPE_TRANSPORT_TASK = "TRANSPORT_TASK";
    public static final String TYPE_PICKUP_TASK = "PICKUP_TASK";
    public static final String TYPE_DELIVERY_TASK = "DELIVERY_TASK";
    public static final String TYPE_BILLING_PROCESS = "BILLING_PROCESS";
    public static final String TYPE_APPROVAL_PROCESS = "APPROVAL_PROCESS";

    // 执行状态常量
    public static final String EXECUTION_STATUS_SUCCESS = "SUCCESS";
    public static final String EXECUTION_STATUS_FAILURE = "FAILURE";
    public static final String EXECUTION_STATUS_RUNNING = "RUNNING";
    public static final String EXECUTION_STATUS_PENDING = "PENDING";
    public static final String EXECUTION_STATUS_CANCELLED = "CANCELLED";

    /**
     * 判断工作流是否激活
     */
    public boolean isActive() {
        return STATUS_ACTIVE.equals(this.status) && Boolean.TRUE.equals(this.enabled);
    }

    /**
     * 判断工作流是否可执行
     */
    public boolean isExecutable() {
        return isActive() && this.definition != null && !this.definition.trim().isEmpty();
    }

    /**
     * 获取成功率
     */
    public double getSuccessRate() {
        if (executionCount == null || executionCount == 0) {
            return 0.0;
        }
        if (successCount == null) {
            return 0.0;
        }
        return (double) successCount / executionCount * 100;
    }

    /**
     * 获取失败率
     */
    public double getFailureRate() {
        if (executionCount == null || executionCount == 0) {
            return 0.0;
        }
        if (failureCount == null) {
            return 0.0;
        }
        return (double) failureCount / executionCount * 100;
    }

    /**
     * 增加执行次数
     */
    public void incrementExecutionCount() {
        this.executionCount = (this.executionCount == null ? 0 : this.executionCount) + 1;
    }

    /**
     * 增加成功次数
     */
    public void incrementSuccessCount() {
        this.successCount = (this.successCount == null ? 0 : this.successCount) + 1;
        this.lastExecutionStatus = EXECUTION_STATUS_SUCCESS;
        this.lastExecutionTime = LocalDateTime.now();
    }

    /**
     * 增加失败次数
     */
    public void incrementFailureCount() {
        this.failureCount = (this.failureCount == null ? 0 : this.failureCount) + 1;
        this.lastExecutionStatus = EXECUTION_STATUS_FAILURE;
        this.lastExecutionTime = LocalDateTime.now();
    }

    /**
     * 更新平均执行时间
     */
    public void updateAvgExecutionTime(long executionTime) {
        if (this.avgExecutionTime == null) {
            this.avgExecutionTime = executionTime;
        } else {
            // 简单的移动平均
            this.avgExecutionTime = (this.avgExecutionTime + executionTime) / 2;
        }
    }
}
