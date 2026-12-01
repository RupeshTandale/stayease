package com.stayease.tenant;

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

import com.stayease.tenant.dto.TenantRequestDto;
import com.stayease.tenant.dto.TenantResponseDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/tenants")
public class TenantController {

	private final TenantService tenantService;
	

	public TenantController(TenantService tenantService) {
		this.tenantService = tenantService;
	}

	@PostMapping
	public ResponseEntity<TenantResponseDto> createTenant(@Valid @RequestBody TenantRequestDto request,
			Authentication authentication) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(tenantService.createTenant(request, authentication.getName()));
	}
	
	@GetMapping
	public ResponseEntity<List<TenantResponseDto>> getOwnersTenant(Authentication authentication){
		return ResponseEntity.ok(tenantService.getAllTenant(authentication.getName()));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<TenantResponseDto> getTenant(@PathVariable Long id, Authentication authentication){
		return ResponseEntity.ok(tenantService.getTenant(id, authentication.getName()));
	}
}
