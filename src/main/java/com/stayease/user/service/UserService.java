package com.stayease.user.service;

import com.stayease.user.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.stayease.common.exception.ConflictException;
import com.stayease.common.exception.ResourceNotFoundException;
import com.stayease.role.Role;
import com.stayease.role.RoleRepository;
import com.stayease.user.dto.RegistrationRequest;
import com.stayease.user.model.User;

@Service
public class UserService {

	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;

	UserService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.roleRepository = roleRepository;
		this.passwordEncoder = passwordEncoder;
	}

	public User registerUser(RegistrationRequest request) {

//		Check whether the email is already registered.

		if (userRepository.existsByEmail(request.getEmail())) {
			throw new ConflictException("User already registered with give email : " + request.getEmail());
		}

//		Find the OWNER role from the database.

		Role ownerRole = roleRepository.findByName("OWNER").orElseThrow(() -> new ResourceNotFoundException("Role Not Found."));

//		Convert the plain-text password into a BCrypt hash.
//		Create and save the user.

		User user = new User();

		user.setName(request.getName());
		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setActive(true);
		user.getRoles().add(ownerRole);
		
		return userRepository.save(user);
		
	}
}
