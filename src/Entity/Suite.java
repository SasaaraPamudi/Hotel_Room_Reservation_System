package Entity;

import DTO.RoomStatus;
import DTO.RoomType;

public class Suite extends RoomEntity {
	public Suite(int roomNumber, RoomType Type, RoomStatus status, double pricePerNight) {
		super(roomNumber,Type, status, pricePerNight);
	}

	@Override
	public double calculatePriceForStay(int numberOfNights) {
		return (this.getPricePerNight() + 5000.0)*numberOfNights;
	}

}
