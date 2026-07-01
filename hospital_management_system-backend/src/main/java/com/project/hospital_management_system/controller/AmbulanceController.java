package com.project.hospital_management_system.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.project.hospital_management_system.entity.Ambulance;
import com.project.hospital_management_system.service.AmbulanceService;
import com.project.hospital_management_system.util.ResponseStructure;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/v1/ambulances")
@CrossOrigin(origins = "http://localhost:3000")
@SecurityRequirement(name = "bearerAuth")
public class AmbulanceController {

    @Autowired 
    private AmbulanceService ambulanceService;
    
    // SAVE AMBULANCE
    @Operation(summary = "Save Ambulance")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "201", description = "Successfully ambulance data saved in database"),
        @ApiResponse(responseCode = "400", description = "Error: Invalid details given, enter valid details") 
    })
    @PostMapping
    public ResponseEntity<ResponseStructure<Ambulance>> saveAmbulance(@RequestBody Ambulance ambulance) { 
        return ambulanceService.saveAmbulance(ambulance); 
    }
    
    // FETCH AMBULANCE
    @Operation(summary = "Fetch Ambulance")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Ambulance successfully fetched"),
        @ApiResponse(responseCode = "404", description = "Ambulance not found in db") 
    })
    @GetMapping("/{ambulanceId}")
    public ResponseEntity<ResponseStructure<Ambulance>> fetchAmbulanceById(@PathVariable int ambulanceId) { 
        return ambulanceService.fetchAmbulanceById(ambulanceId); 
    }
    
    // UPDATE AMBULANCE
    @Operation(summary = "Update Ambulance")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Ambulance successfully updated"),
        @ApiResponse(responseCode = "404", description = "Ambulance not found in db") 
    })
    @PutMapping("/{ambulanceId}")
    public ResponseEntity<ResponseStructure<Ambulance>> updateAmbulanceById(@PathVariable int ambulanceId, @RequestBody Ambulance updatedAmbulance) { 
        return ambulanceService.updateAmbulanceById(ambulanceId, updatedAmbulance); 
    }
    
    // DELETE - AMBULANCE
    @Operation(summary = "Delete Ambulance")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Ambulance successfully deleted"),
        @ApiResponse(responseCode = "404", description = "Ambulance not found in db") 
    })
    @DeleteMapping("/{ambulanceId}")
    public ResponseEntity<ResponseStructure<Ambulance>> deleteAmbulanceById(@PathVariable int ambulanceId) { 
        return ambulanceService.deleteAmbulanceById(ambulanceId); 
    }

    // FETCHALL AMBULANCES
    @Operation(summary = "Fetch All Ambulances")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "List of all ambulances retrieved") })
    		@ApiResponse(responseCode = "404", description = "List of all ambulances not retrieved") 
    @GetMapping
    public List<Ambulance> fetchAllAmbulance() { 
        return ambulanceService.fetchAllAmbulance(); 
    }
}