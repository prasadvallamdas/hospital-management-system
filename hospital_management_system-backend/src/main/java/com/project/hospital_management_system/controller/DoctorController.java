package com.project.hospital_management_system.controller;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.project.hospital_management_system.dto.response.AppointmentResponse;
import com.project.hospital_management_system.dto.response.PrescriptionResponse;
import com.project.hospital_management_system.entity.Doctor;
import com.project.hospital_management_system.entity.Patient;
import com.project.hospital_management_system.entity.Prescription;
import com.project.hospital_management_system.service.DoctorService;
import com.project.hospital_management_system.util.ResponseStructure;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/v1/doctors")
@CrossOrigin(origins = "http://localhost:3000")
@SecurityRequirement(name = "bearerAuth")
public class DoctorController {

    @Autowired 
    private DoctorService doctorService;
    
    // FETCH DOCTOR SCHEDULE
    @Operation(summary = "Fetch Doctor Live Schedule Metrics")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Metrics compiled successfully"),
        @ApiResponse(responseCode = "404", description = "Doctor not found") 
    })
    @GetMapping("/{doctorId}/metrics")
    public ResponseEntity<ResponseStructure<Map<String, Object>>> fetchDoctorDashboardMetrics(@PathVariable int doctorId) {
        return doctorService.fetchDoctorDashboardMetrics(doctorId);
    }
    
    // SAVE DOCTOR
    @Operation(summary = "Save Doctor")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "201", description = "Successfully doctor data saved in database"),
        @ApiResponse(responseCode = "400", description = "Error: Invalid details given, enter valid details") 
    })
    @PostMapping
    public ResponseEntity<ResponseStructure<Doctor>> saveDoctor(@RequestBody Doctor doctor) {
        return doctorService.saveDoctor(doctor);
    }
    
    // FETCH DOCTOR
    @Operation(summary = "Fetch Doctor")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Doctor fetched"), 
    		@ApiResponse(responseCode = "404", description = "Not found") })
    @GetMapping("/{doctorId}")
    public ResponseEntity<ResponseStructure<Doctor>> fetchDoctorById(@PathVariable int doctorId) {
        return doctorService.fetchDoctorById(doctorId);
    }
    
    // UPDATE DOCTOR
    @Operation(summary = "Update Doctor")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Doctor updated"), 
    		@ApiResponse(responseCode = "404", description = "Not found") })
    @PutMapping("/{doctorId}")
    public ResponseEntity<ResponseStructure<Doctor>> updateDoctorById(@PathVariable int doctorId, @RequestBody Doctor updatedDoctor) {
        return doctorService.updateDoctorById(doctorId, updatedDoctor);
    }

    // DELETE DOCTOR
    @Operation(summary = "Delete Doctor")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Doctor deleted"), 
    		@ApiResponse(responseCode = "404", description = "Not found") })
    @DeleteMapping("/{doctorId}")
    public ResponseEntity<ResponseStructure<Doctor>> deleteDoctorById(@PathVariable int doctorId) {
        return doctorService.deleteDoctorById(doctorId);
    }
    
    // addExistingDoctorToExistingPatient
    @Operation(summary = "Map Existing Doctor to Existing Patient")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Mapped successfully"), 
    		@ApiResponse(responseCode = "404", description = "Target not found") })
    @PutMapping("/{doctorId}/patients/{patientId}")    
    public ResponseEntity<ResponseStructure<Doctor>> addExistingDoctorToExistingPatient(@PathVariable int doctorId, @PathVariable int patientId) {
        return doctorService.addExistingDoctorToExistingPatient(doctorId, patientId);
    }
    
    // addNewPatientToExistingDoctor
    @Operation(summary = "Create and Map New Patient to Doctor")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "201", description = "Created and mapped") })
    @PostMapping("/{doctorId}/patients")
    public ResponseEntity<ResponseStructure<Doctor>> addNewPatientToExistingDoctor(@PathVariable int doctorId, @RequestBody Patient newPatient) {
        return doctorService.addNewPatientToExistingDoctor(doctorId, newPatient);
    }
    
    // GET ALL APPOINTMENTS
    @GetMapping("/{doctorId}/appointments/history")
    public ResponseEntity<ResponseStructure<List<AppointmentResponse>>> getAllAppointments(@PathVariable Integer doctorId) {
        return doctorService.getAllAppointments(doctorId);
    }

    // ISSUE PRESCRIPTION
    @PostMapping("/appointments/{appointmentId}/prescription")
    public ResponseEntity<ResponseStructure<PrescriptionResponse>> issuePrescription(
            @PathVariable Integer appointmentId, 
            @RequestBody Prescription prescription) {
        return doctorService.addPrescription(appointmentId, prescription);
    }
    
    // FETCHALL DOCTORS
    @Operation(summary = "Fetch All Doctors")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "List retrieved") })
    @GetMapping
    public List<Doctor> fetchAllDoctor(){
        return doctorService.fetchAllDoctor();
    }
}