package com.stayease.tenant.dto;

import java.time.LocalDateTime;

public class TenantResponseDto {

	private Long id;
	private String name;
	private String email;
	private String phone;
	private boolean active;
	private LocalDateTime createdAt;
	
	public TenantResponseDto(Long id, String name, String email, String phone, boolean active,
			LocalDateTime createdAt) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.active = active;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getPhone() {
		return phone;
	}

	public boolean isActive() {
		return active;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}	
}
