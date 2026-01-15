package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import DTO.EmployeeDTO;
import Service.EmployeeService;
import Service.EmployeeServiceImpl;
import java.util.ArrayList;

class EmployeeServiceTest {

    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        employeeService = new EmployeeServiceImpl();
    }

    @Test
    void testSaveAndSearchEmployee() throws Exception {
        EmployeeDTO dto = new EmployeeDTO(101, "Jane", "Doe", "JaneDoe@gmail.com", 0716500760, 45000.0, "Receptionist");

        String result = employeeService.save(dto);
        assertEquals("Success", result);

        EmployeeDTO searched = employeeService.search(101);
        assertNotNull(searched);
        assertEquals("Jane Doe", searched.getfName());
    }

    @Test
    void testGetAllEmployees() throws Exception {
        ArrayList<EmployeeDTO> list = employeeService.getAll();

        assertNotNull(list);
    }

    @Test
    void testDeleteEmployee() throws Exception {

        String result = employeeService.delete(101);
        
        assertNotNull(result);
    }
}