package com.itheima.pinda.cargo.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.itheima.pinda.base.entity.Entity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.DecimalMin;
import java.math.BigDecimal;

/**
 * 货物主数据实体
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("cargo")
@ApiModel(value = "Cargo", description = "货物主数据")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Cargo extends Entity<Long> {

    // id字段已在SuperEntity中定义，无需重复定义
    
    @ApiModelProperty("货物名称")
    @NotBlank(message = "货物名称不能为空")
    private String name;
    
    @ApiModelProperty("货物编码")
    @NotBlank(message = "货物编码不能为空")
    private String code;
    
    @ApiModelProperty("货物分类")
    @NotBlank(message = "货物分类不能为空")
    private String category; // NORMAL-普通货物, DANGEROUS-危险品, FRAGILE-易碎品, FRESH-生鲜, FROZEN-冷冻
    
    @ApiModelProperty("货物类型")
    private String type; // BULK-散货, PACKAGE-包装货, CONTAINER-集装箱
    
    @ApiModelProperty("包装类型")
    private String packageType; // CARTON-纸箱, WOODEN-木箱, PLASTIC-塑料箱, BAG-袋装, BARREL-桶装
    
    @ApiModelProperty("重量(kg)")
    @NotNull(message = "重量不能为空")
    @DecimalMin(value = "0.01", message = "重量必须大于0")
    private BigDecimal weight;
    
    @ApiModelProperty("体积(m³)")
    @NotNull(message = "体积不能为空")
    @DecimalMin(value = "0.001", message = "体积必须大于0")
    private BigDecimal volume;
    
    @ApiModelProperty("长度(cm)")
    private BigDecimal length;
    
    @ApiModelProperty("宽度(cm)")
    private BigDecimal width;
    
    @ApiModelProperty("高度(cm)")
    private BigDecimal height;
    
    @ApiModelProperty("数量")
    @NotNull(message = "数量不能为空")
    private Integer quantity;
    
    @ApiModelProperty("单位")
    private String unit; // PIECE-件, BOX-箱, TON-吨, CUBIC-立方
    
    @ApiModelProperty("货物价值")
    @DecimalMin(value = "0", message = "货物价值不能为负数")
    private BigDecimal value;
    
    @ApiModelProperty("保价金额")
    @DecimalMin(value = "0", message = "保价金额不能为负数")
    @JsonProperty("insuredValue")
    private BigDecimal insuredValue;
    
    @ApiModelProperty("保险费率")
    @DecimalMin(value = "0", message = "保险费率不能为负数")
    @JsonProperty("insuranceRate")
    private BigDecimal insuranceRate;
    
    @ApiModelProperty("条形码")
    private String barcode;
    
    @ApiModelProperty("二维码")
    @JsonProperty("qrCode")
    private String qrCode;
    
    @ApiModelProperty("货物描述")
    private String description;
    
    @ApiModelProperty("特殊要求")
    @JsonProperty("specialRequirements")
    private String specialRequirements; // JSON格式存储特殊要求
    
    @ApiModelProperty("存储条件")
    @JsonProperty("storageConditions")
    private String storageConditions; // NORMAL-常温, COLD-冷藏, FROZEN-冷冻, DRY-干燥
    
    @ApiModelProperty("运输要求")
    @JsonProperty("transportRequirements")
    private String transportRequirements; // UPRIGHT-直立, HORIZONTAL-平放, NO_STACK-不可堆叠
    
    @ApiModelProperty("危险品等级")
    @JsonProperty("dangerLevel")
    private String dangerLevel; // 1-9级，非危险品为空
    
    @ApiModelProperty("UN编号")
    @JsonProperty("unNumber")
    private String unNumber; // 危险品UN编号
    
    @ApiModelProperty("状态")
    private String status; // ENABLED-启用, DISABLED-禁用
    
    @ApiModelProperty("客户ID")
    @JsonProperty("customerId")
    private Long customerId;
    
    @ApiModelProperty("备注")
    private String remark;
}
