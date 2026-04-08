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
import java.time.LocalDateTime;

/**
 * 费率规则实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_rate_rule")
@ApiModel(value = "RateRule", description = "费率规则")
public class RateRule extends SuperEntity<Long> {

    @ApiModelProperty("费率规则编码")
    @NotBlank(message = "费率规则编码不能为空")
    private String ruleCode;

    @ApiModelProperty("费率规则名称")
    @NotBlank(message = "费率规则名称不能为空")
    private String ruleName;

    @ApiModelProperty("费率规则类型")
    @NotBlank(message = "费率规则类型不能为空")
    private String ruleType; // ROUTE-路线费率, VEHICLE-车型费率, CARGO-货物费率, TIME-时段费率, SPECIAL-特殊费率

    @ApiModelProperty("规则优先级")
    @NotNull(message = "规则优先级不能为空")
    private Integer priority;

    @ApiModelProperty("起始地点编码")
    private String startLocationCode;

    @ApiModelProperty("起始地点名称")
    private String startLocationName;

    @ApiModelProperty("目的地点编码")
    private String endLocationCode;

    @ApiModelProperty("目的地点名称")
    private String endLocationName;

    @ApiModelProperty("车型编码")
    private String vehicleTypeCode;

    @ApiModelProperty("车型名称")
    private String vehicleTypeName;

    @ApiModelProperty("货物类型编码")
    private String cargoTypeCode;

    @ApiModelProperty("货物类型名称")
    private String cargoTypeName;

    @ApiModelProperty("基础费率")
    @NotNull(message = "基础费率不能为空")
    private BigDecimal baseRate;

    @ApiModelProperty("费率单位")
    @NotBlank(message = "费率单位不能为空")
    private String rateUnit; // PER_KM-每公里, PER_TON-每吨, PER_CUBIC-每立方, PER_ORDER-每单

    @ApiModelProperty("最小费用")
    private BigDecimal minAmount;

    @ApiModelProperty("最大费用")
    private BigDecimal maxAmount;

    @ApiModelProperty("阶梯定价规则")
    private String tierRules; // JSON格式存储阶梯定价规则

    @ApiModelProperty("特殊时段开始时间")
    private String specialTimeStart;

    @ApiModelProperty("特殊时段结束时间")
    private String specialTimeEnd;

    @ApiModelProperty("特殊时段费率")
    private BigDecimal specialTimeRate;

    @ApiModelProperty("节假日费率")
    private BigDecimal holidayRate;

    @ApiModelProperty("生效开始时间")
    private LocalDateTime effectiveStartTime;

    @ApiModelProperty("生效结束时间")
    private LocalDateTime effectiveEndTime;

    @ApiModelProperty("规则状态")
    @NotBlank(message = "规则状态不能为空")
    private String ruleStatus; // ENABLED-启用, DISABLED-禁用

    @ApiModelProperty("备注")
    private String remark;
}
