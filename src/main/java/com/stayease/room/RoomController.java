package com.stayease.room;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stayease.room.dto.RoomRequestDto;
import com.stayease.room.dto.RoomResponseDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/properties")
public class RoomController {

	private final RoomService roomService;

	public RoomController(RoomService roomService) {
		this.roomService = roomService;
	}

	@PostMapping("{propertyId}/rooms")
	public ResponseEntity<RoomResponseDto> createRoom(@Valid @RequestBody RoomRequestDto request, 
			Authentication authentication,
			@PathVariable Long propertyId) {
		
		RoomResponseDto response = roomService.createRoom(request, authentication.getName(), propertyId);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("{propertyId}/rooms")
	public ResponseEntity<List<RoomResponseDto>> getRoom(@PathVariable Long propertyId, Authentication authentication){
		return ResponseEntity.ok(roomService.getRoom(propertyId,authentication.getName()));
	}
}
