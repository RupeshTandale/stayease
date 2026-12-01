package com.stayease.user.controller;

import com.stayease.auth.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stayease.user.dto.LoginRequest;
import com.stayease.user.dto.LoginResponse;
import com.stayease.user.dto.RegistrationRequest;
import com.stayease.user.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

	private final AuthService authService;
	private final UserService userService;

	public AuthController(UserService userService, AuthService authService) {
		this.userService = userService;
		this.authService = authService;
	}

	@PostMapping("/register")
	public ResponseEntity<String> registerUser(@Valid @RequestBody RegistrationRequest request) {
		userService.registerUser(request);

		return ResponseEntity.status(HttpStatus.CREATED).body("Owner successfully registered.");
	}
	
	@PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        return ResponseEntity.ok(authService.login(request));
    }
	
	@GetMapping("/me")
	public ResponseEntity<String> getCurrentUser(
	        org.springframework.security.core.Authentication authentication) {

	    return ResponseEntity.ok(
	            "Authenticated as: " + authentication.getName()
	    );
	}

}
