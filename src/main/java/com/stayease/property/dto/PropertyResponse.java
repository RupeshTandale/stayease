package com.stayease.property.dto;

import java.time.LocalDateTime;

import com.stayease.property.PropertyType;

public class PropertyResponse {

	private Long id;
	private String name;
	private String address;
	private PropertyType propertyType;
	private LocalDateTime createdAt;
	
	public PropertyResponse(Long id, String name, String address, PropertyType propertyType, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.propertyType = propertyType;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getAddress() {
		return address;
	}

	public PropertyType getPropertyType() {
		return propertyType;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	
	
	
	
	
	
}
