package com.stayease.dashboard;

import java.math.BigDecimal;

public class DashboardResponse {

	private Long totalProperties;
	private Long totalUnits;
	private Long occupiedUnits;
	private Long availableUnits;
	private Long totalTenants;
	private Long activeOccupancies;
	
	private BigDecimal totalInvoiced;
	private BigDecimal totalCollected;
	private BigDecimal totalOutstanding;
	
	private Long overDueInvoices;

	public DashboardResponse(Long totalProperties, Long totalUnits, Long occupiedUnits, Long availableUnits,
			Long totalTenants, Long activeOccupancies, BigDecimal totalInvoiced, BigDecimal totalCollected,
			BigDecimal totalOutstanding, Long overDueInvoices) {
		super();
		this.totalProperties = totalProperties;
		this.totalUnits = totalUnits;
		this.occupiedUnits = occupiedUnits;
		this.availableUnits = availableUnits;
		this.totalTenants = totalTenants;
		this.activeOccupancies = activeOccupancies;
		this.totalInvoiced = totalInvoiced;
		this.totalCollected = totalCollected;
		this.totalOutstanding = totalOutstanding;
		this.overDueInvoices = overDueInvoices;
	}

	public Long getTotalProperties() {
		return totalProperties;
	}

	public Long getTotalUnits() {
		return totalUnits;
	}

	public Long getOccupiedUnits() {
		return occupiedUnits;
	}

	public Long getAvailableUnits() {
		return availableUnits;
	}

	public Long getTotalTenants() {
		return totalTenants;
	}

	public Long getActiveOccupancies() {
		return activeOccupancies;
	}

	public BigDecimal getTotalInvoiced() {
		return totalInvoiced;
	}

	public BigDecimal getTotalCollected() {
		return totalCollected;
	}

	public BigDecimal getTotalOutstanding() {
		return totalOutstanding;
	}

	public Long getOverDueInvoices() {
		return overDueInvoices;
	}
	
	
	
}
