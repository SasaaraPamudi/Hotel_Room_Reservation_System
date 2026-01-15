package Entity;

import DTO.RoomStatus;
import DTO.RoomType;

public class DoubleRoom extends RoomEntity {
	public DoubleRoom(int roomNumber, RoomType Type, RoomStatus status, double pricePerNight) {
		super(roomNumber,Type, status, pricePerNight);
	}

	@Override
	public double calculatePriceForStay(int numberOfNights) {
		return this.getPricePerNight()*numberOfNights;
	}

}
