package com.project.hospital_management_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.project.hospital_management_system.dto.request.LoginRequest;
import com.project.hospital_management_system.service.CustomUserDetailsService;
import com.project.hospital_management_system.service.JwtService;
import com.project.hospital_management_system.util.ResponseStructure;

@RestController
// 1. This handles the first part of the URL: /api/v1/auth
@RequestMapping("/api/v1/auth") 
@CrossOrigin(origins = "http://localhost:5173") // <-- GATE TO REACT
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Autowired
    private JwtService jwtService;

    // 2. This handles the final part of the URL: /login
    // Combined with the class mapping, it becomes: /api/v1/auth/login
    @PostMapping("/{login}") 
    public ResponseEntity<ResponseStructure<String>> login(@RequestBody LoginRequest request) {
        
        // Verifies the password
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        // Fetches the user
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());

        // Generates the token (which now includes your Role Stamp!)
        String jwtToken = jwtService.generateToken(userDetails);

        // Returns the token to Postman
        return new ResponseEntity<>(
                new ResponseStructure<String>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Login successful.")
                        .setData(jwtToken), 
                HttpStatus.OK);
    }
}