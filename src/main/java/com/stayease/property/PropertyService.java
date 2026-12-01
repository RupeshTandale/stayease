package com.stayease.property;

import java.net.Authenticator.RequestorType;
import java.util.List;
import java.util.Optional;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.stayease.common.exception.ResourceNotFoundException;
import com.stayease.property.dto.PropertyRequest;
import com.stayease.property.dto.PropertyResponse;
import com.stayease.user.model.User;
import com.stayease.user.repository.UserRepository;

@Service
public class PropertyService {

	private final UserRepository userRepository;
	private final PropertyRepository propertyRepository;

	public PropertyService(UserRepository userRepository, PropertyRepository propertyRepository) {
		this.userRepository = userRepository;
		this.propertyRepository = propertyRepository;
	}

	public PropertyResponse createProperty(PropertyRequest request, String email) {

		User owner = userRepository.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("User not found."));

		Property property = new Property();

		property.setName(request.getName());
		property.setAddress(request.getAddress());
		property.setPropertyType(request.getPropertyType());
		property.setOwner(owner);

		Property savedProperty = propertyRepository.save(property);

		return mapToResponse(savedProperty);

	}

	@Transactional(readOnly = true)
	public List<PropertyResponse> getMyProperties(String email) {

		return propertyRepository.findByOwner_Email(email).stream().map(this::mapToResponse).toList();
	}

	@Transactional(readOnly = true)
	public PropertyResponse getProperty(Long id, String email) {
		Property property = propertyRepository.findByIdAndOwner_Email(id, email)
				.orElseThrow(() -> new ResourceNotFoundException("User not found."));
		
		return mapToResponse(property);
	}

	private PropertyResponse mapToResponse(Property savedProperty) {
		return new PropertyResponse(savedProperty.getId(), savedProperty.getName(), savedProperty.getAddress(),
				savedProperty.getPropertyType(), savedProperty.getCreatedAt());
	}
}
