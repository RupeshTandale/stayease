package com.stayease.payment.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.stayease.payment.PaymentMethod;

public class PaymentResponse {

	private Long id;
	private Long invoiceId;
	private BigDecimal amount;
	private PaymentMethod paymentMethod;
	private String reference;
	private String notes;
	private LocalDateTime paymentDate;
	
	public PaymentResponse(Long id, Long invoiceId, BigDecimal amount, PaymentMethod paymentMethod, String reference,
			String notes, LocalDateTime paymentDate) {
		super();
		this.id = id;
		this.invoiceId = invoiceId;
		this.amount = amount;
		this.paymentMethod = paymentMethod;
		this.reference = reference;
		this.notes = notes;
		this.paymentDate = paymentDate;
	}

	public Long getId() {
		return id;
	}

	public Long getInvoiceId() {
		return invoiceId;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	public String getReference() {
		return reference;
	}

	public String getNotes() {
		return notes;
	}

	public LocalDateTime getPaymentDate() {
		return paymentDate;
	}
	
	
	
	
	
}
