package com.itheima.pinda.performance.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 绩效指标实体
 */
@Data
@TableName("pd_performance_metrics")
@ApiModel(value = "PerformanceMetrics", description = "绩效指标")
public class PerformanceMetrics implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("绩效指标编码")
    @NotBlank(message = "绩效指标编码不能为空")
    private String metricsCode;

    @ApiModelProperty("指标名称")
    @NotBlank(message = "指标名称不能为空")
    private String metricsName;

    @ApiModelProperty("指标类型")
    @NotBlank(message = "指标类型不能为空")
    private String metricsType; // ORDER_COUNT-订单数量, REVENUE-收入, EFFICIENCY-效率, QUALITY-质量

    @ApiModelProperty("统计维度")
    @NotBlank(message = "统计维度不能为空")
    private String dimension; // DRIVER-司机, VEHICLE-车辆, CUSTOMER-客户, ROUTE-路线, TIME-时间

    @ApiModelProperty("统计对象编码")
    private String objectCode; // 司机编码、车辆编码、客户编码等

    @ApiModelProperty("统计对象名称")
    private String objectName;

    @ApiModelProperty("统计日期")
    @NotNull(message = "统计日期不能为空")
    private LocalDate statisticsDate;

    @ApiModelProperty("统计周期")
    @NotBlank(message = "统计周期不能为空")
    private String period; // DAILY-日, WEEKLY-周, MONTHLY-月, QUARTERLY-季度, YEARLY-年

    @ApiModelProperty("指标值")
    @NotNull(message = "指标值不能为空")
    private BigDecimal metricsValue;

    @ApiModelProperty("目标值")
    private BigDecimal targetValue;

    @ApiModelProperty("完成率")
    private BigDecimal completionRate;

    @ApiModelProperty("单位")
    private String unit; // 个、元、小时、公里等

    @ApiModelProperty("权重")
    private BigDecimal weight;

    @ApiModelProperty("评分")
    private BigDecimal score;

    @ApiModelProperty("等级")
    private String grade; // EXCELLENT-优秀, GOOD-良好, AVERAGE-一般, POOR-差

    @ApiModelProperty("统计时间")
    private LocalDateTime statisticsTime;

    @ApiModelProperty("备注")
    private String remark;
}
