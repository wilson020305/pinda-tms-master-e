package com.itheima.pinda.DTO;

import com.itheima.pinda.enums.TaskType;
import com.itheima.pinda.enums.PriorityLevel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Min;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * 调度任务创建DTO
 *
 * @author itheima
 * @since 2025-01-14
 */
@Data
@ApiModel(value = "DispatchTaskCreateDTO", description = "调度任务创建参数")
public class DispatchTaskCreateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 任务名称
     */
    @ApiModelProperty(value = "任务名称", required = true, example = "北京市区日常配送调度")
    @NotBlank(message = "任务名称不能为空")
    private String taskName;

    /**
     * 任务类型
     */
    @ApiModelProperty(value = "任务类型", required = true, example = "DAILY")
    @NotNull(message = "任务类型不能为空")
    private TaskType taskType;

    /**
     * 优先级
     */
    @ApiModelProperty(value = "优先级", example = "MEDIUM")
    private PriorityLevel priorityLevel = PriorityLevel.MEDIUM;

    /**
     * 订单ID列表
     */
    @ApiModelProperty(value = "订单ID列表", required = true)
    @NotNull(message = "订单列表不能为空")
    private List<Long> orderIds;

    /**
     * 车辆ID列表（可选，为空时自动分配）
     */
    @ApiModelProperty(value = "车辆ID列表")
    private List<Long> vehicleIds;

    /**
     * 司机ID列表（可选，为空时自动分配）
     */
    @ApiModelProperty(value = "司机ID列表")
    private List<Long> driverIds;

    /**
     * 算法类型
     */
    @ApiModelProperty(value = "算法类型", example = "Genetic VRP")
    private String algorithmType;

    /**
     * 优化目标配置
     */
    @ApiModelProperty(value = "优化目标配置")
    private Map<String, Object> optimizationObjectives;

    /**
     * 约束条件配置
     */
    @ApiModelProperty(value = "约束条件配置")
    private Map<String, Object> constraintsConfig;

    /**
     * 最大执行时间（秒）
     */
    @ApiModelProperty(value = "最大执行时间（秒）", example = "300")
    @Min(value = 1, message = "最大执行时间必须大于0")
    private Integer maxExecutionTime = 300;

    /**
     * 是否立即执行
     */
    @ApiModelProperty(value = "是否立即执行", example = "true")
    private Boolean executeImmediately = true;

    /**
     * 计划执行时间（如果不立即执行）
     */
    @ApiModelProperty(value = "计划执行时间")
    private String scheduledTime;

    /**
     * 任务描述
     */
    @ApiModelProperty(value = "任务描述")
    private String description;

    /**
     * 获取订单数量
     */
    public Integer getOrderCount() {
        return orderIds != null ? orderIds.size() : 0;
    }

    /**
     * 获取车辆数量
     */
    public Integer getVehicleCount() {
        return vehicleIds != null ? vehicleIds.size() : 0;
    }

    /**
     * 获取司机数量
     */
    public Integer getDriverCount() {
        return driverIds != null ? driverIds.size() : 0;
    }

    /**
     * 检查是否需要自动分配车辆
     */
    public boolean needAutoAssignVehicles() {
        return vehicleIds == null || vehicleIds.isEmpty();
    }

    /**
     * 检查是否需要自动分配司机
     */
    public boolean needAutoAssignDrivers() {
        return driverIds == null || driverIds.isEmpty();
    }
}
