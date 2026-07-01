package com.project.hospital_management_system.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.hospital_management_system.entity.Prescription;

public interface PrescriptionRepo extends JpaRepository<Prescription, Integer>{

}