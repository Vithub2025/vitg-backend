package com.vitg.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class PaymentRequestDTO {
    private BigDecimal amount;
    private String currency;
    private Integer studentId;
}
