package com.project.hospital_management_system.exception;

public class AddressIdNotFound extends RuntimeException {
	
	//Default Constructor
    public AddressIdNotFound() {
        super("Address ID not found in the database.");
    }
    
    //The parameterized constructor (THIS FIXES YOUR ERROR!)
    public AddressIdNotFound(String message) {
        super(message);
    }
}