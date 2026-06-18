package com.vitg.service;

import com.razorpay.RazorpayException;
import com.vitg.dto.PaymentRequestDTO;
import com.vitg.dto.PaymentResponseDTO;

public interface PaymentService {
    PaymentResponseDTO createOrder(PaymentRequestDTO requestDto) throws RazorpayException;
    String  confirmPayment(String orderId, String paymentId, String signature) throws Exception;
}

