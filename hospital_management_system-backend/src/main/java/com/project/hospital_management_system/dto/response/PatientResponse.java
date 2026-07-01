package com.project.hospital_management_system.dto.response;

import lombok.Data;

@Data
public class PatientResponse {
    private Integer patientId;
    private String patientName;
    private Integer patientAge;
    private String patientEmail;

}