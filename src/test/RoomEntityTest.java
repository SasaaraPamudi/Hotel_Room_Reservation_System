package test;

import DTO.RoomStatus;
import DTO.RoomType;
import Entity.RoomEntity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomEntityTest {

    @Test
    void testConstructorAndGetters() {
        RoomEntity room = new RoomEntity(101, RoomType.Double, RoomStatus.AVAILABLE, 5000.0);

        assertEquals(101, room.getRoomNumber());
        assertEquals(RoomType.Double, room.getType());
        assertEquals(RoomStatus.AVAILABLE, room.getStatus());
        assertEquals(5000.0, room.getPricePerNight());
    }

    @Test
    void testSetters() {
        RoomEntity room = new RoomEntity();
        room.setRoomNumber(202);
        room.setType(RoomType.Suite);
        room.setStatus(RoomStatus.AVAILABLE);
        room.setPricePerNight(10000.0);

        assertEquals(202, room.getRoomNumber());
        assertEquals(RoomType.Suite, room.getType());
        assertEquals(RoomStatus.AVAILABLE, room.getStatus());
        assertEquals(10000.0, room.getPricePerNight());
    }

    @Test
    void testCalculatePriceForStay() {
        RoomEntity room = new RoomEntity(303, RoomType.Standard, RoomStatus.AVAILABLE, 3000.0);
        double cost = room.getPricePerNight() * 3;
        assertEquals(9000.0, cost);
    }

 

    @Test
    void testDefaultConstructor() {
        RoomEntity room = new RoomEntity();
        assertEquals(0, room.getRoomNumber());
        assertNull(room.getType());
        assertNull(room.getStatus());
        assertEquals(0.0, room.getPricePerNight());
    }
}

