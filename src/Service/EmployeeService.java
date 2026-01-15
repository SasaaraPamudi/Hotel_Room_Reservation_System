package Service;

import java.util.ArrayList;

import DTO.EmployeeDTO;

public interface EmployeeService extends SuperService {
	
	String save(EmployeeDTO dto) throws Exception;
	
	String update(EmployeeDTO dto) throws Exception;
	
	String delete(Integer id) throws Exception;
	
	EmployeeDTO search(Integer id) throws Exception;
	
	ArrayList<EmployeeDTO> getAll() throws Exception;
	
	

}
