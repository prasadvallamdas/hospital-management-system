package com.project.hospital_management_system.controller;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.project.hospital_management_system.entity.*;
import com.project.hospital_management_system.service.BranchService;
import com.project.hospital_management_system.util.ResponseStructure;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/v1/branches")
@CrossOrigin(origins = "http://localhost:3000")
@SecurityRequirement(name = "bearerAuth")
public class BranchController {

 @Autowired 
 private BranchService branchService;
    
  // FETCH LIVE BRANCH METRICS
  @Operation(summary = "Fetch Live Branch Metrics")
  @ApiResponses(value = { 
      @ApiResponse(responseCode = "200", description = "Metrics compiled successfully"),
      @ApiResponse(responseCode = "404", description = "Branch not found") 
  })
  @GetMapping("/{branchId}/metrics")
  public ResponseEntity<ResponseStructure<Map<String, Object>>> fetchBranchLiveMetrics(@PathVariable int branchId) {
      return branchService.fetchBranchLiveMetrics(branchId);
  }
   
  // SAVE BRANCH
  @Operation(summary = "Save Branch")
  @ApiResponses(value = { 
      @ApiResponse(responseCode = "201", description = "Successfully branch saved in database"),
      @ApiResponse(responseCode = "400", description = "Invalid details given, enter valid details") 
  })
  @PostMapping
  public ResponseEntity<ResponseStructure<Branch>> saveBranch(@RequestBody Branch branch) {
      return branchService.saveBranch(branch);
  }
   
  // FETCH BRANCH
  @Operation(summary = "Fetch Branch")
  @ApiResponses(value = { 
	 @ApiResponse(responseCode = "200", description = "Branch fetched in database"), 
	 @ApiResponse(responseCode = "404", description = "Branch not fetched in database") })
  @GetMapping("/{branchId}")
  public ResponseEntity<ResponseStructure<Branch>> fetchBranchById(@PathVariable int branchId) {
      return branchService.fetchBranchById(branchId);
  }
    
  // UPDATE BRANCH
  @Operation(summary = "Update Branch")
  @ApiResponses(value = { 
	 @ApiResponse(responseCode = "200", description = "Branch updated in database"), 
	 @ApiResponse(responseCode = "404", description = "Branch not updated in database") })
  @PutMapping("/{branchId}")
  public ResponseEntity<ResponseStructure<Branch>> updateBranchById(@PathVariable int branchId, @RequestBody Branch updatedBranch) {
      return branchService.updateBranchById(branchId, updatedBranch);
  }

  // DELETE BRANCH
  @Operation(summary = "Delete Branch")
  @ApiResponses(value = { 
      @ApiResponse(responseCode = "200", description = "Branch deleted in database"),
      @ApiResponse(responseCode = "404", description = "Branch not deleted in database") 
  })
  @DeleteMapping("/{branchId}")
  public ResponseEntity<ResponseStructure<Map<String, Object>>> deleteBranchById(@PathVariable int branchId) { 
      return branchService.deleteBranchById(branchId);
  }

  // FETCHALL BRANCHES
  @Operation(summary = "Fetch All Branches")
  @ApiResponses(value = { 
	 @ApiResponse(responseCode = "200", description = "Branches retrieved from database") })
  	 @ApiResponse(responseCode = "404", description = "Branches not retreived from database") 
  @GetMapping
  public List<Branch> fetchAllBranch(){
      return branchService.fetchAllBranch();
  }
    
  // addExistingBranchToExistingAddress
  @Operation(summary = "Map Existing Branch to Existing Address")
  @ApiResponses(value = { 
	 @ApiResponse(responseCode = "200", description = "Successfully added existing branch to existing address"), 
	 @ApiResponse(responseCode = "404", description = "Existing branch not added to existing address") })
  @PutMapping("/{branchId}/addresses/{addressId}")
  public ResponseEntity<ResponseStructure<Branch>> addExistingBranchToExistingAddress(@PathVariable int branchId, @PathVariable int addressId) {
      return branchService.addExistingBranchToExistingAddress(branchId, addressId);
  }
    
  // addExistingBranchToExistingAmbulance
  @Operation(summary = "Map Existing Branch to Existing Ambulance")
  @ApiResponses(value = { 
      @ApiResponse(responseCode = "200", description = "Successfully added existing branch to existing ambulance"), 
      @ApiResponse(responseCode = "404", description = "Existing branch not added to existing ambulance") })
  @PutMapping("/{branchId}/ambulances/{ambulanceId}")    
  public ResponseEntity<ResponseStructure<Branch>> addExistingBranchToExistingAmbulance(@PathVariable int branchId, @PathVariable int ambulanceId) {
      return branchService.addExistingBranchToExistingAmbulance(branchId, ambulanceId);
  }
    
