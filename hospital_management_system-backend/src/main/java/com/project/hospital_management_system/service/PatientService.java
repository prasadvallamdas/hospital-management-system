package com.project.hospital_management_system.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.hospital_management_system.repo.BranchRepo;
import com.project.hospital_management_system.repo.DoctorRepo;
import com.project.hospital_management_system.repo.PatientRepo;
import com.project.hospital_management_system.repo.PaymentRepo;
import com.project.hospital_management_system.repo.PrescriptionRepo;
import com.project.hospital_management_system.repo.RoomRepo;
import com.project.hospital_management_system.dto.response.PatientResponse;
import com.project.hospital_management_system.entity.Branch;
import com.project.hospital_management_system.entity.Doctor;
import com.project.hospital_management_system.entity.Patient;
import com.project.hospital_management_system.entity.Payment;
import com.project.hospital_management_system.entity.Prescription;
import com.project.hospital_management_system.entity.Room;
import com.project.hospital_management_system.exception.PatientIdNotFound;
import com.project.hospital_management_system.exception.PaymentIdNotFound;
import com.project.hospital_management_system.exception.PrescriptionIdNotFound;
import com.project.hospital_management_system.util.ResponseStructure;

@Service
public class PatientService {

    @Autowired
    private PatientRepo patientRepo;
    
    @Autowired
    private BranchRepo branchRepo;
    
    @Autowired
    private DoctorRepo doctorRepo;
    
    @Autowired
    PrescriptionRepo prescriptionRepo;
    
    @Autowired
    PaymentRepo paymentRepo;
    
    @Autowired
    RoomRepo roomRepo;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
   
//    public ResponseEntity<ResponseStructure<Patient>> savePatient(Patient patient) {
//        
//        autoAssignRoom(patient); 
//        
//        patient.setpassword(passwordEncoder.encode(patient.getpassword()));
//        
//        // Saving the patient (Response will be automatically get "ASSIGNED" or "NOT_ASSIGNED")
//        Patient savedPatient = patientRepo.save(patient);
//        
//        return new ResponseEntity<>(
//                new ResponseStructure<Patient>()
//                        .setStatusCode(HttpStatus.CREATED.value())
//                        .setMessage("Patient registered and room status calculated.")
//                        .setData(savedPatient),
//                HttpStatus.CREATED);
//    }

    // SAVE PATIENT
    public ResponseEntity<ResponseStructure<PatientResponse>> savePatient(Patient patient) {
        
        // 1. Validation: Ensure password isn't null before encoding
        if (patient.getPatientPassword() == null) {
            throw new RuntimeException("Password cannot be empty!");
        }

        // 2. Encode the password using the field name 'password'
        patient.setPatientPassword(passwordEncoder.encode(patient.getPatientPassword()));
        
        autoAssignRoom(patient);
        Patient savedPatient = patientRepo.save(patient);
        
        // 3. Map to DTO
        PatientResponse response = new PatientResponse();
        response.setPatientId(savedPatient.getPatientId());
        response.setPatientName(savedPatient.getPatientName());
        response.setPatientEmail(savedPatient.getPatientEmail());
        
        // 4. Return the structure with 201 Created
        ResponseStructure<PatientResponse> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.CREATED.value());
        structure.setMessage("Patient registered successfully.");
        structure.setData(response);
        
