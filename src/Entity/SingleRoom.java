package Entity;

import DTO.RoomStatus;
import DTO.RoomType;

public class SingleRoom extends RoomEntity{
	public SingleRoom(int roomNumber, RoomType Type, RoomStatus status, double pricePerNight) {
		super(roomNumber,Type, status, pricePerNight);
	}

	@Override
	public double calculatePriceForStay(int numberOfNights) {
		return this.getPricePerNight()*numberOfNights;
	}

}
