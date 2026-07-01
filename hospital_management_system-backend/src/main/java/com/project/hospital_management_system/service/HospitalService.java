//package com.project.hospital_management_system.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import com.project.hospital_management_system.dao.HospitalDao;
//import com.project.hospital_management_system.entity.Branch;
//import com.project.hospital_management_system.entity.Hospital;
//import com.project.hospital_management_system.exception.HospitalIdNotFound;
//import com.project.hospital_management_system.util.ResponseStructure;
//
//@Service
//public class HospitalService {
//
//	@Autowired
//	HospitalDao hospitalDao;
//	
//	public ResponseEntity<ResponseStructure<Hospital>> saveHospital(Hospital hospital) {
//		if(hospital !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Hospital>()
//						.setStatusCode(HttpStatus.CREATED.value())
//						.setMessage("Successfully Hospital created in DB")
//						.setData(hospitalDao.saveHospital(hospital)), 
//					HttpStatus.CREATED);
//		} else {
//			throw new HospitalIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Hospital>> fetchHospitalById(int hospitalId) {
//		Hospital hospital = hospitalDao.fetchHospitalById(hospitalId);
//		if(hospital !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Hospital>()
//						.setStatusCode(HttpStatus.FOUND.value())
//						.setMessage("Successfully Hospital fetched in DB")
//						.setData(hospital), 
//					HttpStatus.FOUND);
//		}
//		else {
//			throw new HospitalIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Hospital>> deleteHospitalById(int hospitalId) {
//		Hospital hospital = hospitalDao.fetchHospitalById(hospitalId);
//		if(hospital !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Hospital>()
//						.setStatusCode(HttpStatus.OK.value())
//						.setMessage("Successfully Hospital deleted in DB")
//						.setData(hospitalDao.deleteHospitalById(hospitalId)), 
//					HttpStatus.OK);
//		} else {
//			throw new HospitalIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Hospital>> updateHospitalById(int oldHospitalId, Hospital newHospital) {
//		Hospital hospital = hospitalDao.fetchHospitalById(oldHospitalId);
//		if(hospital !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Hospital>()
//						.setStatusCode(HttpStatus.OK.value())
//						.setMessage("Successfully Hospital updated in DB")
//						.setData(hospitalDao.updateHospitalById(oldHospitalId, newHospital)), 
//					HttpStatus.OK);
//		} else {
//			throw new HospitalIdNotFound();
//		}
//	}
//	
//	public List<Hospital> fetchAllHospital(){
//		return hospitalDao.fetchAllHospital(); 
//	}
//	
//	public ResponseEntity<ResponseStructure<Hospital>> addExistingHospitalToExistingBranch(int hospitalId,int branchId) {
//		Hospital hospital = hospitalDao.fetchHospitalById(hospitalId);
//		if(hospital !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Hospital>()
//						.setStatusCode(HttpStatus.OK.value())
//						.setMessage("Successfully added existing Hospital to existing Branch in DB")
//						.setData(hospitalDao.addExistingHospitalToExistingBranch(hospitalId, branchId)), 
//					HttpStatus.OK);
//		} else {
//			throw new HospitalIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Hospital>> addNewBranchToExistingHospital(int hospitalId, Branch newBranch) {
//		Hospital hospital = hospitalDao.fetchHospitalById(hospitalId);
//		if(hospital !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Hospital>()
//						.setStatusCode(HttpStatus.OK.value())
//						.setMessage("Successfully added existing Branch to existing Hospital in DB")
//						.setData(hospitalDao.addNewBranchToExistingHospital(hospitalId, newBranch)), 
//					HttpStatus.OK);
//		} else {
//			throw new HospitalIdNotFound();
//		}
//	}
//}


package com.project.hospital_management_system.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.hospital_management_system.repo.HospitalRepo;
import com.project.hospital_management_system.repo.BranchRepo;
import com.project.hospital_management_system.entity.Branch;
import com.project.hospital_management_system.entity.Hospital;
import com.project.hospital_management_system.exception.HospitalIdNotFound;
import com.project.hospital_management_system.util.ResponseStructure;

