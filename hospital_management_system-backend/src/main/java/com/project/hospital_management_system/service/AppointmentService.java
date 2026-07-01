package com.project.hospital_management_system.service;

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.project.hospital_management_system.dto.response.AppointmentResponse;
import com.project.hospital_management_system.repo.AppointmentRepo;
import com.project.hospital_management_system.repo.DoctorRepo;
import com.project.hospital_management_system.repo.PatientRepo;
import com.project.hospital_management_system.entity.Appointment;
import com.project.hospital_management_system.entity.Doctor;
import com.project.hospital_management_system.entity.Patient;
import com.project.hospital_management_system.enums.AppointmentStatus;
import com.project.hospital_management_system.exception.AppointmentClashException;
import com.project.hospital_management_system.exception.AppointmentIdNotFound;
import com.project.hospital_management_system.exception.DoctorIdNotFound;
import com.project.hospital_management_system.exception.PatientIdNotFound;
import com.project.hospital_management_system.util.ResponseStructure;

@Service
public class AppointmentService {

    @Autowired 
    private AppointmentRepo appointmentRepo;
    
    @Autowired 
    private PatientRepo patientRepo;
    
    @Autowired 
    private DoctorRepo doctorRepo;

    // OLD METHOD
    // SCHEDULE OR SAVE APPOINTMENT
//    @Transactional
//    public ResponseEntity<ResponseStructure<Appointment>> scheduleAppointment(int patientId, int doctorId, Appointment newAppointment) {
//        Patient patient = patientRepo.findById(patientId).orElseThrow(() -> new PatientIdNotFound());
//        Doctor doctor = doctorRepo.findById(doctorId).orElseThrow(() -> new DoctorIdNotFound());
//
//        // Setting the default status if none is provided
//        if(newAppointment.getStatus() == null) {
//            newAppointment.setStatus(AppointmentStatus.APPROVED);
//        }
//
//        // Linking the entities together
//        newAppointment.setPatient(patient);
//        newAppointment.setDoctor(doctor);
//        
//        // Saving the appointment (which now holds the foreign keys to Patient and Doctor)
//        Appointment savedAppointment = appointmentRepo.save(newAppointment);
//
//        return new ResponseEntity<>(
//                new ResponseStructure<Appointment>()
//                        .setStatusCode(HttpStatus.CREATED.value())
//                        .setMessage("Successfully scheduled and linked Appointment")
//                        .setData(savedAppointment), 
//                HttpStatus.CREATED);
//    }
    
    
    
