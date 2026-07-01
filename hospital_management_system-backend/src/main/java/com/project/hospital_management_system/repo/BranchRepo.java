package com.project.hospital_management_system.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.hospital_management_system.entity.Branch;

public interface BranchRepo extends JpaRepository<Branch, Integer>{

}