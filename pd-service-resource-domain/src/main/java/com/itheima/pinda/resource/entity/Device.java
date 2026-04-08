package com.itheima.pinda.resource.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.pinda.base.entity.Entity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDate;

/**
 * 设备管理实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_device")
@ApiModel(value = "Device", description = "设备管理")
public class Device extends Entity<Long> {

    @ApiModelProperty(value = "设备编号")
    @NotBlank(message = "设备编号不能为空")
    @Size(max = 50, message = "设备编号长度不能超过50个字符")
    private String deviceCode;

    @ApiModelProperty(value = "设备名称")
    @NotBlank(message = "设备名称不能为空")
    @Size(max = 100, message = "设备名称长度不能超过100个字符")
    private String deviceName;

    @ApiModelProperty(value = "设备类型：GPS-GPS设备，TEMPERATURE-温控设备，WEIGHING-称重设备")
    @NotBlank(message = "设备类型不能为空")
    private String deviceType;

    @ApiModelProperty(value = "设备型号")
    @Size(max = 100, message = "设备型号长度不能超过100个字符")
    private String model;

    @ApiModelProperty(value = "设备品牌")
    @Size(max = 50, message = "设备品牌长度不能超过50个字符")
    private String brand;

    @ApiModelProperty(value = "设备序列号")
    @Size(max = 100, message = "设备序列号长度不能超过100个字符")
    private String serialNumber;

    @ApiModelProperty(value = "安装位置")
    @Size(max = 200, message = "安装位置长度不能超过200个字符")
    private String installLocation;

    @ApiModelProperty(value = "安装日期")
    private LocalDate installDate;

    @ApiModelProperty(value = "保修期(月)")
    private Integer warrantyMonths;

    @ApiModelProperty(value = "设备状态：NORMAL-正常，FAULT-故障，MAINTENANCE-维修中，RETIRED-报废")
    @NotBlank(message = "设备状态不能为空")
    private String status;

    @ApiModelProperty(value = "所属车辆ID")
    private Long vehicleId;

    @ApiModelProperty(value = "最后维护日期")
    private LocalDate lastMaintenanceDate;

    @ApiModelProperty(value = "下次维护日期")
    private LocalDate nextMaintenanceDate;

    @ApiModelProperty(value = "设备参数(JSON格式)")
    @Size(max = 1000, message = "设备参数长度不能超过1000个字符")
    private String parameters;

    @ApiModelProperty(value = "备注")
    @Size(max = 500, message = "备注长度不能超过500个字符")
    private String remark;
}
