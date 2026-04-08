package com.itheima.pinda.dto;

import com.itheima.pinda.enums.DriverStatus;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * 司机创建DTO
 */
@Data
public class DriverCreateDTO {
    @NotBlank
    private String name;
    @NotBlank
    private String idNumber;
    @NotBlank
    private String driverLicenseNumber;
    @NotBlank
    private String driverLicenseType;
    private LocalDate driverLicenseExpiryDate;
    private String qualificationNumber;
    private LocalDate qualificationExpiryDate;
    @NotBlank
    private String phone;
    private DriverStatus status = DriverStatus.ACTIVE;
    private Long fleetId;
    private Long currentVehicleId;
}

