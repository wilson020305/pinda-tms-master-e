package com.itheima.pinda.dto;

import com.itheima.pinda.enums.VehicleStatus;
import lombok.Data;

import java.io.Serializable;

/**
 * 车辆查询DTO
 */
@Data
public class VehicleQueryDTO implements Serializable {
    private Long current = 1L;
    private Long size = 10L;
    private VehicleStatus status;
    private String plateNoLike;
    private Long fleetId;
}

