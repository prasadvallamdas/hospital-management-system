package com.project.hospital_management_system.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.hospital_management_system.entity.Payment;

public interface PaymentRepo extends JpaRepository<Payment, Integer>{

	// NEW: Find the pending payment using the Razorpay Order ID
    Optional<Payment> findByPaymentTransactionId(String transactionId);
}