package com.project.hospital_management_system.repo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.hospital_management_system.entity.Appointment;
import com.project.hospital_management_system.entity.Doctor;
import com.project.hospital_management_system.enums.AppointmentStatus;

public interface AppointmentRepo extends JpaRepository<Appointment, Integer> {
    // Spring Boot writes all the SQL in the background!
	List<Appointment> findByDoctorDoctorId(int doctorId);
	
	// NEW: Checks if the doctor already has an appointment at this exact time with specific statuses
    boolean existsByDoctorAndAppointmentDateTimeAndStatusIn(Doctor doctor, LocalDateTime appointmentDateTime, List<AppointmentStatus> statuses);

    // NEW: Finds appointments of a certain status that were scheduled BEFORE a specific time
    List<Appointment> findByStatusAndAppointmentDateTimeBefore(AppointmentStatus status, LocalDateTime cutoffTime);
}