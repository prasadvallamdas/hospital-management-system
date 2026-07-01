package com.project.hospital_management_system.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Pattern;

@Entity
public class Address extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int addressId;
	private String addressPlotNumber;
	
	@Pattern(regexp = "^[1-9][0-9]{5}$", message = "Invalid Indian Pincode format")
    private int addressPincode;
	private String addressLandmark;
	private String addressCity;
	private String addressState;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
	public int getAddressId() {
		return addressId;
	}
	
	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}
	
	public String getAddressPlotNumber() {
		return addressPlotNumber;
	}
	
	public void setAddressPlotNumber(String addressPlotNumber) {
		this.addressPlotNumber = addressPlotNumber;
	}
	
	public int getAddressPincode() {
		return addressPincode;
	}
	
	public void setAddressPincode(int addressPincode) {
		this.addressPincode = addressPincode;
	}
	
	public String getAddressLandmark() {
		return addressLandmark;
	}
	
	public void setAddressLandmark(String addressLandmark) {
		this.addressLandmark = addressLandmark;
	}
	
	public String getAddressCity() {
		return addressCity;
	}
	
	public void setAddressCity(String addressCity) {
		this.addressCity = addressCity;
	}
	
	public String getAddressState() {
		return addressState;
	}
	
	public void setAddressState(String addressState) {
		this.addressState = addressState;
	}
	
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
}