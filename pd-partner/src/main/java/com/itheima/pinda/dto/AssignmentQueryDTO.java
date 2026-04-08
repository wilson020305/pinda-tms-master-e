package com.itheima.pinda.dto;

import lombok.Data;

/**
 * 分配查询DTO
 */
@Data
public class AssignmentQueryDTO {
    private Long current = 1L;
    private Long size = 10L;
    private Long vehicleId;
    private Long driverId;
    private String status; // ACTIVE/INACTIVE
}

