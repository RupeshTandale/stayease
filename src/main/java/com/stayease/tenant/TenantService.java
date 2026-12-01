package com.stayease.tenant;

import java.util.List;
import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.stayease.common.exception.ConflictException;
import com.stayease.common.exception.ResourceNotFoundException;
import com.stayease.role.Role;
import com.stayease.role.RoleRepository;
import com.stayease.tenant.dto.TenantRequestDto;
import com.stayease.tenant.dto.TenantResponseDto;
import com.stayease.user.model.User;
import com.stayease.user.repository.UserRepository;



@Service
public class TenantService {

	private final TenantRepository tenantRepository;
	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;

	public TenantService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder,
			TenantRepository tenantRepository) {
		this.userRepository = userRepository;
		this.roleRepository = roleRepository;
		this.passwordEncoder = passwordEncoder;
		this.tenantRepository = tenantRepository;
	}
	
	
	@Transactional
	public TenantResponseDto createTenant(TenantRequestDto tenantRequestDto, String ownerEmail) {

		// Check if user already exists by same email (Duplicate Check)
		if (userRepository.existsByEmail(tenantRequestDto.getEmail())) {
			throw new ConflictException("Email is already registered.");
		}

		// Fetch "TENANT" role

		Role role = roleRepository.findByName("TENANT").orElseThrow(() -> new ResourceNotFoundException("Role not found."));

		// Create user entity for the given tenant

		User user = new User();

		user.setName(tenantRequestDto.getName());
		user.setEmail(tenantRequestDto.getEmail());
		user.setPassword(passwordEncoder.encode(tenantRequestDto.getPassword()));
		user.getRoles().add(role);

		User savedUser = userRepository.save(user);

		// Find Owner object

		User owner = userRepository.findByEmail(ownerEmail).orElseThrow(() -> new ResourceNotFoundException("User not found."));

		// Create Tenant entity.

		Tenant tenant = new Tenant();

		tenant.setPhone(tenantRequestDto.getPhone());
		tenant.setUser(savedUser);
		tenant.setOwner(owner);
		tenant.setActive(true);

		Tenant savedTenant = tenantRepository.save(tenant);

		return mapToResponse(savedTenant);
	}

	@Transactional(readOnly = true)
	public List<TenantResponseDto> getAllTenant(String ownerEmail){
		
		return tenantRepository.findByOwner_email(ownerEmail)
								.stream()
								.map(this::mapToResponse)
								.toList();
		
	}
	
	@Transactional(readOnly = true)
	public TenantResponseDto getTenant(Long id, String ownerEmail) {
		return mapToResponse(
				tenantRepository.findByIdAndOwner_Email(id,ownerEmail).orElseThrow(() -> new ResourceNotFoundException("Tenant not found for this id")));
	}

	private TenantResponseDto mapToResponse(Tenant savedTenant) {
		return new TenantResponseDto(savedTenant.getId(), savedTenant.getUser().getName(),
				savedTenant.getUser().getEmail(), savedTenant.getPhone(), savedTenant.isActive(),
				savedTenant.getCreatedAt());
	}
}
