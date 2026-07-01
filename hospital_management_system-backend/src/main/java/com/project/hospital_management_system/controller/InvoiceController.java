package com.project.hospital_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.project.hospital_management_system.entity.Invoice;
import com.project.hospital_management_system.service.InvoiceService;
import com.project.hospital_management_system.util.ResponseStructure;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/v1/invoices")
@CrossOrigin(origins = "http://localhost:3000")
@SecurityRequirement(name = "bearerAuth")
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    // GENERATE INVOICE
    @Operation(summary = "Generate an Invoice for a Completed Appointment")
    @PostMapping("/appointments/{appointmentId}")
    public ResponseEntity<ResponseStructure<Invoice>> generateInvoice(@PathVariable int appointmentId) {
        return invoiceService.generateInvoice(appointmentId);
    }

    // FETCHALL INVOICES
    @Operation(summary = "Fetch all Invoices for a specific Patient")
    @GetMapping("/patients/{patientId}")
    public ResponseEntity<ResponseStructure<List<Invoice>>> getInvoicesByPatient(@PathVariable int patientId) {
        return invoiceService.getInvoicesByPatient(patientId);
    }
}