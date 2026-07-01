package com.project.hospital_management_system.exception;

public class AppointmentClashException extends RuntimeException {
	
	private String message;

	public AppointmentClashException(String message) {
		this.message = message;
	}

	@Override
	public String getMessage() {
		return message;
	}
}