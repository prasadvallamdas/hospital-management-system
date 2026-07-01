//package com.project.hospital_management_system.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import com.project.hospital_management_system.dao.PrescriptionDao;
//import com.project.hospital_management_system.entity.Prescription;
//import com.project.hospital_management_system.exception.PrescriptionIdNotFound;
//import com.project.hospital_management_system.util.ResponseStructure;
//
//@Service
//public class PrescriptionService {
//
//	@Autowired
//	PrescriptionDao prescriptionDao;
//	
//	public ResponseEntity<ResponseStructure<Prescription>> savePrescription(Prescription prescription) {
//		if(prescription !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Prescription>()
//						.setStatusCode(HttpStatus.CREATED.value())
//						.setMessage("Successfully Prescription created in DB")
//						.setData(prescriptionDao.savePrescription(prescription)), 
//					HttpStatus.CREATED);
//		} else {
//			throw new PrescriptionIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Prescription>> fetchPrescriptionById(int prescriptionId) {
//		Prescription prescription = prescriptionDao.fetchPrescriptionById(prescriptionId);
//		if(prescription !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Prescription>()
//						.setStatusCode(HttpStatus.FOUND.value())
//						.setMessage("Successfully Prescription fetched in DB")
//						.setData(prescription), 
//					HttpStatus.FOUND);
//		} else {
//			throw new PrescriptionIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Prescription>> deletePrescriptionById(int prescriptionId) {
//		Prescription prescription = prescriptionDao.fetchPrescriptionById(prescriptionId);
//		if(prescription !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Prescription>()
//						.setStatusCode(HttpStatus.OK.value())
//						.setMessage("Successfully Prescription deleted in DB")
//						.setData(prescriptionDao.deletePrescriptionById(prescriptionId)), 
//					HttpStatus.OK);
//		} else {
//			throw new PrescriptionIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Prescription>> updatePrescriptionById(int oldPrescriptionId,Prescription newPrescription) {
//		Prescription prescription = prescriptionDao.fetchPrescriptionById(oldPrescriptionId);
//		if(prescription !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Prescription>()
//						.setStatusCode(HttpStatus.OK.value())
//						.setMessage("Successfully Prescription updated in DB")
//						.setData(prescriptionDao.updatePrescriptionById(oldPrescriptionId,newPrescription)), 
//					HttpStatus.OK);
//		} else {
//			throw new PrescriptionIdNotFound();
//		}
//	}
//	
//	public List<Prescription> fetchAllPrescription(){
//		return prescriptionDao.fetchAllPrescription(); 
//	}
//}



package com.project.hospital_management_system.service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.project.hospital_management_system.repo.AppointmentRepo;
import com.project.hospital_management_system.repo.PrescriptionRepo;
import com.project.hospital_management_system.entity.Appointment;
import com.project.hospital_management_system.entity.Prescription;
import com.project.hospital_management_system.enums.AppointmentStatus;
import com.project.hospital_management_system.exception.AppointmentIdNotFound;
import com.project.hospital_management_system.exception.InvalidAppointmentStateException;
import com.project.hospital_management_system.exception.PrescriptionIdNotFound;
import com.project.hospital_management_system.util.ResponseStructure;

import jakarta.transaction.Transactional;

@Service
public class PrescriptionService {

    @Autowired 
    private PrescriptionRepo prescriptionRepo;
    
    @Autowired
    private AppointmentRepo appointmentRepo;
    
    // SAVE PRESCRIPTION
    public ResponseEntity<ResponseStructure<Prescription>> savePrescription(Prescription prescription) {
        return new ResponseEntity<>(
                new ResponseStructure<Prescription>()
                    .setStatusCode(HttpStatus.CREATED.value())
                    .setMessage("Successfully Prescription created")
                    .setData(prescriptionRepo.save(prescription)), 
                HttpStatus.CREATED);
    }
    
    // FETCH PRESCRIPTION
    public ResponseEntity<ResponseStructure<Prescription>> fetchPrescriptionById(int prescriptionId) {
        return new ResponseEntity<>(
                new ResponseStructure<Prescription>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully Prescription fetched")
                    .setData(prescriptionRepo.findById(prescriptionId).orElseThrow(() -> new PrescriptionIdNotFound())), 
                HttpStatus.OK);
    }
    
    // DELETE PRESCRIPTION
    public ResponseEntity<ResponseStructure<Prescription>> deletePrescriptionById(int prescriptionId) {
        Prescription prescription = prescriptionRepo.findById(prescriptionId).orElseThrow(() -> new PrescriptionIdNotFound());
        prescriptionRepo.delete(prescription);
        
        return new ResponseEntity<>(
                new ResponseStructure<Prescription>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully Prescription deleted")
                    .setData(prescription), 
                HttpStatus.OK);
    }
    
    // UPDATE PRESCRIPTION
    public ResponseEntity<ResponseStructure<Prescription>> updatePrescriptionById(int prescriptionId, Prescription updatedPrescription) {
        Prescription existingPrescription = prescriptionRepo.findById(prescriptionId).orElseThrow(() -> new PrescriptionIdNotFound());
        
        existingPrescription.setPrescriptionName(updatedPrescription.getPrescriptionName());
        existingPrescription.setPrescriptionType(updatedPrescription.getPrescriptionType());
        existingPrescription.setPrescriptionDate(updatedPrescription.getPrescriptionDate());
        existingPrescription.setPrescriptionUsage(updatedPrescription.getPrescriptionUsage());
        existingPrescription.setMedicinePrice(updatedPrescription.getMedicinePrice());
        
        return new ResponseEntity<>(
                new ResponseStructure<Prescription>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully Prescription updated")
                    .setData(prescriptionRepo.save(existingPrescription)), 
                HttpStatus.OK);
    }
    
    // GENERATE PRESCRIPTION
    @Transactional
    public ResponseEntity<ResponseStructure<Prescription>> generatePrescription(int appointmentId, Prescription prescription) {
        
        // 1. Fetch the Appointment
        Appointment appointment = appointmentRepo.findById(appointmentId)
                .orElseThrow(() -> new AppointmentIdNotFound());

        // 2. The Clinical Safety Check
        if (appointment.getStatus() != AppointmentStatus.APPROVED && appointment.getStatus() != AppointmentStatus.IN_PROGRESS) {
            throw new InvalidAppointmentStateException("Cannot write a prescription. Appointment status is currently: " + appointment.getStatus());
        }

        // 3. Auto-set the date if the doctor didn't provide it
        if(prescription.getPrescriptionDate() == null) {
            prescription.setPrescriptionDate(LocalDate.now());
        }

        // 4. Link them together
        prescription.setAppointment(appointment);
        appointment.setPrescription(prescription);

        // 5. Auto-Complete the Appointment
        appointment.setStatus(AppointmentStatus.COMPLETED);

        // 6. Save
        Prescription savedPrescription = prescriptionRepo.save(prescription);

        return new ResponseEntity<>(
                new ResponseStructure<Prescription>()
                        .setStatusCode(HttpStatus.CREATED.value())
                        .setMessage("Prescription generated. Appointment automatically marked as COMPLETED.")
                        .setData(savedPrescription),
                HttpStatus.CREATED);
    }
    
    // FETCHALL PRESCRIPTION
    public List<Prescription> fetchAllPrescription() {
        return prescriptionRepo.findAll(); 
    }
}