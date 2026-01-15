package Entity;

import java.time.LocalDate;

import DTO.RoomStatus;

public class ReservationEntity {
	private int reservationID;
	private GuestEntity guest;
	private RoomEntity roomNumber;
	private LocalDate checkInDate;
	private LocalDate checkOutDate;
	private RoomStatus status;
	private double totalCost;
	
	public ReservationEntity(int reservationID, GuestEntity guest, RoomEntity roomNumber, LocalDate checkInDate, LocalDate checkOutDate, RoomStatus status, double totalCost) {
		this.reservationID = reservationID;
		this.guest = guest;
		this.roomNumber = roomNumber;
		this.checkInDate = checkInDate;
		this.checkOutDate = checkOutDate;
		this.status = status;
		this.totalCost = totalCost;
	}
	
	public ReservationEntity() {}
	
	public int getReservationID() {
		return reservationID;
	}
	
	public GuestEntity getGuest() {
		return guest;
	}
	
	public RoomEntity getRoomNumber() {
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
	
	public void setGuest(GuestEntity guest) {
		this.guest = guest;
		
	}
	
	public void setRoomNumber(RoomEntity roomNumber) {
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
		return "ReservationEntity [reservationID=" + reservationID + ", guest=" + guest + ", roomNumber=" + roomNumber
				+ ", checkInDate=" + checkInDate + ", checkOutDate=" + checkOutDate + ", status=" + status
				+ ", totalCost=" + totalCost + "]";
	}
	

}