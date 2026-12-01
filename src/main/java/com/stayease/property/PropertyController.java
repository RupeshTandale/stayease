package com.stayease.property;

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

import com.stayease.property.dto.PropertyRequest;
import com.stayease.property.dto.PropertyResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/properties")
public class PropertyController {

	private final PropertyService propertyService;

	PropertyController(PropertyService propertyService) {
		this.propertyService = propertyService;
	}

	@PostMapping
	public ResponseEntity<PropertyResponse> createProperty(@Valid @RequestBody PropertyRequest request,
			Authentication authentication) {
		
				PropertyResponse response = propertyService.createProperty(request, authentication.getName());
				return ResponseEntity.status(HttpStatus.CREATED).body(response);

	}
	
	@GetMapping
	public ResponseEntity<List<PropertyResponse>> getMyPtoperties(Authentication authentication){
		return ResponseEntity.ok(propertyService.getMyProperties(authentication.getName()));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<PropertyResponse> getProperty(@PathVariable Long id, Authentication authentication){
		return ResponseEntity.ok(propertyService.getProperty(id, authentication.getName()));
	}
}
