package com.project.hospital_management_system.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.project.hospital_management_system.entity.Branch;
import com.project.hospital_management_system.entity.Hospital;
import com.project.hospital_management_system.service.HospitalService;
import com.project.hospital_management_system.util.ResponseStructure;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/v1/hospitals")
@CrossOrigin(origins = "http://localhost:3000")
@SecurityRequirement(name = "bearerAuth") 
public class HospitalController {

    @Autowired 
    private HospitalService hospitalService;

    //SAVE HOSPITAL
    @Operation(summary = "Save Hospital")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "201", description = "Hospital created successfully"), 
    		@ApiResponse(responseCode = "401", description = "Unauthorized") })
    @PostMapping
    public ResponseEntity<ResponseStructure<Hospital>> saveHospital(@RequestBody Hospital hospital) {
        return hospitalService.saveHospital(hospital);
    }
    
    //FETCH HOSPITAL
    @Operation(summary = "Fetch Hospital")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Hospital data retrieved"), 
    		@ApiResponse(responseCode = "404", description = "Not found") })
    @GetMapping("/{hospitalId}")
    public ResponseEntity<ResponseStructure<Hospital>> fetchHospitalById(@PathVariable int hospitalId) {
        return hospitalService.fetchHospitalById(hospitalId);
    }
    
    // UPDATE HOSPITAL
    @Operation(summary = "Update Hospital")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Hospital updated"), 
    		@ApiResponse(responseCode = "404", description = "Not found") })
    @PutMapping("/{hospitalId}")
    public ResponseEntity<ResponseStructure<Hospital>> updateHospitalById(@PathVariable int hospitalId, @RequestBody Hospital updatedHospital) {
        return hospitalService.updateHospitalById(hospitalId, updatedHospital);
    }

    // DELETE HOSPITAL
    @Operation(summary = "Delete Hospital")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Hospital deleted"), 
    		@ApiResponse(responseCode = "404", description = "Not found") })
    @DeleteMapping("/{hospitalId}")
    public ResponseEntity<ResponseStructure<Hospital>> deleteHospitalById(@PathVariable int hospitalId) {
        return hospitalService.deleteHospitalById(hospitalId);
    }
    
    // FETCHALL HOSPITALS
    @Operation(summary = "Fetch All Hospitals")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "List retrieved") })
    @GetMapping
    public List<Hospital> fetchAllHospital() {
        return hospitalService.fetchAllHospital();
    }
    
    // addExistingHospitalToExistingBranch
    @Operation(summary = "Map Existing Branch to Hospital")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Mapped successfully"), 
    		@ApiResponse(responseCode = "404", description = "Target not found") })
    @PutMapping("/{hospitalId}/branches/{branchId}")
    public ResponseEntity<ResponseStructure<Hospital>> addExistingHospitalToExistingBranch(@PathVariable int hospitalId, @PathVariable int branchId) {
        return hospitalService.addExistingHospitalToExistingBranch(hospitalId, branchId);
    }
    
    // addNewBranchToExistingHospital
    @Operation(summary = "Create & Map New Branch to Hospital")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "201", description = "Created and mapped") })
    @PostMapping("/{hospitalId}/branches")
    public ResponseEntity<ResponseStructure<Hospital>> addNewBranchToExistingHospital(@PathVariable int hospitalId, @RequestBody Branch newBranch) {
        return hospitalService.addNewBranchToExistingHospital(hospitalId, newBranch);
    }
}