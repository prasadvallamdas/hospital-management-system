package com.project.hospital_management_system.config; // Or wherever you placed it

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.hospital_management_system.util.ResponseStructure;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException; // <-- THE CORRECT IMPORT
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException; // <-- ADDED MISSING IMPORT

@Component
public class JwtAuthEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException { // <-- REQUIRES ServletException (already imported above via jakarta)
        // 1. Set the actual HTTP status code to 401
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        // 2. Tell Postman/React that we are sending JSON data back
        response.setContentType("application/json");

        // 3. Build your custom ResponseStructure
        ResponseStructure<String> errorResponse = new ResponseStructure<String>()
                .setStatusCode(HttpStatus.UNAUTHORIZED.value())
                .setMessage("SECURITY ALERT: Missing or Invalid JWT Token.")
                .setData("Action Required: Please authenticate via the /login endpoint to receive a token. Place that token in the Authorization tab as a 'Bearer Token' before retrying.");

        // 4. Convert the Java object to JSON and send it to the body
        ObjectMapper mapper = new ObjectMapper();
        response.getWriter().write(mapper.writeValueAsString(errorResponse));
    }
}