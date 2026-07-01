package com.project.hospital_management_system.service;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.hospital_management_system.repo.*;
import com.project.hospital_management_system.entity.*;
import com.project.hospital_management_system.exception.BranchIdNotFound;
import com.project.hospital_management_system.util.ResponseStructure;

@Service
public class BranchService {
	
 @Autowired
 AmbulanceRepo ambulanceRepo;
 
 @Autowired 
 private AddressRepo addressRepo;
 
 @Autowired
 private RoomRepo roomRepo;
 
 @Autowired
 private PatientRepo patientRepo;
 
 @Autowired
 private DoctorRepo doctorRepo;
 
 @Autowired
 private BranchRepo branchRepo;
 
 
 // FETCH Branch Metrics
 public ResponseEntity<ResponseStructure<Map<String, Object>>> fetchBranchLiveMetrics(int branchId) {
     Branch branch = branchRepo.findById(branchId).orElseThrow(() -> new BranchIdNotFound());
     
     Map<String, Object> metricsMap = new HashMap<>();
     int totalDoctors = branch.getDoctor() != null ? branch.getDoctor().size() : 0;
     int totalBeds = 0, occupiedBeds = 0;
     
     if (branch.getRoom() != null) {
         for (Room r : branch.getRoom()) {
             totalBeds += r.getTotalNoOfBeds();
             occupiedBeds += r.getOccupiedBeds();
         }
     }
     
     metricsMap.put("branchName", branch.getBranchName());
     metricsMap.put("totalDoctors", totalDoctors);
     metricsMap.put("totalBeds", totalBeds);
     metricsMap.put("availableBeds", (totalBeds - occupiedBeds));
     
     return new ResponseEntity<>(
             new ResponseStructure<Map<String, Object>>()
                 .setStatusCode(HttpStatus.OK.value())
                 .setMessage("Live administrative data summaries compiled.")
                 .setData(metricsMap), HttpStatus.OK);
 }

 // SAVE BRANCH
 public ResponseEntity<ResponseStructure<Branch>> saveBranch(Branch branch) {
	    Branch savedBranch = branchRepo.save(branch);
	    
	    ResponseStructure<Branch> structure = new ResponseStructure<>();
	    structure.setStatusCode(HttpStatus.CREATED.value());
	    structure.setMessage("Branch and Address saved successfully");
	    structure.setData(savedBranch);
	    
	    return new ResponseEntity<>(structure, HttpStatus.CREATED);
	}

 // UPDATE BRANCH (Added @Transactional to keep session open for Jackson)
 @Transactional
 public ResponseEntity<ResponseStructure<Branch>> updateBranchById(int branchId, Branch updatedBranch) {
     Branch existingBranch = branchRepo.findById(branchId).orElseThrow(() -> new BranchIdNotFound());
     
     existingBranch.setBranchName(updatedBranch.getBranchName());
     existingBranch.setBranchGst(updatedBranch.getBranchGst());
     existingBranch.setBranchPhone(updatedBranch.getBranchPhone());
     existingBranch.setBranchEmail(updatedBranch.getBranchEmail());
     
     return new ResponseEntity<>(
             new ResponseStructure<Branch>()
                 .setStatusCode(HttpStatus.OK.value())
                 .setMessage("Successfully Branch updated")
                 .setData(branchRepo.save(existingBranch)), 
             HttpStatus.OK);
 }
 
 // DELETE BRANCH (With Safe Data Snapshot)
 public ResponseEntity<ResponseStructure<Map<String, Object>>> deleteBranchById(int branchId) {
     Branch branch = branchRepo.findById(branchId).orElseThrow(() -> new BranchIdNotFound());
     
     // 1. Take a safe "Snapshot" of the primitive data BEFORE deleting it
     Map<String, Object> deletedBranchData = new LinkedHashMap<>();
     deletedBranchData.put("branchId", branch.getBranchId());
     deletedBranchData.put("branchName", branch.getBranchName());
     deletedBranchData.put("branchGst", branch.getBranchGst());
     deletedBranchData.put("branchEmail", branch.getBranchEmail());
     deletedBranchData.put("branchPhone", branch.getBranchPhone());

     branchRepo.delete(branch);
     
     return new ResponseEntity<>(
             new ResponseStructure<Map<String, Object>>()
                     .setStatusCode(HttpStatus.OK.value())
                     .setMessage("Successfully Branch deleted")
                     .setData(deletedBranchData),
             HttpStatus.OK);
 }
 
 // FETCH BRANCH
 public ResponseEntity<ResponseStructure<Branch>> fetchBranchById(int branchId) {
     return new ResponseEntity<>(new ResponseStructure<Branch>()
    		 .setStatusCode(HttpStatus.OK.value()).setMessage("Branch fetched").setData(branchRepo.findById(branchId).orElseThrow(() -> new BranchIdNotFound())), HttpStatus.OK);
 }
 
 // addExistingBranchToExistingAddress
 @Transactional
 public ResponseEntity<ResponseStructure<Branch>> addExistingBranchToExistingAddress(int branchId, int addressId) {
     Branch branch = branchRepo.findById(branchId).orElseThrow(() -> new BranchIdNotFound());
     Address address = addressRepo.findById(addressId).orElseThrow(() -> new RuntimeException("Address not found"));
     branch.setAddress(address);
     return new ResponseEntity<>(new ResponseStructure<Branch>().setStatusCode(HttpStatus.OK.value()).setMessage("Address Mapped").setData(branchRepo.save(branch)), HttpStatus.OK);
 }

