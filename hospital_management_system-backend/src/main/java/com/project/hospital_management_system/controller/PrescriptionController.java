package com.project.hospital_management_system.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.project.hospital_management_system.entity.Prescription;
import com.project.hospital_management_system.service.PrescriptionService;
import com.project.hospital_management_system.util.ResponseStructure;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/v1/prescriptions")
@CrossOrigin(origins = "http://localhost:3000")
@SecurityRequirement(name = "bearerAuth")
public class PrescriptionController {

    @Autowired 
    private PrescriptionService prescriptionService;
    
    // GENERATE PRESCRIPTION
    @Operation(summary = "Generate Prescription for an Appointment")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "201", description = "Prescription successfully created and linked to Appointment"),
        @ApiResponse(responseCode = "400", description = "Invalid Appointment State (e.g. Cancelled)"),
        @ApiResponse(responseCode = "401", description = "Unauthorized JWT") 
    })
    // Passing the appointment ID in the URL to link them together
    @PostMapping("/appointments/{appointmentId}")
    public ResponseEntity<ResponseStructure<Prescription>> generatePrescription(
            @PathVariable int appointmentId, 
            @RequestBody Prescription prescription) { 
        
        // Calls the heavy business logic we wrote in the Service
        return prescriptionService.generatePrescription(appointmentId, prescription); 
    }
    
    // SAVE PRESCRIPTION
    @Operation(summary = "Save Prescription")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "201", description = "Prescription successfully created"),
        @ApiResponse(responseCode = "401", description = "Unauthorized JWT") 
    })
    @PostMapping
    public ResponseEntity<ResponseStructure<Prescription>> savePrescription(@RequestBody Prescription prescription) { 
        return prescriptionService.savePrescription(prescription); 
    }
    
    // FETCH PRESCRIPTION
    @Operation(summary = "Fetch Prescription")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Prescription successfully fetched"),
        @ApiResponse(responseCode = "404", description = "Prescription not found in db") 
    })
    @GetMapping("/{prescriptionId}")
    public ResponseEntity<ResponseStructure<Prescription>> fetchPrescriptionById(@PathVariable int prescriptionId) { 
        return prescriptionService.fetchPrescriptionById(prescriptionId); 
    }
    
    // UPDATE PRESCRIPTION
    @Operation(summary = "Update Prescription")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Prescription successfully updated"),
        @ApiResponse(responseCode = "404", description = "Prescription not found in db") 
    })
    @PutMapping("/{prescriptionId}")
    public ResponseEntity<ResponseStructure<Prescription>> updatePrescriptionById(@PathVariable int prescriptionId, @RequestBody Prescription updatedPrescription) { 
        return prescriptionService.updatePrescriptionById(prescriptionId, updatedPrescription); 
    }
    
    // DELETE PRESCRIPTION
    @Operation(summary = "Delete Prescription")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Prescription successfully deleted"),
        @ApiResponse(responseCode = "404", description = "Prescription not found in db") 
    })
    @DeleteMapping("/{prescriptionId}")
    public ResponseEntity<ResponseStructure<Prescription>> deletePrescriptionById(@PathVariable int prescriptionId) { 
        return prescriptionService.deletePrescriptionById(prescriptionId); 
    }

    // FETCHALL PRESCRIPTION
    @Operation(summary = "Fetch All Prescriptions")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "List of all prescriptions retrieved") })
    @GetMapping
    public List<Prescription> fetchAllPrescription() { 
        return prescriptionService.fetchAllPrescription(); 
    }
}