package com.stayease.rentalUnit;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;

@Repository
public interface RentalUnitRepository extends JpaRepository<RentalUnit, Long> {

	
	List<RentalUnit> findByRoom_IdAndRoom_Property_Owner_Email(Long id, String email);
	
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	Optional<RentalUnit> findByIdAndRoom_Property_Owner_Email(Long id, String email);
	
	Long countByRoom_Property_Owner_Email(String email);
	
	Long countByRoom_Property_Owner_EmailAndUnitStatus(String email, RentalUnitStatus status);
	
}
