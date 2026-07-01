package com.project.hospital_management_system.exception;

public class PaymentIdNotFound extends RuntimeException {
	
	// Default Constructor
    public PaymentIdNotFound() {
        super("Payment ID not found in the database.");
    }
    
    // The parameterized constructor (THIS FIXES YOUR ERROR!)
    public PaymentIdNotFound(String message) {
        super(message);
    }
}