package com.project.hospital_management_system.dto.response;

public class RefreshTokenResponse {

    private String accessToken;
    private String refreshToken;
    
    //GETTERS AND SETTERS
	public String getAccessToken() {
		return accessToken;
	}
	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}
	public String getRefreshToken() {
		return refreshToken;
	}
	public void setRefreshToken(String refreshToken) {
		this.refreshToken = refreshToken;
	}

}