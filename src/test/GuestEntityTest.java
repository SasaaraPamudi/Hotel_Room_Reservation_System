package test;

import org.junit.jupiter.api.Test;

import Entity.GuestEntity;

import static org.junit.jupiter.api.Assertions.*;

class GuestEntityTest {

    @Test
    void testConstructorAndGetters() {
        GuestEntity guest = new GuestEntity(
                1,
                "Dilshan",
                "Perera",
                "dilshan@example.com",
                123456789,
                "Colombo",
                10
        );

        assertEquals(1, guest.getId());
        assertEquals("Dilshan", guest.getfName());
        assertEquals("Perera", guest.getlName());
        assertEquals("dilshan@example.com", guest.getEmail());
        assertEquals(123456789, guest.getPhoneNumber());
        assertEquals("Colombo", guest.getAddress());
        assertEquals(10, guest.getDiscount());
    }

    @Test
    void testSetters() {
        GuestEntity guest = new GuestEntity();
        guest.setId(2);
        guest.setFname("Kasun");
        guest.setLanem("Fernando");
        guest.setEmail("kasun@example.com");
        guest.setPhoneNumber(987654321);
        guest.setAddress("Kandy");
        guest.setDiscount(20);

        assertEquals(2, guest.getId());
        assertEquals("Kasun", guest.getfName());
        assertEquals("Fernando", guest.getlName());
        assertEquals("kasun@example.com", guest.getEmail());
        assertEquals(987654321, guest.getPhoneNumber());
        assertEquals("Kandy", guest.getAddress());
        assertEquals(20, guest.getDiscount());
    }

    @Test
    void testToString() {
        GuestEntity guest = new GuestEntity(
                3,
                "Nimal",
                "Silva",
                "nimal@example.com",
                111222333,
                "Galle",
                15
        );

        String result = guest.toString();
        assertTrue(result.contains("id=3"));
        assertTrue(result.contains("fname=Nimal"));
        assertTrue(result.contains("lname=Silva"));
        assertTrue(result.contains("email=nimal@example.com"));
        assertTrue(result.contains("phoneNumber=111222333"));
        assertTrue(result.contains("address=Galle"));
        assertTrue(result.contains("discount=15"));
    }
}

