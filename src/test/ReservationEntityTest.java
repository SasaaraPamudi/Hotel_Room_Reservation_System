package test;

import DTO.RoomStatus;
import DTO.RoomType;
import Entity.GuestEntity;
import Entity.ReservationEntity;
import Entity.RoomEntity;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ReservationEntityTest {

    @Test
    void testConstructorAndGetters() {
        GuestEntity guest = new GuestEntity(1, "Dilshan", "Perera", "dilshan@example.com", 123456789, "Colombo", 10);
        RoomEntity room = new RoomEntity(101, RoomType.Single, RoomStatus.AVAILABLE, 5000.0);
        LocalDate checkIn = LocalDate.of(2026, 1, 11);
        LocalDate checkOut = LocalDate.of(2026, 1, 15);

        ReservationEntity reservation = new ReservationEntity(
                1001, guest, room, checkIn, checkOut, RoomStatus.AVAILABLE, 20000.0
        );

        assertEquals(1001, reservation.getReservationID());
        assertEquals("Dilshan", reservation.getGuest().getfName());
        assertEquals(101, reservation.getRoomNumber().getRoomNumber());
        assertEquals(RoomType.Single, reservation.getRoomNumber().getType());
        assertEquals(checkIn, reservation.getCheckInDate());
        assertEquals(checkOut, reservation.getCheckOutDate());
        assertEquals(RoomStatus.AVAILABLE, reservation.getStatus());
        assertEquals(20000.0, reservation.getTotalCost());
    }

    @Test
    void testSetters() {
        ReservationEntity reservation = new ReservationEntity();
        GuestEntity guest = new GuestEntity(2, "Kasun", "Fernando", "kasun@example.com", 987654321, "Kandy", 5);
        RoomEntity room = new RoomEntity(202, RoomType.Suite, RoomStatus.OCCUPIED, 10000.0);

        reservation.setReservationID(2002);
        reservation.setGuest(guest);
        reservation.setRoomNumber(room);
        reservation.setCheckInDate(LocalDate.of(2026, 2, 1));
        reservation.setCheckOutDate(LocalDate.of(2026, 2, 5));
        reservation.setRoomStatus(RoomStatus.OCCUPIED);
        reservation.setTotalCost(40000.0);

        assertEquals(2002, reservation.getReservationID());
        assertEquals("Kasun", reservation.getGuest().getfName());
        assertEquals(202, reservation.getRoomNumber().getRoomNumber());
        assertEquals(RoomType.Suite, reservation.getRoomNumber().getType());
        assertEquals(LocalDate.of(2026, 2, 1), reservation.getCheckInDate());
        assertEquals(LocalDate.of(2026, 2, 5), reservation.getCheckOutDate());
        assertEquals(RoomStatus.OCCUPIED, reservation.getStatus());
        assertEquals(40000.0, reservation.getTotalCost());
    }



    @Test
    void testDefaultConstructor() {
        ReservationEntity reservation = new ReservationEntity();
        assertNull(reservation.getGuest());
        assertNull(reservation.getRoomNumber());
        assertNull(reservation.getCheckInDate());
        assertNull(reservation.getCheckOutDate());
        assertNull(reservation.getStatus());
        assertEquals(0, reservation.getReservationID());
        assertEquals(0.0, reservation.getTotalCost());
    }

    @Test
    void testUpdateReservationDates() {
        ReservationEntity reservation = new ReservationEntity();
        reservation.setCheckInDate(LocalDate.of(2026, 4, 1));
        reservation.setCheckOutDate(LocalDate.of(2026, 4, 10));

        assertEquals(LocalDate.of(2026, 4, 1), reservation.getCheckInDate());
        assertEquals(LocalDate.of(2026, 4, 10), reservation.getCheckOutDate());
    }
}

