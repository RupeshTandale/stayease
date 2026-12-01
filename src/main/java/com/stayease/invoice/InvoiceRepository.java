package com.stayease.invoice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

	boolean existsByOccupancyIdAndBillingMonth(Long occupancyId, LocalDate billingMonth);

	List<Invoice> findByOccupancy_RentalUnit_Room_Property_Owner_Email(String email);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	Optional<Invoice> findByIdAndOccupancy_RentalUnit_Room_Property_Owner_Email(Long id, String email);
	
	
	@Query("""
			SELECT COALESCE(SUM(i.totalAmount),0)
			FROM Invoice i
			WHERE i.occupancy.rentalUnit.room.property.owner.email = :email
		""")
	BigDecimal calculateTotalInvoiced(@Param("email") String email);
	
	@Query("""
			SELECT COALESCE(SUM(i.paidAmount),0)
			FROM Invoice i
			WHERE i.occupancy.rentalUnit.room.property.owner.email = :email
		""")
	BigDecimal calculateTotalCollected(@Param("email") String email);
	
	@Query("""
		SELECT COALESCE(SUM(i.totalAmount - i.paidAmount),0)
		FROM Invoice i
		WHERE i.occupancy.rentalUnit.room.property.owner.email = :email
	""")
	BigDecimal calculateTotalOutstanding(@Param("email") String email);
	
	@Query("""
		SELECT COUNT(i)
		FROM Invoice i
		WHERE i.occupancy.rentalUnit.room.property.owner.email = :email
		AND i.dueDate < :date
		AND i.paidAmount < i.totalAmount	
			
			""")
	Long countOverDueInvoices(
			@Param("email") String email,
			@Param("date") LocalDate today
			);
	
}
