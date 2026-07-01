package com.project.hospital_management_system.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Prescription extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int prescriptionId;
	private String prescriptionName;
	private String prescriptionType;
	private LocalDate prescriptionDate;
	private String prescriptionUsage;
	private double medicinePrice = 0.0;
	
	@OneToOne
	@JoinColumn(name = "appointment_id")
	Appointment appointment;
	
	public int getPrescriptionId() {
		return prescriptionId;
	}
	
	public void setPrescriptionId(int prescriptionId) {
		this.prescriptionId = prescriptionId;
	}
	
	public String getPrescriptionName() {
		return prescriptionName;
	}
	
	public void setPrescriptionName(String prescriptionName) {
		this.prescriptionName = prescriptionName;
	}
	
	public String getPrescriptionType() {
		return prescriptionType;
	}
	
	public void setPrescriptionType(String prescriptionType) {
		this.prescriptionType = prescriptionType;
	}
	
	public LocalDate getPrescriptionDate() {
		return prescriptionDate;
	}
	
	public void setPrescriptionDate(LocalDate prescriptionDate) {
		this.prescriptionDate = prescriptionDate;
	}
	
	public String getPrescriptionUsage() {
		return prescriptionUsage;
	}
	
	public void setPrescriptionUsage(String prescriptionUsage) {
		this.prescriptionUsage = prescriptionUsage;
	}
	
	public double getMedicinePrice() {
		return medicinePrice;
	}
	
	public void setMedicinePrice(double medicinePrice) {
		this.medicinePrice = medicinePrice;
	}

	public Appointment getAppointment() {
		return appointment;
	}

	public void setAppointment(Appointment appointment) {
		this.appointment = appointment;
	}
	
}