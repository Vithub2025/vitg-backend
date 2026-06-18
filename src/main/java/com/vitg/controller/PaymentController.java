package com.vitg.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vitg.dto.PaymentRequestDTO;
import com.vitg.dto.PaymentResponseDTO;
import com.vitg.service.PaymentService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;


@RestController
@RequestMapping("/api/payment")

public class PaymentController {
	
	@Autowired
    private PaymentService paymentService;
	
	// Endpoint to create an order with GST and tax
	@PostMapping("/create-order")
	public ResponseEntity<?> createOrder(@RequestBody PaymentRequestDTO dto) {
	    try {
	        PaymentResponseDTO response = paymentService.createOrder(dto);
	        return ResponseEntity.ok(response);
	    } catch (Exception e) {
	        return ResponseEntity.status(500).body("Failed to create order: " + e.getMessage());
	    }
	}

	@PostMapping("/verify-payment")
	public ResponseEntity<?> verifyPayment(
	        @RequestParam String order_id,
	        @RequestParam String payment_id,
	        @RequestParam String signature) {
	    try {
	        String result = paymentService.confirmPayment(order_id, payment_id, signature);
	        if ("Invalid signature".equals(result)) {
	            return ResponseEntity.badRequest().body(result);
	        }
	        return ResponseEntity.ok(result);
	    } catch (Exception e) {
	        return ResponseEntity.status(500).body("Verification failed: " + e.getMessage());
	    }
	}
}
