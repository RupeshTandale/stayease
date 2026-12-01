package com.stayease.payment.dto;

import java.math.BigDecimal;

import com.stayease.payment.PaymentMethod;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class PaymentRequest {

	@NotNull(message = "Payment amount is required.")
	@DecimalMin(value = "0.01", message = "Payment must be greater than zero.")
	private BigDecimal amount;
	
	@NotNull(message = "Payment method is required.")
	private PaymentMethod paymentMethod;
	
	@Size(max = 100, message = "Reference cannot exceed 100 characters.")
	private String reference;
	
	@Size(max = 500, message = "Note cannot exceed 500 characters.")
	private String note;

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(PaymentMethod paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}
	
	
	
}