  // addNewAmbulanceToExistingBranch
  @Operation(summary = "Create and Map New Ambulance to Branch")
  @ApiResponses(value = { 
	 @ApiResponse(responseCode = "201", description = "Successfully added new ambulance to existing branch") })
  	 @ApiResponse(responseCode = "404", description = "New ambulance not added to existing branch") 
  @PostMapping("/{branchId}/ambulances")
  public ResponseEntity<ResponseStructure<Branch>> addNewAmbulanceToExistingBranch(@PathVariable int branchId, @RequestBody Ambulance newAmbulance) {
      return branchService.addNewAmbulanceToExistingBranch(branchId, newAmbulance);
  }
    
  // addExistingBranchToExistingDoctor
  @Operation(summary = "Map Existing Branch to Existing Doctor")
  @ApiResponses(value = { 
    	  @ApiResponse(responseCode = "200", description = "Successfully added existing branch to existing doctor"), 
    	  @ApiResponse(responseCode = "404", description = "Existing branch not added to existing doctor") })
  @PutMapping("/{branchId}/doctors/{doctorId}")    
  public ResponseEntity<ResponseStructure<Branch>> addExistingBranchToExistingDoctor(@PathVariable int branchId, @PathVariable int doctorId) {
      return branchService.addExistingBranchToExistingDoctor(branchId, doctorId);
  }
    
  // addNewDoctorToExistingBranch
  @Operation(summary = "Create and Map New Doctor to Branch")
  @ApiResponses(value = { 
   	  @ApiResponse(responseCode = "201", description = "Successfully added new doctor to existing branch") })
  	  @ApiResponse(responseCode = "404", description = "New doctor not added to existing branch") 
  @PostMapping("/{branchId}/doctors")
  public ResponseEntity<ResponseStructure<Branch>> addNewDoctorToExistingBranch(@PathVariable int branchId, @RequestBody Doctor newDoctor) {
      return branchService.addNewDoctorToExistingBranch(branchId, newDoctor);
  }
    
  // addExistingBranchToExistingPatient
  @Operation(summary = "Map Existing Branch to Existing Patient")
  @ApiResponses(value = { 
    	  @ApiResponse(responseCode = "200", description = "Successfully added existing branch to existing patient"), 
  	  @ApiResponse(responseCode = "404", description = "Existing branch not added to existing patient") })
  @PutMapping("/{branchId}/patients/{patientId}")    
  public ResponseEntity<ResponseStructure<Branch>> addExistingBranchToExistingPatient(@PathVariable int branchId, @PathVariable int patientId) {
      return branchService.addExistingBranchToExistingPatient(branchId, patientId);
  }
    
  // addNewPatientToExistingBranch
  @Operation(summary = "Create and Map New Patient to Branch")
  @ApiResponses(value = { 
    	  @ApiResponse(responseCode = "201", description = "Successfully added new patient to existing branch") })
  	  @ApiResponse(responseCode = "404", description = "New patient not added to existing branch") 
  @PostMapping("/{branchId}/patients")
  public ResponseEntity<ResponseStructure<Branch>> addNewPatientToExistingBranch(@PathVariable int branchId, @RequestBody Patient newPatient) {
      return branchService.addNewPatientToExistingBranch(branchId, newPatient);
  }
    
  // addExistingBranchToExistingRoom
  @Operation(summary = "Map Existing Branch to Existing Room")
  @ApiResponses(value = { 
    	  @ApiResponse(responseCode = "200", description = "Successfully added existing branch to existing room"), 
    	  @ApiResponse(responseCode = "404", description = "Existing branch not added to existing room") })
  @PutMapping("/{branchId}/rooms/{roomId}")    
  public ResponseEntity<ResponseStructure<Branch>> addExistingBranchToExistingRoom(@PathVariable int branchId, @PathVariable int roomId) {
      return branchService.addExistingBranchToExistingRoom(branchId, roomId);
  }
    
  // addNewRoomToExistingBranch
  @Operation(summary = "Create and Map New Room to Branch")
  @ApiResponses(value = { 	
   	  @ApiResponse(responseCode = "201", description = "Sucessfully created New room to existing branch") })
  	  @ApiResponse(responseCode = "404", description = "New room not added to existing branch") 
  @PostMapping("/{branchId}/rooms")
  public ResponseEntity<ResponseStructure<Branch>> addNewRoomToExistingBranch(@PathVariable int branchId, @RequestBody Room newRoom) {
      return branchService.addNewRoomToExistingBranch(branchId, newRoom);
  }

}