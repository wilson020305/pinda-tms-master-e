package com.itheima.pinda.dto;

import com.itheima.pinda.enums.VehicleStatus;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 车辆创建DTO
 */
@Data
public class VehicleCreateDTO {
    @NotBlank
    private String plateNumber;
    @NotBlank
    private String vehicleType;
    private String brandModel;
    @NotNull
    private BigDecimal loadCapacity;
    @NotNull
    private BigDecimal volume;
    private BigDecimal length;
    private BigDecimal width;
    private BigDecimal height;
    private VehicleStatus status = VehicleStatus.AVAILABLE;
    private Long fleetId;
    private Long currentDriverId;
    private LocalDate insuranceExpiryDate;
    private LocalDate inspectionExpiryDate;
}

