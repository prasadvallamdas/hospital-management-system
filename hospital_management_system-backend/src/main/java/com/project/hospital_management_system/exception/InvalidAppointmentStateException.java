package com.project.hospital_management_system.exception;

public class InvalidAppointmentStateException extends RuntimeException {
    
    private String message;

    public InvalidAppointmentStateException(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}