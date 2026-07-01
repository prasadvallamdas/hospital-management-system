package com.project.hospital_management_system.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.project.hospital_management_system.dto.response.AppointmentResponse;
import com.project.hospital_management_system.entity.Appointment;
import com.project.hospital_management_system.enums.AppointmentStatus;
import com.project.hospital_management_system.service.AppointmentService;
import com.project.hospital_management_system.util.ResponseStructure;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/v1/appointments")
@CrossOrigin(origins = "http://localhost:3000")
@SecurityRequirement(name = "bearerAuth")
public class AppointmentController {

    @Autowired 
    private AppointmentService appointmentService;
    
    // SCHEDULE OR SAVE APPOINTMENT
    @Operation(summary = "Save Data")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "201", description = "Appointment data saved in database"),
        @ApiResponse(responseCode = "400", description = "Invalid details given, enter valid details"),
        @ApiResponse(responseCode = "404", description = "Patient or Doctor ID not found")
    })
    @PostMapping
    public ResponseEntity<ResponseStructure<AppointmentResponse>> scheduleAppointment(
            @PathVariable int patientId, 
            @PathVariable int doctorId, 
            @RequestBody Appointment appointment) {
        return appointmentService.scheduleAppointment(patientId, doctorId, appointment);
    }

    //FETCH APPOINTMENT
    @Operation(summary = "Fetch Appointment")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Appointment fetched sucessful in databse"),
        @ApiResponse(responseCode = "404", description = "Appointment not fetched in database") 
    })
    @GetMapping("/{appointmentId}")
    public ResponseEntity<ResponseStructure<Appointment>> fetchAppointmentById(@PathVariable int appointmentId) {
        return appointmentService.fetchAppointmentById(appointmentId);
    }

    //UPDATE APPOINTMENT
    @Operation(summary = "Update Appointment Status")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Appointment status updated in database"),
        @ApiResponse(responseCode = "404", description = "Appointment status not updated in database") 
    })
    @PutMapping("/{appointmentId}/status")
    public ResponseEntity<ResponseStructure<AppointmentResponse>> updateAppointment(
            @PathVariable int appointmentId,
            @RequestParam AppointmentStatus newStatus) {

        return appointmentService.updateAppointment(appointmentId, newStatus);
    }

    //DELETE APPOINTMENT
    @Operation(summary = "Delete Appointment")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Appointment deleted in database"),
        @ApiResponse(responseCode = "404", description = "Appointment not deleted in database") 
    })
    @DeleteMapping("/{appointmentId}")
    public ResponseEntity<ResponseStructure<Appointment>> deleteAppointmentById(@PathVariable int appointmentId) {
        return appointmentService.deleteAppointmentById(appointmentId);
    }

    //FETCHALL APPOINTMENTS
    @Operation(summary = "Fetch All Appointments")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Appointments retrieved in database") })
        @ApiResponse(responseCode = "404", description = "Appointments not retrieved in database") 
    @GetMapping
    public List<Appointment> fetchAllAppointments() {
        return appointmentService.fetchAllAppointments();
    }
}