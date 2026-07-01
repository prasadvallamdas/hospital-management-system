package com.project.hospital_management_system.dto.response;

public class PrescriptionResponse {
    
    private int prescriptionId;
    private String prescriptionName;
    private String prescriptionType;
    private String prescriptionUsage;

    // Getters and Setters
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

	public String getPrescriptionUsage() {
		return prescriptionUsage;
	}

	public void setPrescriptionUsage(String prescriptionUsage) {
		this.prescriptionUsage = prescriptionUsage;
	}

}