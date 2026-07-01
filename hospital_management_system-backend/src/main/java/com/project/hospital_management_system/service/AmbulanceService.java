//package com.project.hospital_management_system.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import com.project.hospital_management_system.dao.AmbulanceDao;
//import com.project.hospital_management_system.entity.Ambulance;
//import com.project.hospital_management_system.exception.AmbulanceIdNotFound;
//import com.project.hospital_management_system.util.ResponseStructure;
//
//@Service
//public class AmbulanceService {
//
//	@Autowired
//	AmbulanceDao ambulanceDao;
//	
//	@Autowired
//	ResponseStructure<Ambulance> responseStructure;
//	
//	public ResponseEntity<ResponseStructure<Ambulance>> saveAmbulance(Ambulance ambulance) {
//		if(ambulance != null) {
//			if(ambulance.getAmbulanceStatus() == null || ambulance.getAmbulanceStatus().isEmpty()) {
//				ambulance.setAmbulanceStatus("AVAILABLE");
//			}
//			responseStructure.setStatusCode(HttpStatus.CREATED.value());
//			responseStructure.setMessage("Successfully Ambulance created in DB");
//			responseStructure.setData(ambulanceDao.saveAmbulance(ambulance));
//			return new ResponseEntity<ResponseStructure<Ambulance>>(responseStructure,HttpStatus.CREATED);
//		} else {
//			throw new AmbulanceIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Ambulance>> fetchAmbulanceById(int ambulanceId) {
//		Ambulance ambulance = ambulanceDao.fetchAmbulanceById(ambulanceId);
//		if(ambulance != null) {
//			responseStructure.setStatusCode(HttpStatus.FOUND.value());
//			responseStructure.setMessage("Successfully Ambulance fetched in DB");
//			responseStructure.setData(ambulanceDao.fetchAmbulanceById(ambulanceId));
//			return new ResponseEntity<ResponseStructure<Ambulance>>(responseStructure,HttpStatus.FOUND);
//		} else {
//			throw new AmbulanceIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Ambulance>> deleteAmbulanceById(int ambulanceId) {
//		Ambulance ambulance = ambulanceDao.fetchAmbulanceById(ambulanceId);
//		if(ambulance != null) {
//			responseStructure.setStatusCode(HttpStatus.OK.value());
//			responseStructure.setMessage("Successfully Ambulance deleted in DB");
//			responseStructure.setData(ambulanceDao.deleteAmbulanceById(ambulanceId));
//			return new ResponseEntity<ResponseStructure<Ambulance>>(responseStructure,HttpStatus.OK);
//		} else {
//			throw new AmbulanceIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Ambulance>> updateAmbulanceById(int oldAmbulanceId, Ambulance newAmbulance) {
//		Ambulance ambulance = ambulanceDao.fetchAmbulanceById(oldAmbulanceId);
//		if(ambulance != null) {
//			if(newAmbulance.getAmbulanceStatus() == null || newAmbulance.getAmbulanceStatus().isEmpty()) {
//				newAmbulance.setAmbulanceStatus(ambulance.getAmbulanceStatus());
//			}
//			responseStructure.setStatusCode(HttpStatus.OK.value());
//			responseStructure.setMessage("Successfully Ambulance updated in DB");
//			responseStructure.setData(ambulanceDao.updateAmbulancebyId(oldAmbulanceId, newAmbulance));
//			return new ResponseEntity<ResponseStructure<Ambulance>>(responseStructure, HttpStatus.OK);
//		} else {
//			throw new AmbulanceIdNotFound();
//		}
//	}
//	
//	public List<Ambulance> fetchAllAmbulance(){
//		return ambulanceDao.fetchAllAmbulance();
//	}
//}


package com.project.hospital_management_system.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.project.hospital_management_system.repo.AmbulanceRepo;
import com.project.hospital_management_system.entity.Ambulance;
import com.project.hospital_management_system.enums.AmbulanceStatus;
import com.project.hospital_management_system.exception.AmbulanceIdNotFound;
import com.project.hospital_management_system.util.ResponseStructure;

@Service
public class AmbulanceService {

    @Autowired 
    private AmbulanceRepo ambulanceRepo;

    // SAVE AMBULANCE
    public ResponseEntity<ResponseStructure<Ambulance>> saveAmbulance(Ambulance ambulance) {
        // Updated to use the Enum type for safety
        if (ambulance.getAmbulanceStatus() == null) {
            ambulance.setAmbulanceStatus(AmbulanceStatus.AVAILABLE);
        }

        Ambulance savedAmbulance = ambulanceRepo.save(ambulance);
        
        ResponseStructure<Ambulance> structure = new ResponseStructure<Ambulance>();
        structure.setStatusCode(HttpStatus.CREATED.value());
        structure.setMessage("Succesfully Ambulance created");
        structure.setData(savedAmbulance);
        
        return new ResponseEntity<>(structure,HttpStatus.CREATED);
    }

    // FETCH AMBULANCE
    public ResponseEntity<ResponseStructure<Ambulance>> fetchAmbulanceById(int ambulanceId) {
        Ambulance ambulance = ambulanceRepo.findById(ambulanceId).orElseThrow(() -> new AmbulanceIdNotFound());
        
        return new ResponseEntity<>(
                new ResponseStructure<Ambulance>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Successfully Ambulance fetched")
                        .setData(ambulance),
                HttpStatus.OK);
    }

    // DELETE AMBULANCE
    public ResponseEntity<ResponseStructure<Ambulance>> deleteAmbulanceById(int ambulanceId) {
        Ambulance ambulance = ambulanceRepo.findById(ambulanceId).orElseThrow(() -> new AmbulanceIdNotFound());
        
        ambulanceRepo.delete(ambulance);
        
        return new ResponseEntity<>(
                new ResponseStructure<Ambulance>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Successfully Ambulance deleted")
                        .setData(ambulance),
                HttpStatus.OK);
    }

    // UPDATE AMBULANCE
    public ResponseEntity<ResponseStructure<Ambulance>> updateAmbulanceById(int ambulanceId, Ambulance updatedAmbulance) {
        Ambulance existingAmbulance = ambulanceRepo.findById(ambulanceId).orElseThrow(() -> new AmbulanceIdNotFound());

        existingAmbulance.setAmbulanceNumber(updatedAmbulance.getAmbulanceNumber());
        existingAmbulance.setAmbulanceBrand(updatedAmbulance.getAmbulanceBrand());
        existingAmbulance.setAmbulanceTopSpeed(updatedAmbulance.getAmbulanceTopSpeed());
        existingAmbulance.setAmbulanceMileage(updatedAmbulance.getAmbulanceMileage());

        // Only update status if the payload explicitly provides a new one
        if (updatedAmbulance.getAmbulanceStatus() != null) {
            existingAmbulance.setAmbulanceStatus(updatedAmbulance.getAmbulanceStatus());
        }

        return new ResponseEntity<>(
                new ResponseStructure<Ambulance>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Successfully Ambulance updated")
                        .setData(ambulanceRepo.save(existingAmbulance)),
                HttpStatus.OK);
    }

    // FETCHALL AMBULANCE
    public List<Ambulance> fetchAllAmbulance() {
        return ambulanceRepo.findAll();
    }
}