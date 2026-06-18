package com.vitg.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vitg.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long>{
	Optional<Payment> findByRazorpayOrderId(String orderId);

}
