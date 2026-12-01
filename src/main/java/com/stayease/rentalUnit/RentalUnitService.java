package com.stayease.rentalUnit;

import java.util.List;
import org.springframework.stereotype.Service;

import com.stayease.common.exception.ResourceNotFoundException;
import com.stayease.rentalUnit.dto.RentalUnitRequestDto;
import com.stayease.rentalUnit.dto.RentalUnitResponseDto;
import com.stayease.room.Room;
import com.stayease.room.RoomRepository;

@Service
public class RentalUnitService {

	private final RoomRepository roomRepository;
	private final RentalUnitRepository rentalUnitRepository;

	public RentalUnitService(RoomRepository roomRepository, RentalUnitRepository rentalUnitRepository) {
		this.roomRepository = roomRepository;
		this.rentalUnitRepository = rentalUnitRepository;
	}

	public RentalUnitResponseDto createRentalUnit(RentalUnitRequestDto request, Long room_id, String email) {

		Room room = roomRepository.findByIdAndProperty_Owner_Email(room_id, email)
				.orElseThrow(() -> new ResourceNotFoundException("Room not found."));

		RentalUnit unit = new RentalUnit();

		unit.setUnitNumber(request.getUnitNumber());
		unit.setUnitType(request.getUnitType());
		unit.setMonthlyRent(request.getMonthlyRent());
		unit.setUnitStatus(RentalUnitStatus.AVAILABLE);
		unit.setRoom(room);

		RentalUnit savedRentalUnit = rentalUnitRepository.save(unit);

		return mapToResponse(savedRentalUnit);

	}
	
	
	public List<RentalUnitResponseDto> getRentalUnits(Long id, String email){
		return rentalUnitRepository.findByRoom_IdAndRoom_Property_Owner_Email(id, email).stream().map(this::mapToResponse).toList();
	}
	

	private RentalUnitResponseDto mapToResponse(RentalUnit rentalUnit) {
		return new RentalUnitResponseDto(rentalUnit.getId(), rentalUnit.getUnitNumber(), rentalUnit.getUnitType(),
				rentalUnit.getMonthlyRent(), rentalUnit.getUnitStatus(), rentalUnit.getCreatedAt());
	}

}
