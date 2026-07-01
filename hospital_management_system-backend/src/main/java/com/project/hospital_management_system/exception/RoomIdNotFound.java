package com.project.hospital_management_system.exception;

public class RoomIdNotFound extends RuntimeException {
	
	// Default Constructor
    public RoomIdNotFound() {
        super("Room ID not found in the database.");
    }
    
    // The parameterized constructor (THIS FIXES YOUR ERROR!)
    public RoomIdNotFound(String message) {
        super(message);
    }
}