package com.stayease.rentalUnit;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stayease.rentalUnit.dto.RentalUnitRequestDto;
import com.stayease.rentalUnit.dto.RentalUnitResponseDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/rooms")
public class RentalUnitController {

	private final RentalUnitService rentalUnitService;

	public RentalUnitController(RentalUnitService rentalUnitService) {
		this.rentalUnitService = rentalUnitService;
	}

	@PostMapping("/{roomId}/units")
	public ResponseEntity<RentalUnitResponseDto> createUnit(@Valid @RequestBody RentalUnitRequestDto request, 
			@PathVariable Long roomId,
			Authentication authentication){
		
		return ResponseEntity.ok(rentalUnitService.createRentalUnit(request, roomId, authentication.getName()));
		
		
	}
	
	@GetMapping("/{roomId}/units")
	public ResponseEntity<List<RentalUnitResponseDto>> getRentalUnit(@PathVariable Long roomId,Authentication authentication){
		
		return ResponseEntity.ok(rentalUnitService.getRentalUnits(roomId, authentication.getName()));
	}
	
	
}
