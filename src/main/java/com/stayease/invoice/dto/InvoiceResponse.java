package com.stayease.invoice.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.stayease.invoice.InvoiceStatus;

public class InvoiceResponse {

	private Long id;
	private Long occupancyId;
	private String tenantName;
	private String unitNumber;
	private LocalDate billingMonth;
	private LocalDate invoiceDate;
	private LocalDate dueDate;
	private BigDecimal totalAmount;
	private BigDecimal paidAmount;
	private BigDecimal outstandingAmount;
	private InvoiceStatus status;
	private LocalDateTime createdAt;
	
	public InvoiceResponse(Long id, Long occupancyId, String tenantName, String unitNumber, LocalDate billingMonth,
			LocalDate invoiceDate, LocalDate dueDate, BigDecimal totalAmount, BigDecimal paidAmount,
			BigDecimal outstandingAmount, InvoiceStatus status, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.occupancyId = occupancyId;
		this.tenantName = tenantName;
		this.unitNumber = unitNumber;
		this.billingMonth = billingMonth;
		this.invoiceDate = invoiceDate;
		this.dueDate = dueDate;
		this.totalAmount = totalAmount;
		this.paidAmount = paidAmount;
		this.outstandingAmount = outstandingAmount;
		this.status = status;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public Long getOccupancyId() {
		return occupancyId;
	}

	public String getTenantName() {
		return tenantName;
	}

	public String getUnitNumber() {
		return unitNumber;
	}

	public LocalDate getBillingMonth() {
		return billingMonth;
	}

	public LocalDate getInvoiceDate() {
		return invoiceDate;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public BigDecimal getPaidAmount() {
		return paidAmount;
	}

	public BigDecimal getOutstandingAmount() {
		return outstandingAmount;
	}

	public InvoiceStatus getStatus() {
		return status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	
	
	
	
	
}
