package com.project.hospital_management_system.exception;

public class HospitalIdNotFound extends RuntimeException {
	
	// Default Constructor
    public HospitalIdNotFound() {
        super("Hospital ID not found in the database.");
    }
    
    // The parameterized constructor (THIS FIXES YOUR ERROR!)
    public HospitalIdNotFound(String message) {
        super(message);
    }
}