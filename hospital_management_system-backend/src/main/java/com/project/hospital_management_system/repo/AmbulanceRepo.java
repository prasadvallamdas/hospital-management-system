package com.project.hospital_management_system.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.hospital_management_system.entity.Ambulance;

public interface AmbulanceRepo extends JpaRepository<Ambulance, Integer>{

}