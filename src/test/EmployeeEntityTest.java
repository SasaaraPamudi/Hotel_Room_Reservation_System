package test;

import org.junit.jupiter.api.Test;

import Entity.EmployeeEntity;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeEntityTest {

    @Test
    void testConstructorAndGetters() {
        EmployeeEntity emp = new EmployeeEntity(
                1,
                "Dilshan",
                "Perera",
                "dilshan@example.com",
                123456789,
                75000.0,
                "Manager"
        );

        assertEquals(1, emp.getId());
        assertEquals("Dilshan", emp.getfName());
        assertEquals("Perera", emp.getlName());
        assertEquals("dilshan@example.com", emp.getEmail());
        assertEquals(123456789, emp.getPhoneNumber());
        assertEquals(75000.0, emp.getSalary());
        assertEquals("Manager", emp.getJob());
    }

    @Test
    void testSetters() {
        EmployeeEntity emp = new EmployeeEntity();
        emp.setId(2);
        emp.setFname("Kasun");
        emp.setLanem("Fernando");
        emp.setEmail("kasun@example.com");
        emp.setPhoneNumber(987654321);
        emp.setSalary(50000.0);
        emp.setJob("Receptionist");

        assertEquals(2, emp.getId());
        assertEquals("Kasun", emp.getfName());
        assertEquals("Fernando", emp.getlName());
        assertEquals("kasun@example.com", emp.getEmail());
        assertEquals(987654321, emp.getPhoneNumber());
        assertEquals(50000.0, emp.getSalary());
        assertEquals("Receptionist", emp.getJob());
    }

    @Test
    void testToString() {
        EmployeeEntity emp = new EmployeeEntity(
                3,
                "Nimal",
                "Silva",
                "nimal@example.com",
                111222333,
                60000.0,
                "Chef"
        );

        String result = emp.toString();
        assertTrue(result.contains("id=3"));
        assertTrue(result.contains("fname=Nimal"));
        assertTrue(result.contains("lname=Silva"));
        assertTrue(result.contains("email=nimal@example.com"));
        assertTrue(result.contains("phoneNumber=111222333"));
        assertTrue(result.contains("salary=60000.0"));
        assertTrue(result.contains("Job=Chef"));
    }
}

