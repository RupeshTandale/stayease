package com.stayease.room;

import java.util.List;

import org.springframework.stereotype.Service;

import com.stayease.common.exception.ResourceNotFoundException;
import com.stayease.property.Property;
import com.stayease.property.PropertyRepository;
import com.stayease.room.dto.RoomRequestDto;
import com.stayease.room.dto.RoomResponseDto;

@Service
public class RoomService {

	private final RoomRepository roomRepository;
	private final PropertyRepository propertyRepository;

	public RoomService(RoomRepository roomRepository, PropertyRepository propertyRepository) {
		this.roomRepository = roomRepository;
		this.propertyRepository = propertyRepository;
	}

	public RoomResponseDto createRoom(RoomRequestDto request, String email, Long propertyId) {

		Property ownedProperty = propertyRepository.findByIdAndOwner_Email(propertyId, email)
				.orElseThrow(() -> new ResourceNotFoundException("Property not found."));

		Room room = new Room();

		room.setRoomNumber(request.getRoomNumber());
		room.setFloor(request.getFloor());
		room.setProperty(ownedProperty);

		Room savedRoom = roomRepository.save(room);

		return mapToResponse(savedRoom);
	}
	
	public List<RoomResponseDto> getRoom(Long id, String email){
		
		return roomRepository.findByProperty_IdAndProperty_Owner_Email(id,email).stream().map(this::mapToResponse).toList();
		
	}
	
	private RoomResponseDto mapToResponse(Room savedRoom) {

		return new RoomResponseDto(savedRoom.getId(), savedRoom.getRoomNumber(), savedRoom.getFloor(),
				savedRoom.isActive(), savedRoom.getCreatedAt());
	}

}
