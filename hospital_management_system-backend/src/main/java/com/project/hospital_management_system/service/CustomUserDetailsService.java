package com.project.hospital_management_system.service;

import java.util.Collections;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.project.hospital_management_system.entity.Patient;
import com.project.hospital_management_system.repo.PatientRepo;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private PatientRepo patientRepo;

    @Override
    public UserDetails loadUserByUsername(String patientEmail) throws UsernameNotFoundException {
        // 1. Find the patient by email
        Patient patient = patientRepo.findByPatientEmail(patientEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with patientEmail: " + patientEmail));

        // 2. Convert your Patient entity into a Spring Security "User" object
        // We also assign them the "ROLE_PATIENT" badge here so your SecurityConfig allows them access
        return new org.springframework.security.core.userdetails.User(
                patient.getPatientEmail(),
                patient.getPatientPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_PATIENT"))
        );
    }
}