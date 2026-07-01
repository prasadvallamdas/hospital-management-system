//package com.project.hospital_management_system.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import com.project.hospital_management_system.dao.AddressDao;
//import com.project.hospital_management_system.entity.Address;
//import com.project.hospital_management_system.exception.AddressIdNotFound;
//import com.project.hospital_management_system.util.ResponseStructure;
//
//@Service
//public class AddressService {
//	
//	@Autowired
//	ResponseStructure<Address> responseStructure;
//	
//	public ResponseEntity<ResponseStructure<Address>> saveAddress(Address address) {
//		if(address != null) {
//			responseStructure.setStatusCode(HttpStatus.CREATED.value());
//			responseStructure.setMessage("Successfully Address created in DB");
//			responseStructure.setData(addressRepo.saveAddress(address));
//			return new ResponseEntity<ResponseStructure<Address>>(responseStructure,HttpStatus.CREATED);
//		} else {
//			throw new AddressIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Address>> fetchAddressById(int addressId) {
//	    Address address = addressDao.fetchAddressById(addressId);
//	    if(address != null) {
//	        ResponseStructure<Address> response = new ResponseStructure<>(); // Create locally!
//	        response.setStatusCode(HttpStatus.OK.value()); // Use 200 OK
//	        response.setMessage("Address successfully fetched");
//	        response.setData(address);
//	        return new ResponseEntity<>(response, HttpStatus.OK);
//	    } else {
//	        throw new AddressIdNotFound("Address not found with ID: " + addressId);
//	    }
//	}
//	
//	public ResponseEntity<ResponseStructure<Address>> deleteAddressById(int addressId) {
//		Address address = addressDao.fetchAddressById(addressId);
//		if(address != null) {
//			responseStructure.setStatusCode(HttpStatus.OK.value());
//			responseStructure.setMessage("Successfully Address deleted in DB");
//			responseStructure.setData(addressDao.deleteAddressById(addressId));
//			return new ResponseEntity<ResponseStructure<Address>>(responseStructure,HttpStatus.OK);
//		} else {
//			throw new AddressIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Address>> updateAddressById(int oldAddressId,Address newAddress) {
//		Address address = addressDao.fetchAddressById(oldAddressId);
//		if(address != null) {
//			responseStructure.setStatusCode(HttpStatus.OK.value());
//			responseStructure.setMessage("Successfully Address updated in DB");
//			responseStructure.setData(addressDao.updateAddressById(oldAddressId, newAddress));
//			return new ResponseEntity<ResponseStructure<Address>>(responseStructure,HttpStatus.OK);
//		} else {
//			throw new AddressIdNotFound();
//		}
//	}
//	
//	public List<Address> fetchAllAddress(){
//		return addressDao.fetchAllAddress();
//	}
//	
//}


package com.project.hospital_management_system.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.project.hospital_management_system.repo.AddressRepo;
import com.project.hospital_management_system.entity.Address;
import com.project.hospital_management_system.exception.AddressIdNotFound;
import com.project.hospital_management_system.util.ResponseStructure;

@Service
public class AddressService {

    @Autowired 
    private AddressRepo addressRepo;

    // SAVE ADDRESS
    public ResponseEntity<ResponseStructure<Address>> saveAddress(Address address) {
        return new ResponseEntity<>(
                new ResponseStructure<Address>()
                        .setStatusCode(HttpStatus.CREATED.value())
                        .setMessage("Successfully Address created")
                        .setData(addressRepo.save(address)),
                HttpStatus.CREATED);
    }

    // FETCH ADDRESS
    public ResponseEntity<ResponseStructure<Address>> fetchAddressById(int addressId) {
        Address address = addressRepo.findById(addressId).orElseThrow(() -> new AddressIdNotFound());
        
        return new ResponseEntity<>(
                new ResponseStructure<Address>()
                        .setStatusCode(HttpStatus.OK.value()) // Standardized to 200 OK
                        .setMessage("Successfully Address fetched")
                        .setData(address),
                HttpStatus.OK);
    }

    // DELETE ADDRESS
    public ResponseEntity<ResponseStructure<Address>> deleteAddressById(int addressId) {
        Address address = addressRepo.findById(addressId).orElseThrow(() -> new AddressIdNotFound());
        
        addressRepo.delete(address);
        
        return new ResponseEntity<>(
                new ResponseStructure<Address>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Successfully Address deleted")
                        .setData(address),
                HttpStatus.OK);
    }

    // UPDATE ADDRESS
    public ResponseEntity<ResponseStructure<Address>> updateAddressById(int addressId, Address updatedAddress) {
        Address existingAddress = addressRepo.findById(addressId).orElseThrow(() -> new AddressIdNotFound());

        // Explicitly map fields to prevent overwriting the ID or auditing timestamps
        existingAddress.setAddressPlotNumber(updatedAddress.getAddressPlotNumber());
        existingAddress.setAddressPincode(updatedAddress.getAddressPincode());
        existingAddress.setAddressLandmark(updatedAddress.getAddressLandmark());
        existingAddress.setAddressCity(updatedAddress.getAddressCity());
        existingAddress.setAddressState(updatedAddress.getAddressState());

        return new ResponseEntity<>(
                new ResponseStructure<Address>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Successfully Address updated")
                        .setData(addressRepo.save(existingAddress)),
                HttpStatus.OK);
    }

    // FETCHALL ADDRESS
    public List<Address> fetchAllAddress() {
        return addressRepo.findAll();
    }
}