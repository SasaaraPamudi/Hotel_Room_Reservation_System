package Entity;

import DTO.RoomStatus;
import DTO.RoomType;

public class RoomEntity {
	private int roomNumber;
	private RoomType Type;
	private RoomStatus status;
	private double pricePerNight;
	
	public  RoomEntity(int roomNumber, RoomType Type, RoomStatus status, double pricePerNight) {
		this.roomNumber = roomNumber;
		this.Type = Type;
		this.status = status;
		this.pricePerNight = pricePerNight;
		
	}
	
	public RoomEntity() {
		
	}
	
	public double calculatePriceForStay(int numberOfNights) {
		return 0;
	}
	
	public int getRoomNumber() {
		return roomNumber;
	}
	
	public RoomType getType() {
		return Type;
	}
	
	public RoomStatus getStatus() {
		return status;
		
	}
	
	public double getPricePerNight() {
		return pricePerNight;
	}
	
	public void setRoomNumber(int RoomNumber) {
		this.roomNumber = RoomNumber;
	}
	
	public void setType(RoomType Type) {
		this.Type = Type;
	}
	
	public void setStatus(RoomStatus status) {
		this.status = status;
	}
	
	public void setPricePerNight(double pricePerNight) {
		this.pricePerNight = pricePerNight;
	}

	@Override
	public String toString() {
		return "RoomEntity [roomNumber=" + roomNumber + ", Type=" + Type + ", status=" + status + ", pricePerNight="
				+ pricePerNight + "]";
	}
	
	

}
