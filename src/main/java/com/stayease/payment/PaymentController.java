package com.stayease.payment;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stayease.payment.dto.PaymentRequest;
import com.stayease.payment.dto.PaymentResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/invoices/{invoiceId}/payments")
public class PaymentController {

	private final PaymentService paymentService;
	
	public PaymentController(PaymentService paymentService) {
		this.paymentService = paymentService;
	}

	@PostMapping
	public ResponseEntity<PaymentResponse> recordPayment(
			@PathVariable Long invoiceId,
			@Valid @RequestBody PaymentRequest request,
			Authentication authentication
			) {
		
		return ResponseEntity.ok(paymentService.recordPayment(invoiceId, request, authentication.getName()));
		
	}
	
	@GetMapping
	public ResponseEntity<List<PaymentResponse>> getPaymentHistory(
			@PathVariable Long invoiceId,
			Authentication authentication
			){
		
		return ResponseEntity.ok(paymentService.getPaymentHistory(invoiceId, authentication.getName()));
		
	}

}

