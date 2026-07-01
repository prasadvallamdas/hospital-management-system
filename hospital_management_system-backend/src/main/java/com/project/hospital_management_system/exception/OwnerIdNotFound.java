package com.project.hospital_management_system.exception;

public class OwnerIdNotFound extends RuntimeException {
    
    // Default constructor
    public OwnerIdNotFound() {
        super("Owner ID not found in the database.");
    }
    
    // The parameterized constructor (THIS FIXES YOUR ERROR!)
    public OwnerIdNotFound(String message) {
        super(message);
    }
}