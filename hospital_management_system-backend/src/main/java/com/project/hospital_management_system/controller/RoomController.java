package com.project.hospital_management_system.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.project.hospital_management_system.entity.Room;
import com.project.hospital_management_system.service.RoomService;
import com.project.hospital_management_system.util.ResponseStructure;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/v1/rooms")
@CrossOrigin(origins = "http://localhost:3000")
@SecurityRequirement(name = "bearerAuth")
public class RoomController {

    @Autowired 
    private RoomService roomService;
    
    // SAVE ROOM
    @Operation(summary = "Save Room")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "201", description = "Room successfully created"),
        @ApiResponse(responseCode = "401", description = "Unauthorized JWT") 
    })
    @PostMapping
    public ResponseEntity<ResponseStructure<Room>> saveRoom(@RequestBody Room room) { 
        return roomService.saveRoom(room); 
    }
    
    // FETCH ROOM
    @Operation(summary = "Fetch Room")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Room successfully fetched"),
        @ApiResponse(responseCode = "404", description = "Room not found in db") 
    })
    @GetMapping("/{roomId}")
    public ResponseEntity<ResponseStructure<Room>> fetchRoomById(@PathVariable int roomId) { 
        return roomService.fetchRoomById(roomId); 
    }
    
    // UPDATE ROOM
    @Operation(summary = "Update Room")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Room successfully updated"),
        @ApiResponse(responseCode = "404", description = "Room not found in db") 
    })
    @PutMapping("/{roomId}")
    public ResponseEntity<ResponseStructure<Room>> updateRoomById(@PathVariable int roomId, @RequestBody Room updatedRoom) { 
        return roomService.updateRoomById(roomId, updatedRoom); 
    }
    
    // DELETE ROOM
    @Operation(summary = "Delete Room")
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Room successfully deleted"),
        @ApiResponse(responseCode = "404", description = "Room not found in db") 
    })
    @DeleteMapping("/{roomId}")
    public ResponseEntity<ResponseStructure<Room>> deleteRoomById(@PathVariable int roomId) { 
        return roomService.deleteRoomById(roomId); 
    }

    // FETCHALL ROOM
    @Operation(summary = "Fetch All Rooms")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "List of all rooms retrieved") })
    @GetMapping
    public List<Room> fetchAllRoom() { 
        return roomService.fetchAllRoom(); 
    }
    
    // ALLOCATE BED
    @PutMapping("/{roomId}/allocate")
    public ResponseEntity<ResponseStructure<Room>> allocateBed(@PathVariable int roomId) {
        return roomService.allocateBed(roomId);
    }
}