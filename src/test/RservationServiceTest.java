package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import DTO.ReservationDTO;
import DTO.GuestDTO;
import DTO.RoomDTO;
import DTO.RoomStatus;
import Service.ReservationService;
import Service.ReservationServiceImpl;

import java.time.LocalDate;
import java.util.ArrayList;

class ReservationServiceTest {

    private ReservationService reservationService;

    @BeforeEach
    void setUp() {
        reservationService = new ReservationServiceImpl();
    }

    @Test
    void testSaveAndSearchReservation() throws Exception {
        // 1. Create dependency objects (IDs must exist in your DB)
        GuestDTO guest = new GuestDTO();
        guest.setId(201); // Existing Guest ID from your Guest test

        RoomDTO room = new RoomDTO();
        room.setRoomNumber(10); // Assume Room 10 exists in your Room table

        // 2. Create ReservationDTO matching your constructor
        ReservationDTO dto = new ReservationDTO(
            501, 
            guest, 
            room, 
            LocalDate.now(), 
            LocalDate.now().plusDays(2), 
            RoomStatus.OCCUPIED, 
            15000.0
        );

        // 3. Test Save
        String result = reservationService.save(dto);
        // Note: Your Service returns specific messages based on room availability
        assertTrue(result.equals("Success") || result.contains("occupied"));

        // 4. Test Search
        ReservationDTO searched = reservationService.search(501);
        if (result.equals("Success")) {
            assertNotNull(searched);
            assertEquals(501, searched.getReservationID());
            assertEquals(201, searched.getGuest().getId());
        }
    }

    @Test
    void testGetAllReservations() throws Exception {
        ArrayList<ReservationDTO> list = reservationService.getAll();
        assertNotNull(list);
    }

    @Test
    void testDeleteReservation() throws Exception {
        // Cleaning up the test reservation
        String result = reservationService.delete(501);
        assertNotNull(result);
    }
}