    // REFINED METHOD WITH AUTO CANCELLATION
    // SCHEDULE OR SAVE APPOINTMENT (Upgraded with Clash Detection)
//    @Transactional
//    public ResponseEntity<ResponseStructure<Appointment>> scheduleAppointment(int patientId, int doctorId, Appointment newAppointment) {
//        Patient patient = patientRepo.findById(patientId).orElseThrow(() -> new PatientIdNotFound());
//        Doctor doctor = doctorRepo.findById(doctorId).orElseThrow(() -> new DoctorIdNotFound());
//
//        // --- NEW BUSINESS LOGIC: CLASH DETECTION ---
//        // We only check for clashes if the new appointment has a date/time set
//        if (newAppointment.getAppointmentDateTime() != null) {
//            List<AppointmentStatus> blockingStatuses = Arrays.asList(AppointmentStatus.APPROVED, AppointmentStatus.IN_PROGRESS);
//            
//            boolean isClashing = appointmentRepo.existsByDoctorAndAppointmentDateTimeAndStatusIn(
//                    doctor, 
//                    newAppointment.getAppointmentDateTime(), 
//                    blockingStatuses
//            );
//
//            if (isClashing) {
//                // In a fully polished app, you would throw a custom AppointmentClashException here
//                throw new RuntimeException("Doctor is already booked for an approved appointment at this exact time.");
//            }
//        }
//        // ------------------------------------------
//
//        // Since it's a direct booking, it should start as REQUESTED, not APPROVED
//        if(newAppointment.getStatus() == null) {
//            newAppointment.setStatus(AppointmentStatus.REQUESTED);
//        }
//
//        newAppointment.setPatient(patient);
//        newAppointment.setDoctor(doctor);
//        
//        Appointment savedAppointment = appointmentRepo.save(newAppointment);
//
//        return new ResponseEntity<>(
//                new ResponseStructure<Appointment>()
//                        .setStatusCode(HttpStatus.CREATED.value())
//                        .setMessage("Successfully requested Appointment. Awaiting Doctor approval.")
//                        .setData(savedAppointment), 
//                HttpStatus.CREATED);
//    }
//    
//    // AUTO-CANCELLATION ---
//    // Runs automatically every hour (3,600,000 milliseconds) in the background
//    @Scheduled(fixedDelay = 3600000) 
//    @Transactional
//    public void autoCancelExpiredRequests() {
//        // Calculate the exact time 48 hours ago
//        LocalDateTime cutoffTime = LocalDateTime.now().minusHours(48);
//        
//        // Find all REQUESTED appointments that are older than 48 hours
//        List<Appointment> expiredRequests = appointmentRepo.findByStatusAndAppointmentDateTimeBefore(
//                AppointmentStatus.REQUESTED, 
//                cutoffTime
//        );
//        
//        // Update their status and provide a system reason
//        for (Appointment appt : expiredRequests) {
//            appt.setStatus(AppointmentStatus.CANCELLED);
//            appt.setRejectionReason("System Auto-Cancel: Doctor did not approve within 48 hours.");
//        }
//        
//        // Save the batch update to the database
//        if (!expiredRequests.isEmpty()) {
//            appointmentRepo.saveAll(expiredRequests);
//            System.out.println("Auto-cancelled " + expiredRequests.size() + " expired appointment requests.");
//        }
//    }
    
    
    
    // ADDED APPLICATION CLASH EXCEPTION
    // SCHEDULE OR SAVE APPOINTMENT (Final Version with DTO mapping)
    @Transactional
    public ResponseEntity<ResponseStructure<AppointmentResponse>> scheduleAppointment(int patientId, int doctorId, Appointment newAppointment) { // <-- 1. Change return type here
        Patient patient = patientRepo.findById(patientId).orElseThrow(() -> new PatientIdNotFound());
        Doctor doctor = doctorRepo.findById(doctorId).orElseThrow(() -> new DoctorIdNotFound());

        // (Keep the clash detection logic here...)
        if (newAppointment.getAppointmentDateTime() != null) {
            List<AppointmentStatus> blockingStatuses = Arrays.asList(AppointmentStatus.APPROVED, AppointmentStatus.IN_PROGRESS);
            boolean isClashing = appointmentRepo.existsByDoctorAndAppointmentDateTimeAndStatusIn(
                    doctor, newAppointment.getAppointmentDateTime(), blockingStatuses);

            if (isClashing) {
                // <-- 2. Change this line to use our new custom exception (created below)
                throw new AppointmentClashException("Doctor is already booked for an approved appointment at this exact time."); 
            }
        }

        if(newAppointment.getStatus() == null) {
            newAppointment.setStatus(AppointmentStatus.REQUESTED);
        }

        newAppointment.setPatient(patient);
        newAppointment.setDoctor(doctor);
        Appointment savedAppointment = appointmentRepo.save(newAppointment);

        // <-- 3. Update the return block to use the DTO mapper
        return new ResponseEntity<>(
                new ResponseStructure<AppointmentResponse>()
                        .setStatusCode(HttpStatus.CREATED.value())
                        .setMessage("Successfully requested Appointment. Awaiting Doctor approval.")
                        .setData(mapToAppointmentResponse(savedAppointment)), // <-- Map it here!
                HttpStatus.CREATED);
    }
    
