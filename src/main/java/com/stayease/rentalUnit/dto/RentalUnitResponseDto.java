package com.stayease.rentalUnit.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.stayease.rentalUnit.RentalUnitStatus;
import com.stayease.rentalUnit.RentalUnitType;

public class RentalUnitResponseDto {

	private Long id;
	private String unitNumber;
	private RentalUnitType unitType;
	private BigDecimal monthlyRent;
	private RentalUnitStatus status;
	private LocalDateTime createdAt;
	
	public RentalUnitResponseDto(Long id, String unitNumber, RentalUnitType unitType, BigDecimal monthlyRent,
			RentalUnitStatus status, LocalDateTime createdAt) {
		this.id = id;
		this.unitNumber = unitNumber;
		this.unitType = unitType;
		this.monthlyRent = monthlyRent;
		this.status = status;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public String getUnitNumber() {
		return unitNumber;
	}

	public RentalUnitType getUnitType() {
		return unitType;
	}

	public BigDecimal getMonthlyRent() {
		return monthlyRent;
	}

	public RentalUnitStatus getStatus() {
		return status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	
	
	
}
