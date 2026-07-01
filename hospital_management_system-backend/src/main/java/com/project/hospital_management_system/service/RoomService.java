package com.project.hospital_management_system.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import com.project.hospital_management_system.dao.RoomDao;
//import com.project.hospital_management_system.entity.Room;
//import com.project.hospital_management_system.exception.RoomIdNotFound;
//import com.project.hospital_management_system.util.ResponseStructure;
//
//@Service
//public class RoomService {
//
//	@Autowired
//	RoomDao roomDao;
//	
//	public ResponseEntity<ResponseStructure<Room>> saveRoom(Room room) {
//		if(room !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Room>()
//						.setStatusCode(HttpStatus.CREATED.value())
//						.setMessage("Successfully Room created in DB")
//						.setData(roomDao.saveRoom(room)), 
//					HttpStatus.CREATED);
//		} else {
//			throw new RoomIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Room>> fetchRoomById(int roomId) {
//		Room room = roomDao.fetchRoomById(roomId);
//		if(room !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Room>()
//						.setStatusCode(HttpStatus.FOUND.value())
//						.setMessage("Successfully Room fetched in DB")
//						.setData(room), 
//					HttpStatus.FOUND);
//		} else {
//			throw new RoomIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Room>> deleteRoomById(int roomId) {
//		Room room = roomDao.fetchRoomById(roomId);
//		if(room !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Room>()
//						.setStatusCode(HttpStatus.OK.value())
//						.setMessage("Successfully Room deleted in DB")
//						.setData(roomDao.deleteRoomById(roomId)), 
//					HttpStatus.OK);
//		} else {
//			throw new RoomIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Room>> updateRoomById(int oldRoomId,Room newRoom) {
//		Room room = roomDao.fetchRoomById(oldRoomId);
//		if(room !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Room>()
//						.setStatusCode(HttpStatus.OK.value())
//						.setMessage("Successfully Room updated in DB")
//						.setData(roomDao.updateRoomById(oldRoomId,newRoom)), 
//					HttpStatus.OK);
//		} else {
//			throw new RoomIdNotFound();
//		}
//	}
//	
//	public List<Room> fetchAllRoom(){
//		return roomDao.fetchAllRoom(); 
//	}
//}

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.project.hospital_management_system.repo.RoomRepo;
import com.project.hospital_management_system.entity.Room;
import com.project.hospital_management_system.exception.RoomIdNotFound;
import com.project.hospital_management_system.util.ResponseStructure;

@Service
public class RoomService {

 @Autowired 
 private RoomRepo roomRepo;
 
 // SAVE ROOM 
 public ResponseEntity<ResponseStructure<Room>> saveRoom(Room room) {
     return new ResponseEntity<>(
             new ResponseStructure<Room>()
                     .setStatusCode(HttpStatus.CREATED.value())
                     .setMessage("Successfully Room created")
                     .setData(roomRepo.save(room)), 
             HttpStatus.CREATED);
 }
 
 // FETCH ROOM
 public ResponseEntity<ResponseStructure<Room>> fetchRoomById(int roomId) {
     Room room = roomRepo.findById(roomId).orElseThrow(() -> new RoomIdNotFound());
     return new ResponseEntity<>(
             new ResponseStructure<Room>()
                     .setStatusCode(HttpStatus.OK.value()) // Using standard 200 OK
                     .setMessage("Successfully Room fetched")
                     .setData(room), 
             HttpStatus.OK);
 }
 
 // DELETE ROOM
 public ResponseEntity<ResponseStructure<Room>> deleteRoomById(int roomId) {
     Room room = roomRepo.findById(roomId).orElseThrow(() -> new RoomIdNotFound());
     roomRepo.delete(room);
     return new ResponseEntity<>(
             new ResponseStructure<Room>()
                     .setStatusCode(HttpStatus.OK.value())
                     .setMessage("Successfully Room deleted")
                     .setData(room), // Returning the deleted object is good API practice
             HttpStatus.OK);
 }
 
 // UPDATE ROOM
 public ResponseEntity<ResponseStructure<Room>> updateRoomById(int roomId, Room updatedRoom) {
     Room existingRoom = roomRepo.findById(roomId).orElseThrow(() -> new RoomIdNotFound());
     
     existingRoom.setRoomCost(updatedRoom.getRoomCost());
     existingRoom.setOccupiedBeds(updatedRoom.getOccupiedBeds());
     // ... set other fields ...
     
     return new ResponseEntity<>(
             new ResponseStructure<Room>()
                     .setStatusCode(HttpStatus.OK.value())
                     .setMessage("Successfully Room updated")
                     .setData(roomRepo.save(existingRoom)), 
             HttpStatus.OK);
 }
 
 // FETCHALL ROOMS
 public List<Room> fetchAllRoom() {
     return roomRepo.findAll(); 
 }
 
 // ALLOATE BED
 public ResponseEntity<ResponseStructure<Room>> allocateBed(int roomId) {
	    // 1. Fetch the room or throw a 404
	    Room room = roomRepo.findById(roomId)
	            .orElseThrow(() -> new RuntimeException("Room not found with ID: " + roomId));

	    // 2. Validate capacity ceiling
	    if (room.getOccupiedBeds() >= room.getTotalNoOfBeds()) {
	        throw new RuntimeException("Allocation failed: Room " + room.getRoomNumber() + " is completely full!");
	    }

	    // 3. Increment the manual counter
	    room.setOccupiedBeds(room.getOccupiedBeds() + 1);

	    // 4. CRITICAL: Commit the +1 change to MySQL
	    Room savedRoom = roomRepo.save(room);

	    // 5. Wrap and return to Postman
	    ResponseStructure<Room> structure = new ResponseStructure<>();
	    structure.setStatusCode(HttpStatus.OK.value());
	    structure.setMessage("Bed successfully allocated");
	    structure.setData(savedRoom);

	    return new ResponseEntity<>(structure, HttpStatus.OK);
	}
 
}