 // addExistingBranchToExistingAmbulance
 @Transactional
 public ResponseEntity<ResponseStructure<Branch>> addExistingBranchToExistingAmbulance(int branchId, int ambulanceId) {
     Branch branch = branchRepo.findById(branchId).orElseThrow(() -> new BranchIdNotFound());
     Ambulance ambulance = ambulanceRepo.findById(ambulanceId).orElseThrow(() -> new RuntimeException("Ambulance not found"));
     
     branch.getAmbulance().add(ambulance);
     
     return new ResponseEntity<>(
             new ResponseStructure<Branch>()
                 .setStatusCode(HttpStatus.OK.value())
                 .setMessage("Successfully mapped existing Ambulance to Branch")
                 .setData(branchRepo.save(branch)), HttpStatus.OK);
 }
 
 // addExistingBranchToExistingDoctor
 @Transactional
 public ResponseEntity<ResponseStructure<Branch>> addExistingBranchToExistingDoctor(int branchId, int doctorId) {
     Branch branch = branchRepo.findById(branchId).orElseThrow(() -> new BranchIdNotFound());
     Doctor doctor = doctorRepo.findById(doctorId).orElseThrow(() -> new RuntimeException("Doctor not found"));
     
     branch.getDoctor().add(doctor);
     
     return new ResponseEntity<>(
             new ResponseStructure<Branch>()
                 .setStatusCode(HttpStatus.OK.value())
                 .setMessage("Successfully mapped existing Doctor to Branch")
                 .setData(branchRepo.save(branch)), HttpStatus.OK);
 }
 
 // addExistingBranchToExistingPatient
 @Transactional
 public ResponseEntity<ResponseStructure<Branch>> addExistingBranchToExistingPatient(int branchId, int patientId) {
     Branch branch = branchRepo.findById(branchId).orElseThrow(() -> new BranchIdNotFound());
     Patient patient = patientRepo.findById(patientId).orElseThrow(() -> new RuntimeException("Patient not found"));
     
     branch.getPatient().add(patient);
     
     return new ResponseEntity<>(
             new ResponseStructure<Branch>()
                 .setStatusCode(HttpStatus.OK.value())
                 .setMessage("Successfully mapped existing Patient to Branch")
                 .setData(branchRepo.save(branch)), HttpStatus.OK);
 }
 
 // addNewRoomToExistingBranch
 @Transactional
 public ResponseEntity<ResponseStructure<Branch>> addNewRoomToExistingBranch(int branchId, Room newRoom) {
     Branch branch = branchRepo.findById(branchId).orElseThrow(() -> new BranchIdNotFound());
     
     branch.getRoom().add(newRoom);
     
     return new ResponseEntity<>(
             new ResponseStructure<Branch>()
                 .setStatusCode(HttpStatus.CREATED.value())
                 .setMessage("Successfully created and mapped new Room to Branch")
                 .setData(branchRepo.save(branch)), HttpStatus.CREATED);
 }

 // addNewDoctorToExistingBranch
 @Transactional
 public ResponseEntity<ResponseStructure<Branch>> addNewDoctorToExistingBranch(int branchId, Doctor newDoctor) {
     Branch branch = branchRepo.findById(branchId).orElseThrow(() -> new BranchIdNotFound());
     
     branch.getDoctor().add(newDoctor);
     
     return new ResponseEntity<>(
             new ResponseStructure<Branch>()
                 .setStatusCode(HttpStatus.CREATED.value())
                 .setMessage("Successfully created and mapped new Doctor to Branch")
                 .setData(branchRepo.save(branch)), HttpStatus.CREATED);
 }

 // addNewPatientToExistingBranch
 @Transactional
 public ResponseEntity<ResponseStructure<Branch>> addNewPatientToExistingBranch(int branchId, Patient newPatient) {
     Branch branch = branchRepo.findById(branchId).orElseThrow(() -> new BranchIdNotFound());
     
     branch.getPatient().add(newPatient);
     
     return new ResponseEntity<>(
             new ResponseStructure<Branch>()
                 .setStatusCode(HttpStatus.CREATED.value())
                 .setMessage("Successfully created and mapped new Patient to Branch")
                 .setData(branchRepo.save(branch)), HttpStatus.CREATED);
 }
 
 // addExistingBranchToExistingRoom
 @Transactional
 public ResponseEntity<ResponseStructure<Branch>> addExistingBranchToExistingRoom(int branchId, int roomId) {
     Branch branch = branchRepo.findById(branchId).orElseThrow(() -> new BranchIdNotFound());
     Room room = roomRepo.findById(roomId).orElseThrow(() -> new RuntimeException("Room not found"));
     branch.getRoom().add(room);
     return new ResponseEntity<>(new ResponseStructure<Branch>().setStatusCode(HttpStatus.OK.value()).setMessage("Room Mapped").setData(branchRepo.save(branch)), HttpStatus.OK);
 }
 
 // addNewAmbulanceToExistingBranch
 @Transactional
 public ResponseEntity<ResponseStructure<Branch>> addNewAmbulanceToExistingBranch(int branchId, Ambulance newAmbulance) {
     Branch branch = branchRepo.findById(branchId).orElseThrow(() -> new BranchIdNotFound());
     
     branch.getAmbulance().add(newAmbulance);
     
     return new ResponseEntity<>(
             new ResponseStructure<Branch>()
                 .setStatusCode(HttpStatus.CREATED.value())
                 .setMessage("Successfully created and mapped new Ambulance to Branch")
                 .setData(branchRepo.save(branch)), HttpStatus.CREATED);
 }
 
 // FETCH ALL BRANCHES
 public List<Branch> fetchAllBranch() {
     return branchRepo.findAll();
 }
 
}