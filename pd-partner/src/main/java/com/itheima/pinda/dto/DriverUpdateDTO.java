package com.itheima.pinda.dto;

import com.itheima.pinda.enums.DriverStatus;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * 司机更新DTO
 */
@Data
public class DriverUpdateDTO {
    @NotNull
    private Long id;
    private String name;
    private String driverLicenseType;
    private LocalDate driverLicenseExpiryDate;
    private String qualificationNumber;
    private LocalDate qualificationExpiryDate;
    private String phone;
    private DriverStatus status;
    private Long fleetId;
    private Long currentVehicleId;
}

