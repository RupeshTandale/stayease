package com.stayease.tenant;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, Long> {

	List<Tenant> findByOwner_email(String email);
	
	Optional<Tenant> findByIdAndOwner_Email(Long id, String email); 
	
	Long countByOwner_Email(String email);
}