@Service
public class HospitalService {

    @Autowired private HospitalRepo hospitalRepo;
    @Autowired private BranchRepo branchRepo;
    
    // SAVE HOSPITAL
    public ResponseEntity<ResponseStructure<Hospital>> saveHospital(Hospital hospital) {
        return new ResponseEntity<>(
                new ResponseStructure<Hospital>()
                    .setStatusCode(HttpStatus.CREATED.value())
                    .setMessage("Successfully Hospital created")
                    .setData(hospitalRepo.save(hospital)), 
                HttpStatus.CREATED);
    }
    
    // FETCH HOSPITAL
    public ResponseEntity<ResponseStructure<Hospital>> fetchHospitalById(int hospitalId) {
        return new ResponseEntity<>(
                new ResponseStructure<Hospital>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully Hospital fetched")
                    .setData(hospitalRepo.findById(hospitalId).orElseThrow(() -> new HospitalIdNotFound())), 
                HttpStatus.OK);
    }
    
    // DELETE HOSPITAL
    public ResponseEntity<ResponseStructure<Hospital>> deleteHospitalById(int hospitalId) {
        Hospital hospital = hospitalRepo.findById(hospitalId).orElseThrow(() -> new HospitalIdNotFound());
        
        hospitalRepo.delete(hospital);
        
        return new ResponseEntity<>(
                new ResponseStructure<Hospital>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully Hospital deleted")
                    .setData(hospital), 
                HttpStatus.OK);
    }
    
    // UPDATE HOSPITAL
    public ResponseEntity<ResponseStructure<Hospital>> updateHospitalById(int oldHospitalId, Hospital newHospital) {
        Hospital existingHospital = hospitalRepo.findById(oldHospitalId).orElseThrow(() -> new HospitalIdNotFound());
        
        existingHospital.setHospitalName(newHospital.getHospitalName());
        existingHospital.setHospitalGst(newHospital.getHospitalGst());
        existingHospital.setHospitalPhone(newHospital.getHospitalPhone());
        existingHospital.setHospitalEmail(newHospital.getHospitalEmail());
        
        return new ResponseEntity<>(
                new ResponseStructure<Hospital>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully Hospital updated")
                    .setData(hospitalRepo.save(existingHospital)), 
                HttpStatus.OK);
    }
    
    // addExistingHospitalToExistingBranch
    @Transactional
    public ResponseEntity<ResponseStructure<Hospital>> addExistingHospitalToExistingBranch(int hospitalId, int branchId) {
        Hospital hospital = hospitalRepo.findById(hospitalId).orElseThrow(() -> new HospitalIdNotFound());
        Branch branch = branchRepo.findById(branchId).orElseThrow(() -> new RuntimeException("Branch not found"));
        
        // Ensure the Hospital entity has its branch list initialized: 
        // private List<Branch> branch = new ArrayList<>();
        hospital.getBranch().add(branch);
        
        return new ResponseEntity<>(
                new ResponseStructure<Hospital>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully mapped existing Branch to Hospital")
                    .setData(hospitalRepo.save(hospital)), 
                HttpStatus.OK);
    }
    
    // addNewBranchToExistingHospital
    @Transactional
    public ResponseEntity<ResponseStructure<Hospital>> addNewBranchToExistingHospital(int hospitalId, Branch newBranch) {
        Hospital hospital = hospitalRepo.findById(hospitalId).orElseThrow(() -> new HospitalIdNotFound());
        
        hospital.getBranch().add(newBranch);
        
        return new ResponseEntity<>(
                new ResponseStructure<Hospital>()
                    .setStatusCode(HttpStatus.CREATED.value())
                    .setMessage("Successfully created and mapped new Branch to Hospital")
                    .setData(hospitalRepo.save(hospital)), 
                HttpStatus.CREATED);
    }
    
    // FETCHALL HOSPITAL
    public List<Hospital> fetchAllHospital() {
        return hospitalRepo.findAll(); 
    }
}