package com.stayease.property.dto;

import com.stayease.property.PropertyType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PropertyRequest {
	
	@NotBlank(message = "Name is required.")
	private String name;
	
	@NotBlank(message = "Address is required.")
	private String address;
	
	@NotNull(message = "Property type is required.")
	private PropertyType propertyType;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public PropertyType getPropertyType() {
		return propertyType;
	}

	public void setPropertyType(PropertyType propertyType) {
		this.propertyType = propertyType;
	}
	
	
}
