package com.vitg.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaymentResponseDTO {
	
    private String razorpayOrderId;
    private String currency;
    private Integer amount;
    private String key;
}