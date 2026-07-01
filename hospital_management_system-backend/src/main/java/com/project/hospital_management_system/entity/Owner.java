package com.project.hospital_management_system.entity;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Owner extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int ownerId;
	private String ownerName;
	private String ownerEmail;
	private BigDecimal ownerNetWorth;
	private long ownerPhone;
	
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private String ownerPassword;
	
//	private String role = "OWNER";
	
	@OneToOne(cascade = CascadeType.ALL)
	private Hospital hospital;

	public int getOwnerId() {
		return ownerId;
	}

	public void setOwnerId(int ownerId) {
		this.ownerId = ownerId;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public String getownerEmail() {
		return ownerEmail;
	}

	public void setownerEmail(String ownerEmail) {
		this.ownerEmail = ownerEmail;
	}

	public BigDecimal getOwnerNetWorth() {
		return ownerNetWorth;
	}

	public void setOwnerNetWorth(BigDecimal ownerNetWorth) {
		this.ownerNetWorth = ownerNetWorth;
	}

	public long getOwnerPhone() {
		return ownerPhone;
	}

	public void setOwnerPhone(long ownerPhone) {
		this.ownerPhone = ownerPhone;
	}
	
	public String getOwnerPassword() {
		return ownerPassword;
	}
	
	public void setOwnerPassword(String ownerPassword) {
		this.ownerPassword = ownerPassword;
	}
	
//	public String getRole() {
//		return role;
//	}
//	
//	public void setRole(String role) {
//		this.role = role;
//	}
	
	public Hospital getHospital() {
		return hospital;
	}

	public void setHospital(Hospital hospital) {
		this.hospital = hospital;
	}
}