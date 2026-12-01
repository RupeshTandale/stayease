package com.stayease.invoice;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.stayease.common.exception.BusinessRuleException;
import com.stayease.common.exception.ConflictException;
import com.stayease.common.exception.ResourceNotFoundException;
import com.stayease.invoice.dto.InvoiceRequest;
import com.stayease.invoice.dto.InvoiceResponse;
import com.stayease.occupancy.Occupancy;
import com.stayease.occupancy.OccupancyRepository;
import com.stayease.occupancy.OccupancyStatus;

@Service
public class InvoiceService {

	private final OccupancyRepository occupancyRepository;
	private final InvoiceRepository invoiceRepository;

	public InvoiceService(OccupancyRepository occupancyRepository, InvoiceRepository invoiceRepository) {
		this.occupancyRepository = occupancyRepository;
		this.invoiceRepository = invoiceRepository;
	}

	@Transactional
	public InvoiceResponse generateInvoice(InvoiceRequest request, String email) {

		// 1. Validate billing month

		LocalDate billingMonth = request.getBillingMonth();

		// ** Check that it is the 1st of the month

		if (billingMonth.getDayOfMonth() != 1) {
			throw new BusinessRuleException("Billing date must be first day of month.");
		}

		// ** Current month check

		LocalDate currentMonthStartDate = LocalDate.now(ZoneId.of("Asia/Kolkata")).withDayOfMonth(1);

		if (!billingMonth.equals(currentMonthStartDate)) {
			throw new BusinessRuleException(
					"Invalid billing month or day, Invoice can be generated for first of current month only.");
		}

		// 2. Validate due date

		if (request.getDueDate().isBefore(billingMonth)) {
			throw new BusinessRuleException("Due date cannot be before the billing month.");
		}

		if (request.getDueDate().isAfter(billingMonth.withDayOfMonth(billingMonth.lengthOfMonth()))) {
			throw new BusinessRuleException("Due date must fall within billing month.");
		}

		// 3. Find occupancy belonging to this user.

		Occupancy occupancy = occupancyRepository
				.findByIdAndRentalUnit_Room_Property_Owner_Email(request.getOccupancyId(), email)
				.orElseThrow(() -> new ResourceNotFoundException("Occupancy not found."));

		// 4. Check occupancy status.

		if (occupancy.getOccupancyStatus() != OccupancyStatus.ACTIVE) {
			throw new BusinessRuleException("Cannot generate invoice for an ended occupancy.");
		}

		// 5. Check whether tenant had moved in by this billing month

		LocalDate endDateOfMonth = billingMonth.withDayOfMonth(billingMonth.lengthOfMonth());

		if (occupancy.getMoveInDate().isAfter(endDateOfMonth)) {
			throw new BusinessRuleException("Tenant has not moved in during this billing month.");
		}

		// 6. Check for duplicate invoice

		boolean alreadyExsist = invoiceRepository.existsByOccupancyIdAndBillingMonth(request.getOccupancyId(),
				billingMonth);

		if (alreadyExsist) {
			throw new ConflictException("Invoice already exists for this billing month.");
		}

		// 7. Create invoice

		Invoice invoice = new Invoice();

		invoice.setOccupancy(occupancy);
		invoice.setBillingMonth(billingMonth);
		invoice.setInvoiceDate(LocalDate.now());
		invoice.setDueDate(request.getDueDate());

		invoice.setTotalAmount(occupancy.getAgreedRent());
		invoice.setPaidAmount(BigDecimal.ZERO);
		invoice.setStatus(InvoiceStatus.PENDING);

		Invoice savedInvoice = invoiceRepository.save(invoice);

		return mapToResponse(savedInvoice);

	}

	@Transactional(readOnly = true)
	public List<InvoiceResponse> getMyInvoices(String email) {

		return invoiceRepository.findByOccupancy_RentalUnit_Room_Property_Owner_Email(email).stream()
				.map(this::mapToResponse).toList();
	}
	
	@Transactional(readOnly = true)
	public InvoiceResponse getInvoice(Long id, String email) {
		
		return mapToResponse(invoiceRepository.findByIdAndOccupancy_RentalUnit_Room_Property_Owner_Email(id, email)
				.orElseThrow(
						() -> new ResourceNotFoundException("Invoice not found : " + id)
				));
	}

	private InvoiceResponse mapToResponse(Invoice savedInvoice) {

		BigDecimal outstandingAmount = savedInvoice.getTotalAmount().subtract(savedInvoice.getPaidAmount());

		// Calculate the status for the current response
		InvoiceStatus status;

		if (outstandingAmount.compareTo(BigDecimal.ZERO) == 0) {
			status = InvoiceStatus.PAID;
		} else if (savedInvoice.getPaidAmount().compareTo(BigDecimal.ZERO) > 0) {
			status = InvoiceStatus.PARTIALLY_PAID;
		} else if (savedInvoice.getDueDate().isBefore(LocalDate.now())) {
			status = InvoiceStatus.OVERDUE;
		} else {
			status = InvoiceStatus.PENDING;
		}

		return new InvoiceResponse(savedInvoice.getId(), savedInvoice.getOccupancy().getId(),
				savedInvoice.getOccupancy().getTenant().getUser().getName(),
				savedInvoice.getOccupancy().getRentalUnit().getUnitNumber(), savedInvoice.getBillingMonth(),
				savedInvoice.getInvoiceDate(), savedInvoice.getDueDate(), savedInvoice.getTotalAmount(),
				savedInvoice.getPaidAmount(), outstandingAmount, status, savedInvoice.getCreatedAt());
	}

}
