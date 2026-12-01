package com.stayease.dashboard;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.stayease.invoice.InvoiceRepository;
import com.stayease.occupancy.OccupancyRepository;
import com.stayease.occupancy.OccupancyStatus;
import com.stayease.property.PropertyRepository;
import com.stayease.rentalUnit.RentalUnitRepository;
import com.stayease.rentalUnit.RentalUnitStatus;
import com.stayease.tenant.TenantRepository;

@Service
public class DashboardService {

	private final PropertyRepository propertyRepository;
	private final RentalUnitRepository rentalUnitRepository;
	private final TenantRepository tenantRepository;
	private final OccupancyRepository occupancyRepository;
	private final InvoiceRepository invoiceRepository;

	public DashboardService(PropertyRepository propertyRepository, RentalUnitRepository rentalUnitRepository,
			TenantRepository tenantRepository, OccupancyRepository occupancyRepository,
			InvoiceRepository invoiceRepository) {
		this.propertyRepository = propertyRepository;
		this.rentalUnitRepository = rentalUnitRepository;
		this.tenantRepository = tenantRepository;
		this.occupancyRepository = occupancyRepository;
		this.invoiceRepository = invoiceRepository;
	}

	@Transactional(readOnly = true)
	public DashboardResponse getSummary(String email) {

		// Property metrics

		Long totalProperties = propertyRepository.countByOwner_Email(email);

		// Rental unit metrics

		Long totalRentalUnits = rentalUnitRepository.countByRoom_Property_Owner_Email(email);

		Long occupiedUnits = rentalUnitRepository.countByRoom_Property_Owner_EmailAndUnitStatus(email,
				RentalUnitStatus.OCCUPIED);

		Long availableUnits = rentalUnitRepository.countByRoom_Property_Owner_EmailAndUnitStatus(email,
				RentalUnitStatus.AVAILABLE);

		// Tenant metrics

		Long countTenants = tenantRepository.countByOwner_Email(email);

		// Occupancy metrics

		Long occupancyCount = occupancyRepository.countByRentalUnit_Room_Property_Owner_EmailAndOccupancyStatus(email,
				OccupancyStatus.ACTIVE);

		// Financial metrics

		BigDecimal totalInvoiced = invoiceRepository.calculateTotalInvoiced(email);

		BigDecimal totalCollected = invoiceRepository.calculateTotalCollected(email);

		BigDecimal totalOutstanding = invoiceRepository.calculateTotalOutstanding(email);

		Long overdueInvoice = invoiceRepository.countOverDueInvoices(email, LocalDate.now());

		return new DashboardResponse(totalProperties, 
									 totalRentalUnits, 
									 occupiedUnits, 
									 availableUnits, 
									 countTenants,
									 occupancyCount,
									 totalInvoiced,
									 totalCollected,
									 totalOutstanding,
									 overdueInvoice);

	}

}
