package DTO;

import java.time.LocalDate;

public class ReservationDTO {
	private int reservationID;
	private GuestDTO guest;
	private RoomDTO roomNumber;
	private LocalDate checkInDate;
	private LocalDate checkOutDate;
	private RoomStatus status;
	private double totalCost;
	
	public ReservationDTO(int reservationID, GuestDTO guest, RoomDTO roomNumber, LocalDate checkInDate, LocalDate checkOutDate, RoomStatus status, double totalCost) {
		this.reservationID = reservationID;
		this.guest = guest;
		this.roomNumber = roomNumber;
		this.checkInDate = checkInDate;
		this.checkOutDate = checkOutDate;
		this.status = status;
		this.totalCost = totalCost;
	}
	
	public ReservationDTO() {}
	
	public int getReservationID() {
		return reservationID;
	}
	
	public GuestDTO getGuest() {
		return guest;
	}
	
	public RoomDTO getRoomNumber() {
		return roomNumber;
	}
	
	public LocalDate getCheckInDate() {
		return checkInDate;
	}
	
	public LocalDate getCheckOutDate() {
		return checkOutDate;
	}
	
	public RoomStatus getStatus() {
		return status;
	}
	
	public double getTotalCost() {
		return totalCost;
	}
	
	public void setReservationID(int reservationID) {
		this.reservationID = reservationID;
	}
	
	public void setGuest(GuestDTO guest) {
		this.guest = guest;
		
	}
	
	public void setRoomNumber(RoomDTO roomNumber) {
		this.roomNumber = roomNumber;
	}
	
	public void setCheckInDate(LocalDate checkInDate) {
		this.checkInDate = checkInDate;
	}
	
	public void setCheckOutDate(LocalDate checkOutDate) {
		this.checkOutDate = checkOutDate;
	}
	
	public void setRoomStatus(RoomStatus status) {
		this.status = status;
	}
	
	public void setTotalCost(double totalcost) {
		this.totalCost = totalcost;
	}

	@Override
	public String toString() {
		return "ReservationDTO [reservationID=" + reservationID + ", guest=" + guest + ", roomNumber=" + roomNumber
				+ ", checkInDate=" + checkInDate + ", checkOutDate=" + checkOutDate + ", status=" + status
				+ ", totalCost=" + totalCost + "]";
	}
	
	
	

}
