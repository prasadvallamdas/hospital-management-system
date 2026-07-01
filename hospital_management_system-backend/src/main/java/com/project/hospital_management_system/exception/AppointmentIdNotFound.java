package com.project.hospital_management_system.exception;

public class AppointmentIdNotFound extends RuntimeException {
    
	// Default Constructor
    public AppointmentIdNotFound() {
        super("Appointment ID not found in the database.");
    }
    
    // The parameterized constructor (THIS FIXES YOUR ERROR!)
    public AppointmentIdNotFound(String message) {
        super(message);
    }
}