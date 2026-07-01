package com.project.hospital_management_system.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.project.hospital_management_system.repo.AppointmentRepo;
import com.project.hospital_management_system.repo.DoctorRepo;
import com.project.hospital_management_system.repo.PatientRepo;
import com.project.hospital_management_system.repo.PrescriptionRepo;
import com.project.hospital_management_system.dto.response.AppointmentResponse;
import com.project.hospital_management_system.dto.response.PrescriptionResponse;
import com.project.hospital_management_system.entity.Appointment;
import com.project.hospital_management_system.entity.Doctor;
import com.project.hospital_management_system.entity.Patient;
import com.project.hospital_management_system.entity.Prescription;
import com.project.hospital_management_system.exception.AppointmentIdNotFound;
import com.project.hospital_management_system.exception.DoctorIdNotFound;
import com.project.hospital_management_system.util.ResponseStructure;

@Service
public class DoctorService {

    @Autowired 
    private DoctorRepo doctorRepo;
    
    @Autowired
    private PatientRepo patientRepo;
    
    @Autowired
    AppointmentRepo appointmentRepo;
    
    @Autowired
    PrescriptionRepo prescriptionRepo;

    //FETCH DOCTOR METRICS
    public ResponseEntity<ResponseStructure<Map<String, Object>>> fetchDoctorDashboardMetrics(int doctorId) {
        Doctor doctor = doctorRepo.findById(doctorId).orElseThrow(() -> new DoctorIdNotFound());

        Map<String, Object> metrics = new HashMap<>();
        metrics.put("doctorId", doctor.getDoctorId());
        metrics.put("doctorName", doctor.getDoctorName());
        metrics.put("isAvailable", doctor.isAvailable());
        metrics.put("specialization", doctor.getDoctorSpecialization());
        
        // Note: Patient allocation metrics removed temporarily. 
        // These will be calculated via the Appointment Repo in the future.

        return new ResponseEntity<>(
                new ResponseStructure<Map<String, Object>>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Doctor clinical workload summary compiled.")
                    .setData(metrics), 
                HttpStatus.OK);
    }
    
    // SAVE DOCTOR
    public ResponseEntity<ResponseStructure<Doctor>> saveDoctor(Doctor doctor) {
        return new ResponseEntity<>(
                new ResponseStructure<Doctor>()
                    .setStatusCode(HttpStatus.CREATED.value())
                    .setMessage("Successfully Doctor created")
                    .setData(doctorRepo.save(doctor)), 
                HttpStatus.CREATED);
    }
    
    // FETCH DOCTOR
    public ResponseEntity<ResponseStructure<Doctor>> fetchDoctorById(int doctorId) {
        return new ResponseEntity<>(
                new ResponseStructure<Doctor>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully Doctor fetched")
                    .setData(doctorRepo.findById(doctorId).orElseThrow(() -> new DoctorIdNotFound())), 
                HttpStatus.OK);
    }
    
    // DELETE DOCTOR
    public ResponseEntity<ResponseStructure<Doctor>> deleteDoctorById(int doctorId) {
        Doctor doctor = doctorRepo.findById(doctorId).orElseThrow(() -> new DoctorIdNotFound());
        
        doctorRepo.delete(doctor);
        
        return new ResponseEntity<>(
                new ResponseStructure<Doctor>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully Doctor deleted")
                    .setData(doctor), 
                HttpStatus.OK);
    }
    
    // UPDATE DOCTOR
    public ResponseEntity<ResponseStructure<Doctor>> updateDoctorById(int oldDoctorId, Doctor newDoctor) {
        Doctor existingDoctor = doctorRepo.findById(oldDoctorId).orElseThrow(() -> new DoctorIdNotFound());
        
        existingDoctor.setDoctorName(newDoctor.getDoctorName());
        existingDoctor.setDoctorPhone(newDoctor.getDoctorPhone());
        existingDoctor.setDoctorEmail(newDoctor.getDoctorEmail());
        existingDoctor.setDoctorGender(newDoctor.getDoctorGender());
        existingDoctor.setDoctorSpecilization(newDoctor.getDoctorSpecialization());
        existingDoctor.setAvailable(newDoctor.isAvailable());
        
        return new ResponseEntity<>(
                new ResponseStructure<Doctor>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully Doctor updated")
                    .setData(doctorRepo.save(existingDoctor)), 
                HttpStatus.OK);
    }
    
