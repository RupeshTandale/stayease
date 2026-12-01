package com.stayease.payment;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.stayease.common.exception.ConflictException;
import com.stayease.common.exception.ResourceNotFoundException;
import com.stayease.invoice.Invoice;
import com.stayease.invoice.InvoiceRepository;
import com.stayease.invoice.InvoiceStatus;
import com.stayease.payment.dto.PaymentRequest;
import com.stayease.payment.dto.PaymentResponse;

@Service
public class PaymentService {

	private final PaymentRepository paymentRepository;
	private final InvoiceRepository invoiceRepository;

	public PaymentService(PaymentRepository paymentRepository, InvoiceRepository invoiceRepository) {
		this.paymentRepository = paymentRepository;
		this.invoiceRepository = invoiceRepository;
	}

	@Transactional
	public PaymentResponse recordPayment(Long invoiceId, PaymentRequest request, String ownerEmail) {

		// 1. Find invoice belonging to this owner

		Invoice invoice = invoiceRepository
				.findByIdAndOccupancy_RentalUnit_Room_Property_Owner_Email(invoiceId, ownerEmail)
				.orElseThrow(() -> new ResourceNotFoundException("Invoice not found."));

		// 2. Calculate outstanding amount

		BigDecimal outstanding = invoice.getTotalAmount().subtract(invoice.getPaidAmount());

		// 3. Prevent payment after full settlement

		if (outstanding.compareTo(BigDecimal.ZERO) <= 0) {
			throw new ConflictException("Invoice is fully paid.");
		}

		// 4. Prevent overpayment
		if (request.getAmount().compareTo(outstanding) > 0) {
			throw new ConflictException("Payment exceeds outstanding amount : " + outstanding);
		}

		// 5. Create payment record

		Payment record = new Payment();

		record.setInvoice(invoice);
		record.setAmount(request.getAmount());
		record.setReference(request.getReference());
		record.setNote(request.getNote());
		record.setPaymentMethod(request.getPaymentMethod());

		Payment savedPayment = paymentRepository.save(record);

		// 6. Update invoice paid amount
		BigDecimal updatePaidAmount = invoice.getPaidAmount().add(request.getAmount());

		invoice.setPaidAmount(updatePaidAmount);

		// 7. Update invoice status

		if (updatePaidAmount.compareTo(invoice.getTotalAmount()) == 0) {
			invoice.setStatus(InvoiceStatus.PAID);
		} else if (updatePaidAmount.compareTo(BigDecimal.ZERO) > 0) {
			invoice.setStatus(InvoiceStatus.PARTIALLY_PAID);
		} else if (invoice.getDueDate().isBefore(LocalDate.now())) {
			invoice.setStatus(InvoiceStatus.OVERDUE);
		} else {
			invoice.setStatus(InvoiceStatus.PENDING);
		}

		invoiceRepository.save(invoice);

		return mapToResponse(savedPayment);
	}

	@Transactional(readOnly = true)
	public List<PaymentResponse> getPaymentHistory(Long invoiceId, String ownerEmail) {

		invoiceRepository.findByIdAndOccupancy_RentalUnit_Room_Property_Owner_Email(invoiceId, ownerEmail)
				.orElseThrow(() -> new ResourceNotFoundException("Invoice not found."));

		return paymentRepository
				.findByInvoice_IdAndInvoice_Occupancy_RentalUnit_Room_Property_Owner_EmailOrderByPaymentDateDesc(
						invoiceId, ownerEmail)
				.stream().map(this::mapToResponse).toList();

	}

	private PaymentResponse mapToResponse(Payment savedPayment) {
		return new PaymentResponse(savedPayment.getId(), savedPayment.getInvoice().getId(), savedPayment.getAmount(),
				savedPayment.getPaymentMethod(), savedPayment.getReference(), savedPayment.getNote(),
				savedPayment.getPaymentDate());
	}
}
