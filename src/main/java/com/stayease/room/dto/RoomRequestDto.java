package com.stayease.room.dto;

import jakarta.validation.constraints.NotBlank;

public class RoomRequestDto {
	
	@NotBlank(message = "Room number is required.")
	private String roomNumber;
	
	private Integer floor;

	public String getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(String roomNumber) {
		this.roomNumber = roomNumber;
	}

	public Integer getFloor() {
		return floor;
	}

	public void setFloor(Integer floor) {
		this.floor = floor;
	}
	
	
	
}
