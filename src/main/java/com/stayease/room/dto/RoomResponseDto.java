package com.stayease.room.dto;

import java.time.LocalDateTime;

public class RoomResponseDto {
	
	private Long id;
	private String roomNumber;
	private Integer floor;
	private boolean isActive;
	private LocalDateTime createdAt;
	
	public RoomResponseDto(Long id, String roomNumber, Integer floor, boolean isActive, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.roomNumber = roomNumber;
		this.floor = floor;
		this.isActive = isActive;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public String getRoomNumber() {
		return roomNumber;
	}

	public Integer getFloor() {
		return floor;
	}

	public boolean isActive() {
		return isActive;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	
	
	
	
}
