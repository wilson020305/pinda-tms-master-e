package com.itheima.pinda.controller.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class ApprovalActionDTO {
    @NotBlank
    private String approver;
    private String comment;
    private String reason;
}
