package com.project.hospital_management_system.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.hospital_management_system.repo.HospitalRepo;
import com.project.hospital_management_system.repo.OwnerRepo;
import com.project.hospital_management_system.entity.Hospital;
import com.project.hospital_management_system.entity.Owner;
import com.project.hospital_management_system.exception.OwnerIdNotFound;
import com.project.hospital_management_system.util.JwtUtil;
import com.project.hospital_management_system.util.ResponseStructure;

@Service
public class OwnerService {

    @Autowired private OwnerRepo ownerRepo;
    @Autowired private HospitalRepo hospitalRepo;
    @Autowired private JwtUtil jwtUtil; 
    
    // LOGIN OWNER
    public ResponseEntity<ResponseStructure<Object>> loginOwner(String phoneOrName, String ownerPassword) {
        List<Owner> corporateRegistry = ownerRepo.findAll();
        
        for(Owner systemOwner : corporateRegistry) {
            boolean matchesIdentifier = systemOwner.getOwnerName().equalsIgnoreCase(phoneOrName) 
                    || String.valueOf(systemOwner.getOwnerPhone()).equals(phoneOrName);
                    
            if(matchesIdentifier && systemOwner.getOwnerPassword().equals(ownerPassword)) {
                
                // Passed "ROLE_OWNER" as 2nd arg, and getOwnerId() as 3rd arg!
                String token = jwtUtil.generateToken(
                        systemOwner.getOwnerName(), 
                        "ROLE_OWNER", 
                        systemOwner.getOwnerId()
                );
                
                Map<String, Object> responseData = new HashMap<>();
                responseData.put("token", token);
                responseData.put("ownerData", systemOwner);

                return new ResponseEntity<>(
                        new ResponseStructure<Object>()
                            .setStatusCode(HttpStatus.OK.value())
                            .setMessage("AUTHENTICATION SUCCESSFUL: Token generated.")
                            .setData(responseData), 
                        HttpStatus.OK);
            }
        }
        throw new OwnerIdNotFound("Invalid Owner credentials provided."); 
    }
    
    // SAVE OWNER
    public ResponseEntity<ResponseStructure<Owner>> saveOwner(Owner owner) {
        return new ResponseEntity<>(
                new ResponseStructure<Owner>()
                    .setStatusCode(HttpStatus.CREATED.value())
                    .setMessage("Successfully Owner created")
                    .setData(ownerRepo.save(owner)), 
                HttpStatus.CREATED);
    }
    
    // FETCH OWNER
    public ResponseEntity<ResponseStructure<Owner>> fetchOwnerById(int ownerId) {
        return new ResponseEntity<>(
                new ResponseStructure<Owner>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully Owner fetched")
                    .setData(ownerRepo.findById(ownerId).orElseThrow(() -> new OwnerIdNotFound())), 
                HttpStatus.OK);
    }
    
    // DELETE OWNER
    public ResponseEntity<ResponseStructure<Owner>> deleteOwnerById(int ownerId) {
        Owner owner = ownerRepo.findById(ownerId).orElseThrow(() -> new OwnerIdNotFound());
        ownerRepo.delete(owner);
        
        return new ResponseEntity<>(
                new ResponseStructure<Owner>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully Owner deleted")
                    .setData(owner), 
                HttpStatus.OK);
    }
    
    // UPDATE OWNER
    public ResponseEntity<ResponseStructure<Owner>> updateOwnerById(int oldOwnerId, Owner newOwner) {
        Owner existingOwner = ownerRepo.findById(oldOwnerId).orElseThrow(() -> new OwnerIdNotFound());
        
        existingOwner.setOwnerName(newOwner.getOwnerName());
        existingOwner.setOwnerPhone(newOwner.getOwnerPhone());
        existingOwner.setOwnerNetWorth(newOwner.getOwnerNetWorth());
        
        return new ResponseEntity<>(
                new ResponseStructure<Owner>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully Owner updated")
                    .setData(ownerRepo.save(existingOwner)), 
                HttpStatus.OK);
    }
    
    // addExistingOwnerToExistingHospital
    @Transactional
    public ResponseEntity<ResponseStructure<Owner>> addExistingOwnerToExistingHospital(int ownerId, int hospitalId) {
        Owner owner = ownerRepo.findById(ownerId).orElseThrow(() -> new OwnerIdNotFound());
        Hospital hospital = hospitalRepo.findById(hospitalId).orElseThrow(() -> new RuntimeException("Hospital not found"));
        
        owner.setHospital(hospital);
        
        return new ResponseEntity<>(
                new ResponseStructure<Owner>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully mapped Existing Owner To Existing Hospital")
                    .setData(ownerRepo.save(owner)), 
                HttpStatus.OK);
    }
    
    // FETCHALL
    public List<Owner> fetchAllOwner() {
        return ownerRepo.findAll(); 
    }
}