    // FETCH APPOINTMENT
    public ResponseEntity<ResponseStructure<Appointment>> fetchAppointmentById(int appointmentId) {
        Appointment appointment = appointmentRepo.findById(appointmentId).orElseThrow(() -> new AppointmentIdNotFound());
        return new ResponseEntity<>(
                new ResponseStructure<Appointment>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Successfully fetched Appointment")
                        .setData(appointment), 
                HttpStatus.OK);
    }
    
    // DELETE APPOINTMENT
    public ResponseEntity<ResponseStructure<Appointment>> deleteAppointmentById(int appointmentId) {
        Appointment appointment = appointmentRepo.findById(appointmentId).orElseThrow(() -> new AppointmentIdNotFound());
        appointmentRepo.delete(appointment);
        return new ResponseEntity<>(
                new ResponseStructure<Appointment>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Successfully deleted Appointment")
                        .setData(appointment), 
                HttpStatus.OK);
    }

    // UPDATE APPOINTMENT
    public ResponseEntity<ResponseStructure<AppointmentResponse>> updateAppointment(int appointmentId,
           AppointmentStatus newStatus) {

        Appointment appointment = appointmentRepo.findById(appointmentId)
                .orElseThrow(() -> new AppointmentIdNotFound());

        appointment.setStatus(newStatus);

        Appointment updatedAppointment = appointmentRepo.save(appointment);

        return new ResponseEntity<>(
                new ResponseStructure<AppointmentResponse>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Appointment status updated successfully")
                        .setData(mapToAppointmentResponse(updatedAppointment)),
                HttpStatus.OK);
    }
    
    // MAP TO APPOINTMENT SERVICE
//    private AppointmentResponse mapToAppointmentResponse(Appointment appointment) {
//
//        AppointmentResponse response = new AppointmentResponse();
//
//        response.setAppointmentId(appointment.getAppointmentId());
//        response.setRejectionReason(appointment.getRejectionReason());
//
//        if (appointment.getStatus() != null) {
//            response.setAppointmentStatus(appointment.getStatus().name());
//        }
//
//        if (appointment.getPatient() != null) {
//            response.setPatientName(appointment.getPatient().getPatientName());
//        }
//
//        if (appointment.getDoctor() != null) {
//            response.setDoctorName(appointment.getDoctor().getDoctorName());
//        }
//        
//        return response;
//    }
    
    // MAP TO APPOINTMENT SERVICE
    private AppointmentResponse mapToAppointmentResponse(Appointment appointment) {

        AppointmentResponse response = new AppointmentResponse();

        response.setAppointmentId(appointment.getAppointmentId());
        response.setRejectionReason(appointment.getRejectionReason());

        if (appointment.getStatus() != null) {
            response.setAppointmentStatus(appointment.getStatus().name());
        }

        if (appointment.getPatient() != null) {
            response.setPatientName(appointment.getPatient().getPatientName());
        }

        if (appointment.getDoctor() != null) {
            response.setDoctorName(appointment.getDoctor().getDoctorName());
        }
        
        // --- NEW EMR CODE: Map Prescription Data if it exists ---
        if (appointment.getPrescription() != null) {
            response.setPrescriptionName(appointment.getPrescription().getPrescriptionName());
            response.setPrescriptionType(appointment.getPrescription().getPrescriptionType());
            response.setPrescriptionUsage(appointment.getPrescription().getPrescriptionUsage());
            response.setMedicinePrice(appointment.getPrescription().getMedicinePrice());
            
            if (appointment.getPrescription().getPrescriptionDate() != null) {
                response.setPrescriptionDate(appointment.getPrescription().getPrescriptionDate().toString());
            }
        }
        return response;
    }

    // FETCHALL APPOINTMENTS
    public List<Appointment> fetchAllAppointments() {
        return appointmentRepo.findAll();
    }

}