package com.project.hospital_management_system.dto.response;

public class SuccessResponse {

    private int statusCode;
    private String message;
    
    // GETTERS AND SETTERS
	public int getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

}