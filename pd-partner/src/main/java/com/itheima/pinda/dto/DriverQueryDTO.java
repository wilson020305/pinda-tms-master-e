package com.itheima.pinda.dto;

import com.itheima.pinda.enums.DriverStatus;
import lombok.Data;

import java.io.Serializable;

/**
 * 司机查询DTO
 */
@Data
public class DriverQueryDTO implements Serializable {
    private Long current = 1L;
    private Long size = 10L;
    private DriverStatus status;
    private String nameOrPhone;
    private Long fleetId;
}

