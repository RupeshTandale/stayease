package com.stayease.occupancy.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.stayease.occupancy.OccupancyStatus;

public class OccupancyResponseDto {

	private Long id;
	private Long tenantId;
	private String tenantName;
	private String tenantEmail;
	private Long rentalUnitId;
	private String unitNumber;
	private LocalDate moveInDate;
    private LocalDate moveOutDate;
    private BigDecimal agreedRent;
    private BigDecimal securityDeposit;
    private OccupancyStatus status;
    private LocalDateTime createdAt;
    
	public OccupancyResponseDto(Long id, Long tenantId, String tenantName, String tenantEmail, Long rentalUnitId,
			String unitNumber, LocalDate moveInDate, LocalDate moveOutDate, BigDecimal agreedRent,
			BigDecimal securityDeposit, OccupancyStatus status, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.tenantId = tenantId;
		this.tenantName = tenantName;
		this.tenantEmail = tenantEmail;
		this.rentalUnitId = rentalUnitId;
		this.unitNumber = unitNumber;
		this.moveInDate = moveInDate;
		this.moveOutDate = moveOutDate;
		this.agreedRent = agreedRent;
		this.securityDeposit = securityDeposit;
		this.status = status;
		this.createdAt = createdAt;
	}
	public Long getId() {
		return id;
	}
	public Long getTenantId() {
		return tenantId;
	}
	public String getTenantName() {
		return tenantName;
	}
	public String getTenantEmail() {
		return tenantEmail;
	}
	public Long getRentalUnitId() {
		return rentalUnitId;
	}
	public String getUnitNumber() {
		return unitNumber;
	}
	public LocalDate getMoveInDate() {
		return moveInDate;
	}
	public LocalDate getMoveOutDate() {
		return moveOutDate;
	}
	public BigDecimal getAgreedRent() {
		return agreedRent;
	}
	public BigDecimal getSecurityDeposit() {
		return securityDeposit;
	}
	public OccupancyStatus getStatus() {
		return status;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
    
	
	
	
	
	
	
	
	
	
}
