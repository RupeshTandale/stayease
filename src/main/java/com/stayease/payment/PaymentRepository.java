package com.stayease.payment;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

	List<Payment> findByInvoice_IdAndInvoice_Occupancy_RentalUnit_Room_Property_Owner_EmailOrderByPaymentDateDesc(
			Long invoiceId, String email);
}
