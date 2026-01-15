package test;

import Role.Role;
import org.junit.jupiter.api.Test;

import Entity.UserEntity;

import static org.junit.jupiter.api.Assertions.*;

class UserEntityTest {

    @Test
    void testConstructorAndGetters() {
        UserEntity user = new UserEntity(1, "Dilshan", "secret123", Role.ADMIN);

        assertEquals(1, user.getUserID());
        assertEquals("Dilshan", user.getUserName());
        assertEquals("secret123", user.getPassword());
        assertEquals(Role.ADMIN, user.getRole());
    }

    @Test
    void testSetters() {
        UserEntity user = new UserEntity(0, "", "", Role.GUEST);

        user.setUserID(2);
        user.setUserName("Kasun");
        user.setPassword("pass456");
        user.setRole(Role.EMPLOYEE);

        assertEquals(2, user.getUserID());
        assertEquals("Kasun", user.getUserName());
        assertEquals("pass456", user.getPassword());
        assertEquals(Role.EMPLOYEE, user.getRole());
    }

  

    @Test
    void testDefaultValues() {
        UserEntity user = new UserEntity(0, null, null, null);

        assertEquals(0, user.getUserID());
        assertNull(user.getUserName());
        assertNull(user.getPassword());
        assertNull(user.getRole());
    }

    @Test
    void testUpdatePassword() {
        UserEntity user = new UserEntity(4, "Dilshan", "oldPass", Role.ADMIN);
        user.setPassword("newPass");

        assertEquals("newPass", user.getPassword());
    }
}

