package com.itheima.pinda.controller.dto;

import lombok.Data;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
public class ConfirmPaymentDTO {
    @NotBlank
    private String operator;
    @NotNull
    @DecimalMin(value = "0", inclusive = true)
    private BigDecimal actualAmount;
    private String paymentVoucher;
}
