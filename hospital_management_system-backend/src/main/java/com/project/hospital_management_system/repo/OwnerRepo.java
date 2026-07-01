package com.project.hospital_management_system.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.hospital_management_system.entity.Owner;
import com.project.hospital_management_system.entity.Patient;

public interface OwnerRepo extends JpaRepository<Owner, Integer>{

	// Spring Data JPA will automatically write the SQL for this!
    Optional<Patient> findByOwnerEmail(String ownerEmail);
}