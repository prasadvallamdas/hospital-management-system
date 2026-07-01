package com.project.hospital_management_system.exception;

public class PrescriptionIdNotFound extends RuntimeException {
	
	// Default Constructor
    public PrescriptionIdNotFound() {
        super("Prescription ID not found in the database.");
    }
    
    // The parameterized constructor (THIS FIXES YOUR ERROR!)
    public PrescriptionIdNotFound(String message) {
        super(message);
    }
}