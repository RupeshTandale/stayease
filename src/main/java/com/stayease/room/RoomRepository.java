package com.stayease.room;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;


public interface RoomRepository extends JpaRepository<Room, Long> {
	
	Optional<Room> findByIdAndProperty_Owner_Email(Long id,String email);
	
	List<Room> findByProperty_IdAndProperty_Owner_Email(Long propertyId,String email);
	
}
