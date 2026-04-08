package com.itheima.pinda.resource.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.base.entity.Entity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDate;

/**
 * 车辆司机分配历史实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_vehicle_driver_assignment")
@ApiModel(value = "VehicleDriverAssignment", description = "车辆司机分配历史")
public class VehicleDriverAssignment extends Entity<Long> {

    @ApiModelProperty(value = "车辆ID")
    @NotNull(message = "车辆ID不能为空")
    private Long vehicleId;

    @ApiModelProperty(value = "司机ID")
    @NotNull(message = "司机ID不能为空")
    private Long driverId;

    @ApiModelProperty(value = "车队ID")
    private Long fleetId;

    @ApiModelProperty(value = "分配日期")
    @NotNull(message = "分配日期不能为空")
    private LocalDate assignmentDate;

    @ApiModelProperty(value = "结束日期")
    private LocalDate endDate;

    @ApiModelProperty(value = "分配状态：ACTIVE-活跃，INACTIVE-非活跃，TRANSFERRED-已转移，ENDED-已结束")
    @NotNull(message = "分配状态不能为空")
    private String status;

    @ApiModelProperty(value = "分配类型：MANUAL-手动分配，AUTO-自动分配，TRANSFER-转移分配")
    private String assignmentType;

    @ApiModelProperty(value = "优先级：HIGH-高，MEDIUM-中，LOW-低")
    private String priority;

    @ApiModelProperty(value = "分配原因")
    @Size(max = 200, message = "分配原因长度不能超过200个字符")
    private String assignmentReason;

    @ApiModelProperty(value = "结束原因")
    @Size(max = 200, message = "结束原因长度不能超过200个字符")
    private String endReason;

    @ApiModelProperty(value = "分配人员ID")
    private Long assignedBy;

    @ApiModelProperty(value = "分配人员姓名")
    @Size(max = 50, message = "分配人员姓名长度不能超过50个字符")
    private String assignedByName;

    @ApiModelProperty(value = "结束人员ID")
    private Long endedBy;

    @ApiModelProperty(value = "结束人员姓名")
    @Size(max = 50, message = "结束人员姓名长度不能超过50个字符")
    private String endedByName;

    @ApiModelProperty(value = "预计使用天数")
    private Integer expectedDays;

    @ApiModelProperty(value = "实际使用天数")
    private Integer actualDays;

    @ApiModelProperty(value = "使用里程(公里)")
    private Integer usageMileage;

    @ApiModelProperty(value = "燃油消耗(升)")
    private Double fuelConsumption;

    @ApiModelProperty(value = "维护次数")
    private Integer maintenanceCount;

    @ApiModelProperty(value = "事故次数")
    private Integer accidentCount;

    @ApiModelProperty(value = "违章次数")
    private Integer violationCount;

    @ApiModelProperty(value = "评分")
    private Double rating;

    @ApiModelProperty(value = "评价内容")
    @Size(max = 500, message = "评价内容长度不能超过500个字符")
    private String evaluation;

    @ApiModelProperty(value = "是否主要司机")
    private Boolean isPrimary;

    @ApiModelProperty(value = "是否临时分配")
    private Boolean isTemporary;

    @ApiModelProperty(value = "备注")
    @Size(max = 500, message = "备注长度不能超过500个字符")
    private String remark;

    /**
     * 分配状态枚举
     */
    public enum AssignmentStatus {
        ACTIVE("活跃"),
        INACTIVE("非活跃"),
        TRANSFERRED("已转移"),
        ENDED("已结束");

        private final String description;

        AssignmentStatus(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 分配类型枚举
     */
    public enum AssignmentType {
        MANUAL("手动分配"),
        AUTO("自动分配"),
        TRANSFER("转移分配");

        private final String description;

        AssignmentType(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 优先级枚举
     */
    public enum PriorityLevel {
        HIGH("高"),
        MEDIUM("中"),
        LOW("低");

        private final String description;

        PriorityLevel(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }
}
