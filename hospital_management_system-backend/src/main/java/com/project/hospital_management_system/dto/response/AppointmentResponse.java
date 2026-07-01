package com.project.hospital_management_system.dto.response;

public class AppointmentResponse {

    // These fields MUST be inside the class { } brackets
    private Integer appointmentId;
    private String appointmentStatus;
    private String rejectionReason;
    private String patientName;
    private String doctorName;
    
    // NEW EMR FIELDS (Matching your entity exactly):
    private String prescriptionName;
    private String prescriptionType;
    private String prescriptionUsage;
    private Double medicinePrice;
    private String prescriptionDate; // Converted to String for clean JSON formatting
    
    // Getters and Setters
    public Integer getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(Integer appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getAppointmentStatus() {
        return appointmentStatus;
    }

    public void setAppointmentStatus(String appointmentStatus) {
        this.appointmentStatus = appointmentStatus;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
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

	public String getPrescriptionUsage() {
		return prescriptionUsage;
	}

	public void setPrescriptionUsage(String prescriptionUsage) {
		this.prescriptionUsage = prescriptionUsage;
	}

	public Double getMedicinePrice() {
		return medicinePrice;
	}

	public void setMedicinePrice(Double medicinePrice) {
		this.medicinePrice = medicinePrice;
	}

	public String getPrescriptionDate() {
		return prescriptionDate;
	}

	public void setPrescriptionDate(String prescriptionDate) {
		this.prescriptionDate = prescriptionDate;
	}
}