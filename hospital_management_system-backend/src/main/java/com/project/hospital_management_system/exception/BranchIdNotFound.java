package com.project.hospital_management_system.exception;

public class BranchIdNotFound extends RuntimeException {
	
	// Default Constructor
    public BranchIdNotFound() {
        super("Branch ID not found in the database.");
    }
    
    // The parameterized constructor (THIS FIXES YOUR ERROR!)
    public BranchIdNotFound(String message) {
        super(message);
    }
}