        return new ResponseEntity<>(structure, HttpStatus.CREATED);
    }
    
    // FETCH PATIENT
    public ResponseEntity<ResponseStructure<Patient>> fetchPatientById(int patientId) {
        Patient patient = patientRepo.findById(patientId).orElseThrow(() -> new PatientIdNotFound());
        return new ResponseEntity<>(
                new ResponseStructure<Patient>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Successfully Patient fetched")
                        .setData(patient), 
                HttpStatus.OK);
    }

    // DELETE PATIENT
    public ResponseEntity<ResponseStructure<Patient>> deletePatientById(int patientId) {
        Patient patient = patientRepo.findById(patientId).orElseThrow(() -> new PatientIdNotFound());
        patientRepo.delete(patient);
        return new ResponseEntity<>(
                new ResponseStructure<Patient>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Successfully Patient deleted")
                        .setData(patient), 
                HttpStatus.OK);
    }
    
    // UPDATE PATIENT
    public ResponseEntity<ResponseStructure<Patient>> updatePatientById(int oldPatientId, Patient newPatient) {
        Patient existingPatient = patientRepo.findById(oldPatientId).orElseThrow(() -> new PatientIdNotFound());
        
        // Map updated fields here (or use MapStruct in the future)
        existingPatient.setPatientName(newPatient.getPatientName());
        existingPatient.setPatientPhone(newPatient.getPatientPhone());
        // ... set other fields ...
        
        return new ResponseEntity<>(
                new ResponseStructure<Patient>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Successfully Patient updated")
                        .setData(patientRepo.save(existingPatient)), 
                HttpStatus.OK);
    }

    // addNewPrescriptionToExistingPatient
    @Transactional
    public ResponseEntity<ResponseStructure<Patient>> addNewPrescriptionToExistingPatient(int patientId, Prescription newPrescription) {
        
        // 1. Fetch the existing patient
        Patient patient = patientRepo.findById(patientId).orElseThrow(() -> new PatientIdNotFound());

        // 2. Add the brand new prescription to the patient's medical history
        patient.getPrescription().add(newPrescription);

        // 3. Save the patient (which will cascade and save the new prescription) and return
        return new ResponseEntity<>(
                new ResponseStructure<Patient>()
                        .setStatusCode(HttpStatus.CREATED.value())
                        .setMessage("Successfully created and mapped new Prescription to Patient")
                        .setData(patientRepo.save(patient)), 
                HttpStatus.CREATED);
    }

    // fetchAllPatientPaginated
    public ResponseEntity<ResponseStructure<Page<Patient>>> fetchAllPatientPaginated(int pageNumber, int pageSize) {
        // Built-in Paging from Spring Data JPA
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by("createdAt").descending());
        return new ResponseEntity<>(
                new ResponseStructure<Page<Patient>>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Successfully fetched paginated patients")
                        .setData(patientRepo.findAll(pageable)), 
                HttpStatus.OK);
    }

    // addExistingPatientToExistingPayment
    @Transactional
    public ResponseEntity<ResponseStructure<Patient>> addExistingPatientToExistingPayment(int patientId, int paymentId) {
        
        // 1. Fetch both entities cleanly using the Repositories
        Patient patient = patientRepo.findById(patientId).orElseThrow(() -> new PatientIdNotFound());
        Payment payment = paymentRepo.findById(paymentId).orElseThrow(() -> new PaymentIdNotFound());

        // 2. Add the payment to the patient's billing history
        patient.getPayments().add(payment);

        // 3. Save and return using the inline ResponseStructure
        return new ResponseEntity<>(
                new ResponseStructure<Patient>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Successfully linked existing Payment to Patient")
                        .setData(patientRepo.save(patient)), 
                HttpStatus.OK);
    }

    // addExistingPatientToExistingPrescription
    @Transactional
    public ResponseEntity<ResponseStructure<Patient>> addExistingPatientToExistingPrescription(int patientId, int prescriptionId) {
        
        // 1. Fetch both entities
        Patient patient = patientRepo.findById(patientId).orElseThrow(() -> new PatientIdNotFound());
        Prescription prescription = prescriptionRepo.findById(prescriptionId).orElseThrow(() -> new PrescriptionIdNotFound());

        // 2. Add the prescription to the patient's medical history
        patient.getPrescription().add(prescription);

        // 3. Save and return
        return new ResponseEntity<>(
                new ResponseStructure<Patient>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Successfully linked existing Prescription to Patient")
                        .setData(patientRepo.save(patient)), 
                HttpStatus.OK);
    }
    
    //BOOK APPOINTMENT
    @Transactional
    public ResponseEntity<ResponseStructure<Patient>> bookAppointmentRealTime(int patientId, int branchId, int doctorId, int targetRoomId) {
        Patient patient = patientRepo.findById(patientId).orElseThrow(() -> new PatientIdNotFound());
        Branch branch = branchRepo.findById(branchId).orElseThrow(() -> new RuntimeException("Branch not found"));
        Doctor doctor = doctorRepo.findById(doctorId).orElseThrow(() -> new RuntimeException("Doctor not found"));
        
        Room targetRoom = null;
        if(branch.getRoom() != null) {
            for(Room r : branch.getRoom()) {
                if(r.getRoomId() == targetRoomId) {
                    targetRoom = r; break;
                }
            }
        }
        
        if(doctor.isAvailable() && targetRoom != null && targetRoom.getOccupiedBeds() < targetRoom.getTotalNoOfBeds()) {
            targetRoom.setOccupiedBeds(targetRoom.getOccupiedBeds() + 1);
            patient.setAssignedRoomDetails("Room No: " + targetRoom.getRoomNumber());
            patient.setStatus(com.project.hospital_management_system.enums.PatientStatus.ADMITTED);
            
            if(patient.getPayments() == null || patient.getPayments().isEmpty()) {
                Payment initialBill = new Payment();
                initialBill.setPaymentName("Intake Room Cost Allocation");
                initialBill.setPaymentAmount(targetRoom.getRoomCost());
                patient.getPayments().add(initialBill);
            }
            
            branchRepo.save(branch); // Save branch to cascade room updates
            return new ResponseEntity<>(
                    new ResponseStructure<Patient>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("SUCCESS NOTICE: Appointment locked and room assigned.")
                        .setData(patientRepo.save(patient)), 
                    HttpStatus.OK);
        } else {
            // Ambulance routing logic remains identical here...
            return new ResponseEntity<>(
                    new ResponseStructure<Patient>()
                        .setStatusCode(HttpStatus.SERVICE_UNAVAILABLE.value())
                        .setMessage("CAPACITY FAILURE EXHAUSTION.")
                        .setData(patient), 
                    HttpStatus.SERVICE_UNAVAILABLE);
        }
    }
    
    //ASSIGN ROOM
    public void autoAssignRoom(Patient patient) {
        
        // 1. Fetch every room in the hospital
        List<Room> allRooms = roomRepo.findAll();
        boolean isBedFound = false;

        // 2. Hunt for an empty bed
        for (Room room : allRooms) {
            
            // Check if the room has at least one empty bed
            if (room.getOccupiedBeds() < room.getTotalNoOfBeds()) {
                
                // BED FOUND! 
                // Update the Patient's string (Bonus: Let's attach the Room ID so they know where to go!)
                patient.setAssignedRoomDetails("ASSIGNED_TO_ROOM_" + room.getRoomId());
                
                // Increase the room's occupied count so the next patient doesn't steal this bed
                room.setOccupiedBeds(room.getOccupiedBeds() + 1);
                
                // Save the updated room capacity to the database
                roomRepo.save(room);
                
                isBedFound = true;
                break; // Stop the loop! We don't need to look at any more rooms.
            }
        }

        // 3. If the loop finishes and every single room is full
        if (!isBedFound) {
            patient.setAssignedRoomDetails("NOT_ASSIGNED_HOSPITAL_FULL");
        }
    }
    
    //FETCHALL PATIENTS
//    public List<Patient> fetchAllPatient() {
//        return patientRepo.findAll();
//    }
    
    // FETCH ALL PATIENTS (PAGINATED - ENTERPRISE STANDARD)
    public ResponseEntity<ResponseStructure<Page<Patient>>> fetchAllPatient(int pageNumber, int pageSize) {
        
        // Creating the Pageable object
        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        // Fetching the paginated data directly from the repo
        Page<Patient> patientPage = patientRepo.findAll(pageable);

        // Wrapping the result in my custom ResponseStructure
        return new ResponseEntity<>(
                new ResponseStructure<Page<Patient>>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Paginated patient list retrieved successfully.")
                        .setData(patientPage),
                HttpStatus.OK);
    }
}