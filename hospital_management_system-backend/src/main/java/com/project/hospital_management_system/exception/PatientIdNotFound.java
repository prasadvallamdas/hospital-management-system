package com.project.hospital_management_system.exception;

public class PatientIdNotFound extends RuntimeException {
    
	// Default Constructor
	public PatientIdNotFound() {
        super("Patient ID not found in the database.");
    }
	
	// The parameterized constructor (THIS FIXES YOUR ERROR!)
    public PatientIdNotFound(String message) {
        super(message);
    }
}