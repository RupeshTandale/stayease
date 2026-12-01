package com.stayease.rentalUnit.dto;

import java.math.BigDecimal;

import com.stayease.rentalUnit.RentalUnitType;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RentalUnitRequestDto {
	
	@NotBlank(message = "Unit number is required.")
	private String unitNumber;
	
	@NotNull(message = "Unit type is required.")
	private RentalUnitType unitType;
	
	@NotNull(message = "Monthly rent is required.")
	@DecimalMin(value = "0.01",message = "Monthly rent should be greater than zero.")
	private BigDecimal monthlyRent;

	public String getUnitNumber() {
		return unitNumber;
	}

	public void setUnitNumber(String unitNumber) {
		this.unitNumber = unitNumber;
	}

	public RentalUnitType getUnitType() {
		return unitType;
	}

	public void setUnitType(RentalUnitType unitType) {
		this.unitType = unitType;
	}

	public BigDecimal getMonthlyRent() {
		return monthlyRent;
	}

	public void setMonthlyRent(BigDecimal monthlyRent) {
		this.monthlyRent = monthlyRent;
	}
	
	
}
