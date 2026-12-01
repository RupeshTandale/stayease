package com.stayease.occupancy;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OccupancyRepository extends JpaRepository<Occupancy, Long> {

	List<Occupancy> findByRentalUnit_Room_Property_Owner_Email(String email);  
	
	Optional<Occupancy> findByIdAndRentalUnit_Room_Property_Owner_Email(Long id, String email);

	Long countByRentalUnit_Room_Property_Owner_EmailAndOccupancyStatus(String email, OccupancyStatus status);

}
