package com.itheima.pinda.dto;

import com.itheima.pinda.enums.VehicleStatus;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 车辆更新DTO
 */
@Data
public class VehicleUpdateDTO {
    @NotNull
    private Long id;
    private String vehicleType;
    private String brandModel;
    private BigDecimal loadCapacity;
    private BigDecimal volume;
    private BigDecimal length;
    private BigDecimal width;
    private BigDecimal height;
    private VehicleStatus status;
    private Long fleetId;
    private Long currentDriverId;
    private LocalDate insuranceExpiryDate;
    private LocalDate inspectionExpiryDate;
}

