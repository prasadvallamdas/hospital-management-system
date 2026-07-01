package com.project.hospital_management_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import com.project.hospital_management_system.dto.response.PatientResponse;
import com.project.hospital_management_system.entity.Patient;
import com.project.hospital_management_system.entity.Prescription;
import com.project.hospital_management_system.service.PatientService;
import com.project.hospital_management_system.util.ResponseStructure;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/v1/patients")
@CrossOrigin(origins = "http://localhost:3000")
@SecurityRequirement(name = "bearerAuth") 
public class PatientController {

    @Autowired 
    private PatientService patientService;

    // SAVE PATIENT
    @Operation(summary = "Save Patient")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "201", description = "API to save Patient"), 
    		@ApiResponse(responseCode = "400", description = "Unable to save Patient in DB") })
    @PostMapping
    public ResponseEntity<ResponseStructure<PatientResponse>> savePatient(@RequestBody Patient patient) {
        return patientService.savePatient(patient);
    }
    
    // FETCH PATIENT
    @Operation(summary = "Fetch Patient Details")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Succesfully Patient from DB"), 
    		@ApiResponse(responseCode = "404", description = "Not found") })
    @GetMapping("/{patientId}")
    public ResponseEntity<ResponseStructure<Patient>> fetchPatientById(@PathVariable int patientId) {
        return patientService.fetchPatientById(patientId);
    }
    
    // UPDATE PATIENT
    @Operation(summary = "Update Patient")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Updated"), 
    		@ApiResponse(responseCode = "404", description = "Not found") })
    @PutMapping("/{patientId}")
    public ResponseEntity<ResponseStructure<Patient>> updatePatientById(@PathVariable int patientId, @RequestBody Patient updatedPatient) {
        return patientService.updatePatientById(patientId, updatedPatient);
    }

    // DELETE PATIENT
    @Operation(summary = "Delete Patient")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Deleted"), 
        @ApiResponse(responseCode = "404", description = "Not found") })
    @DeleteMapping("/{patientId}")
    public ResponseEntity<ResponseStructure<Patient>> deletePatientById(@PathVariable int patientId) {
        return patientService.deletePatientById(patientId);
    }
    
    // bookAppointmentRealTtime
    @Operation(summary = "Real-Time Appointment Allocation")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Bed Assigned"),
        @ApiResponse(responseCode = "202", description = "Ambulance Dispatched"),
        @ApiResponse(responseCode = "503", description = "System Exhausted")
    })
    @PostMapping("/{patientId}/bookappointment")
    public ResponseEntity<ResponseStructure<Patient>> bookAppointmentRealTime(
            @PathVariable int patientId, 
            @RequestParam int branchId, 
            @RequestParam int doctorId, 
            @RequestParam int targetRoomId) {
        return patientService.bookAppointmentRealTime(patientId, branchId, doctorId, targetRoomId);
    }
    
    // addExistingPaymentToPatient
    @Operation(summary = "Map Existing Payment to Patient")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Mapped"), 
    		@ApiResponse(responseCode = "404", description = "Target not found") })
    @PutMapping("/{patientId}/payments/{paymentId}")
    public ResponseEntity<ResponseStructure<Patient>> addExistingPatientToExistingPayment(@PathVariable int patientId, @PathVariable int paymentId) {
        return patientService.addExistingPatientToExistingPayment(patientId, paymentId);
    }
    
    // addExistingPrescriptionToPatient
    @Operation(summary = "Map Existing Prescription to Patient")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Mapped"), 
    		@ApiResponse(responseCode = "404", description = "Target not found") })
    @PutMapping("/{patientId}/prescriptions/{prescriptionId}")
    public ResponseEntity<ResponseStructure<Patient>> addExistingPatientToExistingPrescription(@PathVariable int patientId, @PathVariable int prescriptionId) {
        return patientService.addExistingPatientToExistingPrescription(patientId, prescriptionId);
    }
    
    // addNewPrescriptionToExistingPatient
    @Operation(summary = "Create and map new Prescription to Patient")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "201", description = "Created and mapped"),
    		@ApiResponse(responseCode = "401", description = "Unauthorized") })
    @PostMapping("/{patientId}/prescriptions") 
    public ResponseEntity<ResponseStructure<Patient>> addNewPrescriptionToExistingPatient(@PathVariable int patientId, @RequestBody Prescription newPrescription) {
        return patientService.addNewPrescriptionToExistingPatient(patientId, newPrescription);
    }
    
//    // FETCHALL PATIENTS
//    @Operation(summary = "Fetch All Patients")
//    @ApiResponses(value = { 
//    		@ApiResponse(responseCode = "200", description = "List retrieved") })
//    @GetMapping
//    public List<Patient> fetchAllPatient() {
//        return patientService.fetchAllPatient();
//    }
    
    // FETCH ALL PATIENTS (PAGINATED)
    @Operation(summary = "Fetch All Patients (Paginated)")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Page retrieved") })
    @GetMapping // <-- Removed "/{paginated}"
    public ResponseEntity<ResponseStructure<Page<Patient>>> fetchAllPatient(
            @RequestParam(defaultValue = "0") int pageNumber, 
            @RequestParam(defaultValue = "10") int pageSize) {
        
        return patientService.fetchAllPatientPaginated(pageNumber, pageSize);
    }

}