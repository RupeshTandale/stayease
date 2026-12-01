package com.stayease.occupancy;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.stayease.common.exception.BusinessRuleException;
import com.stayease.common.exception.ConflictException;
import com.stayease.common.exception.ResourceNotFoundException;
import com.stayease.occupancy.dto.OccupancyRequestDto;
import com.stayease.occupancy.dto.OccupancyResponseDto;
import com.stayease.rentalUnit.RentalUnit;
import com.stayease.rentalUnit.RentalUnitRepository;
import com.stayease.rentalUnit.RentalUnitStatus;
import com.stayease.tenant.Tenant;
import com.stayease.tenant.TenantRepository;

@Service
public class OccupancyService {

	private final TenantRepository tenantRepository;
	private final RentalUnitRepository rentalUnitRepository;
	private final OccupancyRepository occupancyRepository;

	public OccupancyService(TenantRepository tenantRepository, RentalUnitRepository rentalUnitRepository,
			OccupancyRepository occupancyRepository) {
		this.tenantRepository = tenantRepository;
		this.rentalUnitRepository = rentalUnitRepository;
		this.occupancyRepository = occupancyRepository;
	}

	@Transactional
	public OccupancyResponseDto createOccupancy(OccupancyRequestDto request, String ownerEmail) {

		// 1. Validate Tenent belongs to Logged in user

		Tenant tenant = tenantRepository.findByIdAndOwner_Email(request.getTenantId(), ownerEmail)
				.orElseThrow(() -> new ResourceNotFoundException("Tenant not found for given id."));

		if (!tenant.isActive()) {
			throw new ResourceNotFoundException("Tenant account is inactive.");
		}

		// 2. Find and lock rental unit belonging to this owner.

		RentalUnit rentalUnit = rentalUnitRepository
				.findByIdAndRoom_Property_Owner_Email(request.getRentalUnitId(), ownerEmail)
				.orElseThrow(() -> new ResourceNotFoundException("Rental unit not found exception."));

		// 3. Preventing allocation of OCCUPID unit.

		if (rentalUnit.getUnitStatus() != RentalUnitStatus.AVAILABLE) {
			throw new ConflictException("Rental unit is already occupied.");
		}

		// 4. Check move-in date.
		if (request.getMoveInDate().isBefore(LocalDate.now())) {
			throw new BusinessRuleException("Move in date cannot be past date.");
		}

		// 5. Create Occupancy.

		Occupancy occupancy = new Occupancy();
		occupancy.setTenant(tenant);
		occupancy.setRentalUnit(rentalUnit);
		occupancy.setMoveInDate(request.getMoveInDate());
		occupancy.setAgreedRent(request.getAgreedRent());
		occupancy.setSecurityDeposit(request.getSecurityDeposit());
		occupancy.setOccupancyStatus(OccupancyStatus.ACTIVE);

		Occupancy savedOccupancy = occupancyRepository.save(occupancy);

		// 6. Change rental unit status.

		rentalUnit.setUnitStatus(RentalUnitStatus.OCCUPIED);

		RentalUnit updatedRentalUnit = rentalUnitRepository.save(rentalUnit);

		return mapToResponse(savedOccupancy);

	}

	@Transactional(readOnly = true)
	public OccupancyResponseDto getOccupancy(Long id, String email) {

		Occupancy occupancy = occupancyRepository.findByIdAndRentalUnit_Room_Property_Owner_Email(id, email)
				.orElseThrow(() -> new ResourceNotFoundException("Occupancy not found"));

		return mapToResponse(occupancy);
	}

	@Transactional(readOnly = true)
	public List<OccupancyResponseDto> getAllOccupancy(String email) {
		return occupancyRepository.findByRentalUnit_Room_Property_Owner_Email(email).stream().map(this::mapToResponse)
				.toList();
	}

	@Transactional
	public OccupancyResponseDto vacantTenant(Long occupancyId, String email) {

		// 1. Find occupancy belonging to this owner

		Occupancy currentOccupancy = occupancyRepository
				.findByIdAndRentalUnit_Room_Property_Owner_Email(occupancyId, email)
				.orElseThrow(() -> new ResourceNotFoundException("Occupancy not found."));

		// 2. Ensure occupancy is active

		if (currentOccupancy.getOccupancyStatus() != OccupancyStatus.ACTIVE) {
			throw new ConflictException("Tenant has already been vacated.");
		}

		// 3. End occupancy

		currentOccupancy.setOccupancyStatus(OccupancyStatus.ENDED);
		currentOccupancy.setMoveOutDate(LocalDate.now());

		// 4. Make unit available again

		RentalUnit rentalUnit = currentOccupancy.getRentalUnit();
		rentalUnit.setUnitStatus(RentalUnitStatus.AVAILABLE);

		rentalUnitRepository.save(rentalUnit);

		Occupancy updatedOccupancy = occupancyRepository.save(currentOccupancy);

		return mapToResponse(updatedOccupancy);

	}

	private OccupancyResponseDto mapToResponse(Occupancy savedOccupancy) {
		return new OccupancyResponseDto(savedOccupancy.getId(), savedOccupancy.getTenant().getId(),
				savedOccupancy.getTenant().getUser().getName(), savedOccupancy.getTenant().getUser().getEmail(),
				savedOccupancy.getRentalUnit().getId(), savedOccupancy.getRentalUnit().getUnitNumber(),
				savedOccupancy.getMoveInDate(), savedOccupancy.getMoveOutDate(), savedOccupancy.getAgreedRent(),
				savedOccupancy.getSecurityDeposit(), savedOccupancy.getOccupancyStatus(),
				savedOccupancy.getCreatedAt());
	}

}
