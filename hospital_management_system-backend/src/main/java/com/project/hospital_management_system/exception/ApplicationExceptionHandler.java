package com.project.hospital_management_system.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.project.hospital_management_system.util.ResponseStructure;

@RestControllerAdvice
public class ApplicationExceptionHandler {

    // 1. Handles ALL of your custom "Not Found" exceptions in one block
    @ExceptionHandler({
        AddressIdNotFound.class, OwnerIdNotFound.class, AmbulanceIdNotFound.class, 
        BranchIdNotFound.class, DoctorIdNotFound.class, HospitalIdNotFound.class, 
        PatientIdNotFound.class, PaymentIdNotFound.class, PrescriptionIdNotFound.class, 
        RoomIdNotFound.class
    })
    public ResponseEntity<ResponseStructure<String>> handleIdNotFoundExceptions(RuntimeException ex){
        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.NOT_FOUND.value());
        response.setMessage("Requested ID not found in the database");
        response.setData(ex.getMessage());
        
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    // 2. CRITICAL: Handles @NotBlank, @Pattern, @Min, @Max validation failures
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseStructure<Map<String, String>>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        
        // Extract the specific field that failed and its custom message
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }

        ResponseStructure<Map<String, String>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.BAD_REQUEST.value());
        response.setMessage("Invalid input data provided");
        response.setData(errors);

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // 3. Catch-All for unexpected server crashes (NullPointers, DB disconnects)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseStructure<String>> handleGlobalExceptions(Exception ex) {
        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.setMessage("An unexpected internal server error occurred");
        response.setData(ex.getMessage()); // In production, don't expose this raw message for security

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
    // 4. Catch Hibernate Lazy Loading issues before they crash the response
    @ExceptionHandler(org.hibernate.LazyInitializationException.class)
    public ResponseEntity<ResponseStructure<String>> handleLazyInitException(org.hibernate.LazyInitializationException ex) {
        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.setMessage("Data Access Error: Tried to access database records after the connection closed.");
        response.setData("Check your Service logic – you are likely trying to read a list that was not loaded.");
        
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}