package com.project.hospital_management_system.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.project.hospital_management_system.enums.PatientStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;

@Entity
public class Patient extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int patientId;
	private String patientName;
	private int patientAge;
	private String patientHealthIssue;
	private long patientPhone;
	private String patientEmail;
	@JsonIgnore
	private String patientPassword;
	private String patientGender;
	
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private String assignedRoomDetails;
	
	@Enumerated(EnumType.STRING)
	private PatientStatus status;
	
	private String notificationMessage;
	
	@OneToMany(cascade = CascadeType.ALL)
	private List<Prescription> prescription;
	
	@OneToMany(mappedBy = "patient")
	private List<Appointment> appointments;
	
	@OneToMany(cascade = CascadeType.ALL)
	private List<Payment> payments = new ArrayList<>();
	
	@ManyToOne
	private Room room;

	@PrePersist 
	public void onAccountCreation() {
		if (this.status == null) {
			this.status = PatientStatus.WAITING; // Matched to your Enum
		}
		recalculateNotification();
	}

	private void recalculateNotification() {
		if (this.status == null) return;

		switch (this.status) {
			case WAITING:
				this.notificationMessage = "Welcome! Thank you for your registration. Head to the Dashboard to book a slot.";
				break;

			case UNDER_OBSERVATION:
				this.notificationMessage = "Vitals are currently being monitored by triage nursing staff.";
				break;

			case ADMITTED:
				this.notificationMessage = "Clinical Alert: You have been admitted. Allocated Ward: " + this.assignedRoomDetails;
				break;

			case DISCHARGED:
				this.notificationMessage = "Medical discharge signed off. Please clear final ledger balance at the desk.";
				break;
		}
	}

	public int getPatientId() {
		return patientId;
	}

	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public int getPatientAge() {
		return patientAge;
	}

	public void setPatientAge(int patientAge) {
		this.patientAge = patientAge;
	}

	public String getPatientHealthIssue() {
		return patientHealthIssue;
	}

	public void setPatientHealthIssue(String patientHealthIssue) {
		this.patientHealthIssue = patientHealthIssue;
	}

	public long getPatientPhone() {
		return patientPhone;
	}

	public void setPatientPhone(long patientPhone) {
		this.patientPhone = patientPhone;
	}

	public String getPatientEmail() {
		return patientEmail;
	}

	public void setPatientEmail(String patientEmail) {
		this.patientEmail = patientEmail;
	}

	public String getPatientPassword() {
		return patientPassword;
	}

	public void setPatientPassword(String patientPassword) {
		this.patientPassword = patientPassword;
	}

	public String getPatientGender() {
		return patientGender;
	}

	public void setPatientGender(String patientGender) {
		this.patientGender = patientGender;
	}

	public String getAssignedRoomDetails() {
		return assignedRoomDetails;
	}

	public void setAssignedRoomDetails(String assignedRoomDetails) {
		this.assignedRoomDetails = assignedRoomDetails;
	}

	public PatientStatus getStatus() {
		return status;
	}

	public void setStatus(PatientStatus status) {
		this.status = status;
	}

	public String getNotificationMessage() {
		return notificationMessage;
	}

	public void setNotificationMessage(String notificationMessage) {
		this.notificationMessage = notificationMessage;
	}

	public List<Prescription> getPrescription() {
		return prescription;
	}

	public void setPrescription(List<Prescription> prescription) {
		this.prescription = prescription;
	}

	public List<Appointment> getAppointments() {
		return appointments;
	}

	public void setAppointments(List<Appointment> appointments) {
		this.appointments = appointments;
	}

	public List<Payment> getPayments() {
		return payments;
	}

	public void setPayments(List<Payment> payments) {
		this.payments = payments;
	}

	public Room getRoom() {
		return room;
	}

	public void setRoom(Room room) {
		this.room = room;
	}
	
}