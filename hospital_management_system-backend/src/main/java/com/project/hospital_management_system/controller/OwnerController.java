package com.project.hospital_management_system.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.project.hospital_management_system.entity.Owner;
import com.project.hospital_management_system.service.OwnerService;
import com.project.hospital_management_system.util.ResponseStructure;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/v1/owners")
@CrossOrigin(origins = "http://localhost:3000")
public class OwnerController {

    @Autowired 
    private OwnerService ownerService;
    
    //LOGIN OWNER
    @Operation(summary = "Workspace Login Gateway")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "AUTHENTICATION SUCCESS: Valid JWT token issued for active session"),
        @ApiResponse(responseCode = "401", description = "AUTHENTICATION FAILED: Invalid credentials or inactive account")
    })
    @PostMapping("/login")
    public ResponseEntity<ResponseStructure<Object>> loginOwner(@RequestParam String phoneOrName, @RequestParam String password) {
        return ownerService.loginOwner(phoneOrName, password);
    }
    
    //SAVE OWNER
    @Operation(summary = "Save Owner", security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "201", description = "Created"), 
    		@ApiResponse(responseCode = "401", description = "Unauthorized") })
    @PostMapping
    public ResponseEntity<ResponseStructure<Owner>> saveOwner(@RequestBody Owner owner) {
        return ownerService.saveOwner(owner);
    }
    
    //FETCH OWNER
    @Operation(summary = "Fetch Owner by ID", security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Fetched"), 
    		@ApiResponse(responseCode = "404", description = "Not found") })
    @GetMapping("/{ownerId}")
    public ResponseEntity<ResponseStructure<Owner>> fetchOwnerById(@PathVariable int ownerId) {
        return ownerService.fetchOwnerById(ownerId);
    }
    
    //UPDATE OWNER
    @Operation(summary = "Update Owner", security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Updated"), 
    		@ApiResponse(responseCode = "404", description = "Not found") })
    @PutMapping("/{ownerId}")
    public ResponseEntity<ResponseStructure<Owner>> updateOwnerById(@PathVariable int ownerId, @RequestBody Owner updatedOwner) {
        return ownerService.updateOwnerById(ownerId, updatedOwner);
    }

    //DELETE OWNER
    @Operation(summary = "Delete Owner", security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Deleted"), 
    		@ApiResponse(responseCode = "404", description = "Not found") })
    @DeleteMapping("/{ownerId}")
    public ResponseEntity<ResponseStructure<Owner>> deleteOwnerById(@PathVariable int ownerId) {
        return ownerService.deleteOwnerById(ownerId);
    }
    
    //addExistingOwnerToExistingHospital
    @Operation(summary = "Map Existing Owner To Hospital", security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Mapped"), 
    		@ApiResponse(responseCode = "404", description = "Target not found") })
    @PutMapping("/{ownerId}/hospitals/{hospitalId}")
    public ResponseEntity<ResponseStructure<Owner>> addExistingOwnerToExistingHospital(@PathVariable int ownerId, @PathVariable int hospitalId) {
        return ownerService.addExistingOwnerToExistingHospital(ownerId, hospitalId);
    }
    
    //FETCHALL OWNERS
    @Operation(summary = "Fetch All Owners", security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "List retrieved") })
    @GetMapping
    public List<Owner> fetchAllOwner() {
        return ownerService.fetchAllOwner();
    }
}