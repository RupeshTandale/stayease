package com.stayease.invoice.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public class InvoiceRequest {

	@NotNull(message = "Occupancy id is required.")
	private Long occupancyId;
	
	@NotNull(message = "Billing month is required.")
	private LocalDate billingMonth;
	
	@NotNull(message = "Due date is required.")
	private LocalDate dueDate;

	public Long getOccupancyId() {
		return occupancyId;
	}

	public void setOccupancyId(Long occupancyId) {
		this.occupancyId = occupancyId;
	}

	public LocalDate getBillingMonth() {
		return billingMonth;
	}

	public void setBillingMonth(LocalDate billingMonth) {
		this.billingMonth = billingMonth;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}
	
	
	
}
