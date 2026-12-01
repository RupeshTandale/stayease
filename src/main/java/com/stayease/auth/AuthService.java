package com.stayease.auth;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.stayease.security.JwtService;
import com.stayease.user.dto.LoginRequest;
import com.stayease.user.dto.LoginResponse;
import com.stayease.user.model.User;
import com.stayease.user.repository.UserRepository;


@Service
public class AuthService {

	private final AuthenticationManager authenticationManager;
	private final UserRepository userRepository;
	private final JwtService jwtService;

	public AuthService(AuthenticationManager authenticationManager, UserRepository userRepository, JwtService jwtService) {
		this.authenticationManager = authenticationManager;
		this.userRepository = userRepository;
		this.jwtService =  jwtService;
	}

	public LoginResponse login(LoginRequest request) {
		Authentication authentication = 
				authenticationManager.authenticate(
						new UsernamePasswordAuthenticationToken(
								request.getEmail(), 
								request.getPassword()
							)
						);
		
		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		
		User user =  userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new RuntimeException("User not found."));
		
		String token = jwtService.generateToken(userDetails);
		
		return new LoginResponse(token, "Bearer", user.getEmail(), user.getName());
	}
}

