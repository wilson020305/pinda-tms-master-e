package com.itheima.pinda.controller.dto;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class CreatePaymentApprovalDTO {
    private String title;
    private String remark;
    private String expectedPayDate;
    @NotEmpty
    private List<String> recordIds;
}
