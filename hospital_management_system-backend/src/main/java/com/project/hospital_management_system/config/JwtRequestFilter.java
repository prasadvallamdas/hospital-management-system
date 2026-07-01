package com.project.hospital_management_system.config;

import java.io.IOException;
import java.util.Collections;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.project.hospital_management_system.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtRequestFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService; 

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        final String authorizationHeader = request.getHeader("Authorization");

        String username = null;
        String role = null;
        String jwt = null;

        // 1. Extract the token from the header
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            jwt = authorizationHeader.substring(7);
            try {
                username = jwtService.extractUsername(jwt);
                role = jwtService.extractRole(jwt); // Grabs "ROLE_PATIENT", "ROLE_DOCTOR", or "ROLE_OWNER"
            } catch (Exception e) {
                System.out.println("Token parsing failed: " + e.getMessage());
            }
        }

        // 2. If the token is valid, tell Spring Security who this is and what their role is
        if (username != null && role != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            
            // Turn the role string into a Spring authority object
            SimpleGrantedAuthority authority = new SimpleGrantedAuthority(role);

            // Create the authentication token using the role from the JWT (No database call needed!)
            UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                    username, null, Collections.singletonList(authority));
            
            // Save this authentication context for the current request
            SecurityContextHolder.getContext().setAuthentication(auth);
        }

        // 3. Hand the request off to the next filter or controller
        chain.doFilter(request, response);
    }
}