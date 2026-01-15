package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import DTO.RoomDTO;
import DTO.RoomType;
import DTO.RoomStatus;
import Service.RoomService;
import Service.RoomServiceImpl;
import java.util.ArrayList;

class RoomServiceTest {

    private RoomService roomService;

    @BeforeEach
    void setUp() {
        roomService = new RoomServiceImpl();
    }

    @Test
    void testSaveAndSearchRoom() throws Exception {
        RoomDTO dto = new RoomDTO(10, RoomType.Double, RoomStatus.AVAILABLE, 15000.0);

        String result = roomService.save(dto);
        assertEquals("Success", result);

        RoomDTO searched = roomService.search(10);
        assertNotNull(searched);

        assertEquals(RoomType.Double, searched.getType());
        assertEquals(15000.0, searched.getPricePerNight());
    }

    @Test
    void testUpdateRoom() throws Exception {
        RoomDTO dto = new RoomDTO(10, RoomType.Double, RoomStatus.OCCUPIED, 16500.0);
        
        String result = roomService.update(dto);
        assertEquals("Success", result);

        RoomDTO updated = roomService.search(10);
        assertEquals(RoomStatus.OCCUPIED, updated.getStatus());
        assertEquals(16500.0, updated.getPricePerNight());
    }

    @Test
    void testGetAllRooms() throws Exception {
        ArrayList<RoomDTO> list = roomService.getAll();
        assertNotNull(list);
    }

    @Test
    void testDeleteRoom() throws Exception {
        String result = roomService.delete(10);

        assertNotNull(result);
    }
}