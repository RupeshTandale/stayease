package com.stayease.occupancy.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public class OccupancyRequestDto {
	
	@NotNull(message = "Tenant id is required.")
	private Long tenantId;
	
	@NotNull(message = "Rental unit id is required.")
	private Long rentalUnitId;
	
	@NotNull(message = "Move in date is required.")
	private LocalDate moveInDate;
	
	@NotNull(message = "Agreed rent is required.")
	@DecimalMin("0.01")
	private BigDecimal agreedRent;
	
	@NotNull(message = "Deposit is required.")
	@DecimalMin("0.00")
	private BigDecimal securityDeposit;

	public Long getTenantId() {
		return tenantId;
	}

	public void setTenantId(Long tenantId) {
		this.tenantId = tenantId;
	}

	public Long getRentalUnitId() {
		return rentalUnitId;
	}

	public void setRentalUnitId(Long rentalUnitId) {
		this.rentalUnitId = rentalUnitId;
	}

	public LocalDate getMoveInDate() {
		return moveInDate;
	}

	public void setMoveInDate(LocalDate moveInDate) {
		this.moveInDate = moveInDate;
	}

	public BigDecimal getAgreedRent() {
		return agreedRent;
	}

	public void setAgreedRent(BigDecimal agreedRent) {
		this.agreedRent = agreedRent;
	}

	public BigDecimal getSecurityDeposit() {
		return securityDeposit;
	}

	public void setSecurityDeposit(BigDecimal securityDeposit) {
		this.securityDeposit = securityDeposit;
	}
	
	
	
}
