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
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 车辆档案实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pd_vehicle")
@ApiModel(value = "Vehicle", description = "车辆档案")
public class Vehicle extends Entity<Long> {

    @ApiModelProperty(value = "车牌号")
    @NotBlank(message = "车牌号不能为空")
    @Size(max = 20, message = "车牌号长度不能超过20个字符")
    private String plateNumber;

    @ApiModelProperty(value = "车辆类型")
    @NotBlank(message = "车辆类型不能为空")
    @Size(max = 50, message = "车辆类型长度不能超过50个字符")
    private String vehicleType;

    @ApiModelProperty(value = "品牌型号")
    @Size(max = 100, message = "品牌型号长度不能超过100个字符")
    private String brandModel;

    @ApiModelProperty(value = "车辆颜色")
    @Size(max = 20, message = "车辆颜色长度不能超过20个字符")
    private String vehicleColor;

    @ApiModelProperty(value = "载重量(吨)")
    @NotNull(message = "载重量不能为空")
    private BigDecimal loadCapacity;

    @ApiModelProperty(value = "容积(立方米)")
    @NotNull(message = "容积不能为空")
    private BigDecimal volume;

    @ApiModelProperty(value = "车长(米)")
    private BigDecimal length;

    @ApiModelProperty(value = "车宽(米)")
    private BigDecimal width;

    @ApiModelProperty(value = "车高(米)")
    private BigDecimal height;

    @ApiModelProperty(value = "轴数")
    private Integer axleCount;

    @ApiModelProperty(value = "发动机号")
    @Size(max = 50, message = "发动机号长度不能超过50个字符")
    private String engineNumber;

    @ApiModelProperty(value = "车架号")
    @Size(max = 50, message = "车架号长度不能超过50个字符")
    private String frameNumber;

    @ApiModelProperty(value = "燃料类型：汽油、柴油、电动、混合动力")
    private String fuelType;

    @ApiModelProperty(value = "百公里油耗(升)")
    private BigDecimal fuelConsumption;

    @ApiModelProperty(value = "购买日期")
    private LocalDate purchaseDate;

    @ApiModelProperty(value = "购买价格(元)")
    private BigDecimal purchasePrice;

    @ApiModelProperty(value = "保险公司")
    @Size(max = 100, message = "保险公司长度不能超过100个字符")
    private String insuranceCompany;

    @ApiModelProperty(value = "保险单号")
    @Size(max = 100, message = "保险单号长度不能超过100个字符")
    private String insurancePolicyNumber;

    @ApiModelProperty(value = "保险到期日期")
    private LocalDate insuranceExpiryDate;

    @ApiModelProperty(value = "年检到期日期")
    private LocalDate inspectionExpiryDate;

    @ApiModelProperty(value = "道路运输证号")
    @Size(max = 100, message = "道路运输证号长度不能超过100个字符")
    private String operationLicenseNumber;

    @ApiModelProperty(value = "道路运输证到期日期")
    private LocalDate operationLicenseExpiryDate;

    @ApiModelProperty(value = "车辆状态：AVAILABLE-可用，MAINTENANCE-维修中，DISABLED-停用，SCRAPPED-报废")
    @NotBlank(message = "车辆状态不能为空")
    private String status;

    @ApiModelProperty(value = "所属车队ID")
    private Long fleetId;

    @ApiModelProperty(value = "当前司机ID")
    private Long currentDriverId;

    @ApiModelProperty(value = "GPS设备ID")
    @Size(max = 50, message = "GPS设备ID长度不能超过50个字符")
    private String gpsDeviceId;

    @ApiModelProperty(value = "温控设备ID")
    @Size(max = 50, message = "温控设备ID长度不能超过50个字符")
    private String temperatureDeviceId;

    @ApiModelProperty(value = "称重设备ID")
    @Size(max = 50, message = "称重设备ID长度不能超过50个字符")
    private String weighingDeviceId;

    @ApiModelProperty(value = "最后维护日期")
    private LocalDate lastMaintenanceDate;

    @ApiModelProperty(value = "下次维护日期")
    private LocalDate nextMaintenanceDate;

    @ApiModelProperty(value = "维护里程(公里)")
    private Integer maintenanceMileage;

    @ApiModelProperty(value = "总里程(公里)")
    private Integer totalMileage;

    @ApiModelProperty(value = "备注")
    @Size(max = 500, message = "备注长度不能超过500个字符")
    private String remark;

    /**
     * 车辆状态枚举
     */
    public enum VehicleStatus {
        AVAILABLE("可用"),
        MAINTENANCE("维修中"),
        DISABLED("停用"),
        SCRAPPED("报废");

        private final String description;

        VehicleStatus(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 燃料类型枚举
     */
    public enum FuelType {
        GASOLINE("汽油"),
        DIESEL("柴油"),
        ELECTRIC("电动"),
        HYBRID("混合动力");

        private final String description;

        FuelType(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }
}
