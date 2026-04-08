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
 * 费率计算记录实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_rate_calculation")
@ApiModel(value = "RateCalculation", description = "费率计算记录")
public class RateCalculation extends SuperEntity<Long> {

    @ApiModelProperty("计算记录编码")
    @NotBlank(message = "计算记录编码不能为空")
    private String calculationCode;

    @ApiModelProperty("订单编码")
    private String orderCode;

    @ApiModelProperty("任务编码")
    private String taskCode;

    @ApiModelProperty("起始地点编码")
    @NotBlank(message = "起始地点编码不能为空")
    private String startLocationCode;

    @ApiModelProperty("起始地点名称")
    private String startLocationName;

    @ApiModelProperty("目的地点编码")
    @NotBlank(message = "目的地点编码不能为空")
    private String endLocationCode;

    @ApiModelProperty("目的地点名称")
    private String endLocationName;

    @ApiModelProperty("距离(公里)")
    private BigDecimal distance;

    @ApiModelProperty("重量(吨)")
    private BigDecimal weight;

    @ApiModelProperty("体积(立方米)")
    private BigDecimal volume;

    @ApiModelProperty("车型编码")
    private String vehicleTypeCode;

    @ApiModelProperty("车型名称")
    private String vehicleTypeName;

    @ApiModelProperty("货物类型编码")
    private String cargoTypeCode;

    @ApiModelProperty("货物类型名称")
    private String cargoTypeName;

    @ApiModelProperty("基础运费")
    @NotNull(message = "基础运费不能为空")
    private BigDecimal baseFreight;

    @ApiModelProperty("附加费用")
    private BigDecimal additionalFee;

    @ApiModelProperty("特殊时段费用")
    private BigDecimal specialTimeFee;

    @ApiModelProperty("节假日费用")
    private BigDecimal holidayFee;

    @ApiModelProperty("总费用")
    @NotNull(message = "总费用不能为空")
    private BigDecimal totalAmount;

    @ApiModelProperty("使用的费率规则编码")
    private String usedRuleCode;

    @ApiModelProperty("计算详情")
    private String calculationDetails; // JSON格式存储计算过程

    @ApiModelProperty("计算时间")
    @NotNull(message = "计算时间不能为空")
    private LocalDateTime calculationTime;

    @ApiModelProperty("计算状态")
    @NotBlank(message = "计算状态不能为空")
    private String calculationStatus; // SUCCESS-成功, FAILED-失败

    @ApiModelProperty("备注")
    private String remark;
}
