package com.itheima.pinda.rate.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.base.entity.SuperEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * 特殊费率实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_special_rate")
@ApiModel(value = "SpecialRate", description = "特殊费率")
public class SpecialRate extends SuperEntity<Long> {

    @ApiModelProperty("特殊费率编码")
    @NotBlank(message = "特殊费率编码不能为空")
    private String specialRateCode;

    @ApiModelProperty("特殊费率名称")
    @NotBlank(message = "特殊费率名称不能为空")
    private String specialRateName;

    @ApiModelProperty("特殊费率类型")
    @NotBlank(message = "特殊费率类型不能为空")
    private String specialRateType; // HOLIDAY-节假日, PEAK_HOUR-高峰时段, WEATHER-天气, EVENT-活动

    @ApiModelProperty("适用日期")
    private LocalDate applicableDate;

    @ApiModelProperty("适用开始时间")
    private LocalTime startTime;

    @ApiModelProperty("适用结束时间")
    private LocalTime endTime;

    @ApiModelProperty("适用地点编码")
    private String locationCode;

    @ApiModelProperty("适用地点名称")
    private String locationName;

    @ApiModelProperty("适用车型编码")
    private String vehicleTypeCode;

    @ApiModelProperty("适用车型名称")
    private String vehicleTypeName;

    @ApiModelProperty("适用货物类型编码")
    private String cargoTypeCode;

    @ApiModelProperty("适用货物类型名称")
    private String cargoTypeName;

    @ApiModelProperty("费率调整类型")
    @NotBlank(message = "费率调整类型不能为空")
    private String adjustmentType; // PERCENTAGE-百分比, FIXED-固定金额

    @ApiModelProperty("费率调整值")
    @NotNull(message = "费率调整值不能为空")
    private BigDecimal adjustmentValue;

    @ApiModelProperty("调整方向")
    @NotBlank(message = "调整方向不能为空")
    private String adjustmentDirection; // INCREASE-增加, DECREASE-减少

    @ApiModelProperty("特殊费率状态")
    @NotBlank(message = "特殊费率状态不能为空")
    private String specialRateStatus; // ENABLED-启用, DISABLED-禁用

    @ApiModelProperty("生效开始时间")
    private LocalDate effectiveStartDate;

    @ApiModelProperty("生效结束时间")
    private LocalDate effectiveEndDate;

    @ApiModelProperty("备注")
    private String remark;
}
