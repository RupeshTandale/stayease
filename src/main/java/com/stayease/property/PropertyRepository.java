package com.stayease.property;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;


public interface PropertyRepository extends JpaRepository<Property, Long> {

	
	List<Property> findByOwner_Email(String email);
	
	Optional<Property> findByIdAndOwner_Email(Long id,String email);
	
	Long countByOwner_Email(String Email);

}
