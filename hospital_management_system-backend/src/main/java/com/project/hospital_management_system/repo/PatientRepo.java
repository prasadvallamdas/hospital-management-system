package com.project.hospital_management_system.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.hospital_management_system.entity.Patient;

// It MUST be <Patient, Integer>, not <Patient, String> or <Patient, Long>
public interface PatientRepo extends JpaRepository<Patient, Integer> {
	
	// Spring Data JPA will automatically write the SQL for this!
    Optional<Patient> findByPatientEmail(String patientEmail);
}