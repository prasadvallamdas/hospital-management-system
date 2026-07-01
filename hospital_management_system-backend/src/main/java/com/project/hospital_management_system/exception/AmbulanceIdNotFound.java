package com.project.hospital_management_system.exception;

public class AmbulanceIdNotFound extends RuntimeException {
	
	// Default Constructor
    public AmbulanceIdNotFound() {
        super("Ambulance ID not found in the database.");
    }
    
    // The parameterized constructor (THIS FIXES YOUR ERROR!)
    public AmbulanceIdNotFound(String message) {
        super(message);
    }
}