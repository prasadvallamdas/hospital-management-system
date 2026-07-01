package com.project.hospital_management_system.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project.hospital_management_system.entity.Address;
import com.project.hospital_management_system.service.AddressService;
import com.project.hospital_management_system.util.ResponseStructure;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/v1/addresses")
@CrossOrigin(origins = "http://localhost:3000")
@SecurityRequirement(name = "bearerAuth")
public class AddressController {

	@Autowired
	AddressService addressService;
	
	// SAVE ADDRESS
	@Operation(summary = "Save Address")
	@ApiResponses(value = { 
	    @ApiResponse(responseCode = "201", description = "Successfully address data saved"),
	    @ApiResponse(responseCode = "400", description = "Invalid details given, enter valid details") 
	})
	@PostMapping
	public ResponseEntity<ResponseStructure<Address>> saveAddress(@RequestBody Address address) {
		return addressService.saveAddress(address);
	}
	
	// FETCH ADDRESS
	@Operation(summary = "Fetch Address", description = "API to fetch the Address")
	@ApiResponses(value = { 
			@ApiResponse(responseCode = "302", description = "Address successfully fetched"),
			@ApiResponse(responseCode = "404", description = "Address not fetched in database") })
	@GetMapping("/{addressId}")
	public ResponseEntity<ResponseStructure<Address>> fetchAddressById(@PathVariable int addressId) {
		return addressService.fetchAddressById(addressId);
	}
	
	// DELETE ADDRESS 
	@Operation(summary = "Delete Address", description = "API to delete the Address")
	@ApiResponses(value = { 
			@ApiResponse(responseCode = "200", description = "Address successfully deleted"),
			@ApiResponse(responseCode = "404", description = "Address not deleted in database") })
	@DeleteMapping("/{addressId}")
	public ResponseEntity<ResponseStructure<Address>> deleteAddressById(@PathVariable int addressId) {
		return addressService.deleteAddressById(addressId);
	}
	
	// UPDATE ADDRESS
	@Operation(summary = "Update Address", description = "API to update the Address")
	@ApiResponses(value = { 
			@ApiResponse(responseCode = "200", description = "Address successfully updated"),
			@ApiResponse(responseCode = "404", description = "Address not updated in database") })
	@PutMapping("/{addressId}")
	public ResponseEntity<ResponseStructure<Address>> updateAddressById(@PathVariable int addressId, 
		// Changed from @RequestParam to @PathVariable
			@RequestBody Address updatedAddress) {
		return addressService.updateAddressById(addressId, updatedAddress);
	}
	
	// FETCHALL ADDRESS
	@Operation(summary = "Fetch All Addresses")
    @ApiResponses(value = { 
    		@ApiResponse(responseCode = "200", description = "Addresses retrieved from database") })
    		@ApiResponse(responseCode = "404", description = "Addresses not retrieved from database") 
    @GetMapping
    public List<Address> fetchAllAddress() { 
        return addressService.fetchAllAddress(); 
    }
}