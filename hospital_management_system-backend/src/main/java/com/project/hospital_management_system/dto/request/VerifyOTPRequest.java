package com.project.hospital_management_system.dto.request;

public class VerifyOTPRequest {

    private String email;
    private String otp;
    
    // GETTERS AND SETTERS
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getOtp() {
		return otp;
	}
	public void setOtp(String otp) {
		this.otp = otp;
	}

}