    // addExistingDoctorToExistingPatient
    @Transactional
    public ResponseEntity<ResponseStructure<Doctor>> addExistingDoctorToExistingPatient(int doctorId, int patientId) {
        Doctor doctor = doctorRepo.findById(doctorId).orElseThrow(() -> new DoctorIdNotFound());
        Patient patient = patientRepo.findById(patientId).orElseThrow(() -> new RuntimeException("Patient not found"));
        
        doctor.getPatients().add(patient);
        
        return new ResponseEntity<>(
                new ResponseStructure<Doctor>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully mapped existing Patient to Doctor")
                    .setData(doctorRepo.save(doctor)), 
                HttpStatus.OK);
    }

    // addNewPatientToExistingDoctor
    @Transactional
    public ResponseEntity<ResponseStructure<Doctor>> addNewPatientToExistingDoctor(int doctorId, Patient newPatient) {
        Doctor doctor = doctorRepo.findById(doctorId).orElseThrow(() -> new DoctorIdNotFound());
        
        doctor.getPatients().add(newPatient);
        
        return new ResponseEntity<>(
                new ResponseStructure<Doctor>()
                    .setStatusCode(HttpStatus.CREATED.value())
                    .setMessage("Successfully created and mapped new Patient to Doctor")
                    .setData(doctorRepo.save(doctor)), 
                HttpStatus.CREATED);
    }
    
    // Fetch all appointments for a doctor (regardless of status)
    public ResponseEntity<ResponseStructure<List<AppointmentResponse>>> getAllAppointments(Integer doctorId) {
        List<Appointment> allAppts = appointmentRepo.findByDoctorDoctorId(doctorId);
        
        // Map to DTO (Reuse your mapping logic!)
        List<AppointmentResponse> responseList = allAppts.stream()
            .map(this::mapToAppointmentResponse) 
            .collect(Collectors.toList());

        ResponseStructure<List<AppointmentResponse>> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("All appointments retrieved.");
        structure.setData(responseList);
        return new ResponseEntity<>(structure, HttpStatus.OK);
    }
    
    // MAP TO APPOINTMENT SERVICE
    private AppointmentResponse mapToAppointmentResponse(Appointment appointment) {

        AppointmentResponse response = new AppointmentResponse();

        response.setAppointmentId(appointment.getAppointmentId());

        if (appointment.getStatus() != null)
            response.setAppointmentStatus(appointment.getStatus().name());

        response.setRejectionReason(appointment.getRejectionReason());

        if (appointment.getPatient() != null)
            response.setPatientName(appointment.getPatient().getPatientName());

        if (appointment.getDoctor() != null)
            response.setDoctorName(appointment.getDoctor().getDoctorName());

        return response;
    }
    
    // ADD PRESCRIPTION
    public ResponseEntity<ResponseStructure<PrescriptionResponse>> addPrescription(
            Integer appointmentId,
            Prescription prescription) {

        Appointment appointment = appointmentRepo.findById(appointmentId)
                .orElseThrow(() -> new AppointmentIdNotFound());

        // Link Prescription with Appointment
        prescription.setAppointment(appointment);

        Prescription savedPrescription = prescriptionRepo.save(prescription);

        // Link Appointment with Prescription (optional but recommended)
        appointment.setPrescription(savedPrescription);
        appointmentRepo.save(appointment);

        // Prepare Response DTO
        PrescriptionResponse response = new PrescriptionResponse();
        
        response.setPrescriptionId(savedPrescription.getPrescriptionId());
        response.setPrescriptionName(savedPrescription.getPrescriptionName());
        response.setPrescriptionType(savedPrescription.getPrescriptionType());
        response.setPrescriptionUsage(savedPrescription.getPrescriptionUsage());

        ResponseStructure<PrescriptionResponse> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.CREATED.value());
        structure.setMessage("Prescription issued successfully");
        structure.setData(response);

        return new ResponseEntity<>(structure, HttpStatus.CREATED);
    }
    
    // FETCHALL DOCTORS
    public List<Doctor> fetchAllDoctor() {
        return doctorRepo.findAll(); 
    }
}