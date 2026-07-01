package com.project.hospital_management_system.exception;

public class DoctorIdNotFound extends RuntimeException {
	
	// Default Constructor
    public DoctorIdNotFound() {
        super("Doctor ID not found in the database.");
    }
    
    // The parameterized constructor (THIS FIXES YOUR ERROR!)
    public DoctorIdNotFound(String message) {
        super(message);
    }
}