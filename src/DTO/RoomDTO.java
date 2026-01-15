package DTO;

public class RoomDTO {
	private int roomNumber;
	private RoomType Type;
	private RoomStatus status;
	private double pricePerNight;
	
	public  RoomDTO(int roomNumber, RoomType Type, RoomStatus status, double pricePerNight) {
		this.roomNumber = roomNumber;
		this.Type = Type;
		this.status = status;
		this.pricePerNight = pricePerNight;
		
	}
	
	public RoomDTO() {
		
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
	
	public void setroomStatus(RoomStatus status) {
		this.status = status;
	}
	
	public void setPricePerNight(double pricePerNight) {
		this.pricePerNight = pricePerNight;
	}

	@Override
	public String toString() {
		return "RoomDTO [roomNumber=" + roomNumber + ", Type=" + Type + ", status=" + status + ", pricePerNight="
				+ pricePerNight + "]";
	}
	
	

}
