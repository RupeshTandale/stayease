package com.stayease.rentalUnit;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.stayease.room.Room;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "rental_unit")
public class RentalUnit {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String unitNumber;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private RentalUnitType unitType;
	
	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal monthlyRent;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private RentalUnitStatus unitStatus = RentalUnitStatus.AVAILABLE;

	private LocalDateTime createdAt;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "room_id",nullable = false)
	private Room room;
	
	public RentalUnit() {
		
	}
	
	@PrePersist
	public void onCreate() {
		createdAt = LocalDateTime.now();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUnitNumber() {
		return unitNumber;
	}

	public void setUnitNumber(String unitNumber) {
		this.unitNumber = unitNumber;
	}

	public RentalUnitType getUnitType() {
		return unitType;
	}

	public void setUnitType(RentalUnitType unitType) {
		this.unitType = unitType;
	}

	public BigDecimal getMonthlyRent() {
		return monthlyRent;
	}

	public void setMonthlyRent(BigDecimal monthlyRent) {
		this.monthlyRent = monthlyRent;
	}

	public RentalUnitStatus getUnitStatus() {
		return unitStatus;
	}

	public void setUnitStatus(RentalUnitStatus unitStatus) {
		this.unitStatus = unitStatus;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Room getRoom() {
		return room;
	}

	public void setRoom(Room room) {
		this.room = room;
	}
	
	

}
