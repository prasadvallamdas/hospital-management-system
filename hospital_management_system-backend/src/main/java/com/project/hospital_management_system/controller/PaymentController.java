package com.project.hospital_management_system.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.project.hospital_management_system.entity.Payment;
import com.project.hospital_management_system.service.PaymentService;
import com.project.hospital_management_system.util.ResponseStructure;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/v1/payments")
@CrossOrigin(origins = "http://localhost:3000")
@SecurityRequirement(name = "bearerAuth")
public class PaymentController {

    @Autowired 
    private PaymentService paymentService;
    
    // SAVE PAYMENT
    @Operation(summary = "Save Payment")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "201", description = "Payment successfully created"),
        @ApiResponse(responseCode = "401", description = "Unauthorized JWT") 
    })
    @PostMapping
    public ResponseEntity<ResponseStructure<Payment>> savePayment(@RequestBody Payment payment) { 
        return paymentService.savePayment(payment); 
    }
    
    // FETCH PAYMENT
    @Operation(summary = "Fetch Payment")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Payment successfully fetched"),
        @ApiResponse(responseCode = "404", description = "Payment not found in db") 
    })
    @GetMapping("/{paymentId}")
    public ResponseEntity<ResponseStructure<Payment>> fetchPaymentById(@PathVariable int paymentId) { 
        return paymentService.fetchPaymentById(paymentId); 
    }
    
    // UPDATE PAYMENT
    @Operation(summary = "Update Payment")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Payment successfully updated"),
        @ApiResponse(responseCode = "404", description = "Payment not found in db") 
    })
    @PutMapping("/{paymentId}")
    public ResponseEntity<ResponseStructure<Payment>> updatePaymentById(@PathVariable int paymentId, @RequestBody Payment updatedPayment) { 
        return paymentService.updatePaymentById(paymentId, updatedPayment); 
    }
    
    // DELETE PAYMENT
    @Operation(summary = "Delete Payment")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Payment successfully deleted"),
        @ApiResponse(responseCode = "404", description = "Payment not found in db") 
    })
    @DeleteMapping("/{paymentId}")
    public ResponseEntity<ResponseStructure<Payment>> deletePaymentById(@PathVariable int paymentId) { 
        return paymentService.deletePaymentById(paymentId); 
    }
    
    // PROCESS PAYMENT
    @Operation(summary = "Process a payment for a specific Invoice")
    @PostMapping("/invoices/{invoiceId}")
    public ResponseEntity<ResponseStructure<Payment>> processPayment(
            @PathVariable int invoiceId, 
            @RequestBody Payment payment) {
        return paymentService.processPayment(invoiceId, payment);
    }

    // CREATE RAZORPAY ORDER
    @Operation(summary = "Create a Razorpay Order for an Invoice")
    @PostMapping("/invoices/{invoiceId}/create-order")
    public ResponseEntity<ResponseStructure<Payment>> createRazorpayOrder(@PathVariable int invoiceId) throws Exception {
        
        // This calls the method we wrote in PaymentService to talk to Razorpay
        return paymentService.createRazorpayOrder(invoiceId);
    }
    
    // VERIFY PAYMENT
    @Operation(summary = "Verify Razorpay Payment Signature after frontend checkout")
    @PostMapping("/verify")
    public ResponseEntity<ResponseStructure<Payment>> verifyPayment(@RequestBody Map<String, String> payload) {
        return paymentService.verifyPaymentSignature(payload);
    }
    
    // FETCHALL PAYMENT
    @Operation(summary = "Fetch All Payments")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "List of all payments retrieved") })
    @GetMapping
    public List<Payment> fetchAllPayment() { 
        return paymentService.fetchAllPayment(); 
    }
}