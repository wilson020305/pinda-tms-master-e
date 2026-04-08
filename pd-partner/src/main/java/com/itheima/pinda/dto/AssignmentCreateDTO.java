package com.itheima.pinda.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 分配创建DTO
 */
@Data
public class AssignmentCreateDTO {
    @NotNull
    private Long vehicleId;
    @NotNull
    private Long driverId;
    private String remark;
}

