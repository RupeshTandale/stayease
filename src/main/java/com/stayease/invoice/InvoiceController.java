package com.stayease.invoice;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stayease.invoice.dto.InvoiceRequest;
import com.stayease.invoice.dto.InvoiceResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/invoices")
public class InvoiceController {

	private final InvoiceService invoiceService;
	
	public InvoiceController(InvoiceService invoiceService) {
		this.invoiceService = invoiceService;
	}
	
	@PostMapping
	public ResponseEntity<InvoiceResponse> createIvoice(
			@Valid @RequestBody InvoiceRequest request,
			Authentication authentication
			){
	
		InvoiceResponse invoice = invoiceService.generateInvoice(request, authentication.getName());
		
		return ResponseEntity.status(HttpStatus.CREATED).body(invoice);
	}
	
	@GetMapping
	public ResponseEntity<List<InvoiceResponse>> getMyInvoices(
			Authentication authentication
			){
		
		return ResponseEntity.ok(invoiceService.getMyInvoices(authentication.getName()));
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<InvoiceResponse> getInvoice(
			@PathVariable Long id,
			Authentication authentication
			){
		
		return ResponseEntity.ok(invoiceService.getInvoice(id, authentication.getName()));
		
	}
	
}
