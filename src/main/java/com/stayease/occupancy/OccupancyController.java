package com.stayease.occupancy;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stayease.occupancy.dto.OccupancyRequestDto;
import com.stayease.occupancy.dto.OccupancyResponseDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/occupancies")
public class OccupancyController {

	private final OccupancyService occupancyService;

	public OccupancyController(OccupancyService occupancyService) {
		this.occupancyService = occupancyService;
	}

	@PostMapping
	public ResponseEntity<OccupancyResponseDto> allocateTenant(@Valid @RequestBody OccupancyRequestDto request,
			Authentication authentication) {

		OccupancyResponseDto response = occupancyService.createOccupancy(request, authentication.getName());

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping
	public ResponseEntity<List<OccupancyResponseDto>> getOccupancy(Authentication authentication) {
		return ResponseEntity.ok(occupancyService.getAllOccupancy(authentication.getName()));
	}

	@GetMapping("/{id}")
	public ResponseEntity<OccupancyResponseDto> getOccupancyDetails(@PathVariable Long id,
			Authentication authentication) {
		return ResponseEntity.ok(occupancyService.getOccupancy(id, authentication.getName()));
	}
	
	@PatchMapping("/{id}/vacate")
	public ResponseEntity<OccupancyResponseDto> vacateTenant(
			@PathVariable Long id,
			Authentication authentication	
			) {
		return ResponseEntity.ok(occupancyService.vacantTenant(id, authentication.getName()));
	}

}
