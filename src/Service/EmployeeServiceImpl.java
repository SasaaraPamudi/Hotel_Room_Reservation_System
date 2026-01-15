package Service;

import java.util.ArrayList;

import DAO.DaoFactory;
import DAO.DaoTypes;
import DAO.EmployeeDao;
import DTO.EmployeeDTO;
import Entity.EmployeeEntity;

public class EmployeeServiceImpl implements EmployeeService{
	
	private final EmployeeDao employeeDao = (EmployeeDao) DaoFactory.getInstance().getDao(DaoTypes.EMPLOYEE);

	@Override
	public String save(EmployeeDTO dto) throws Exception {
		EmployeeEntity employee = new EmployeeEntity(
				dto.getId(),
				dto.getfName(),
				dto.getlName(),
				dto.getEmail(),
				dto.getPhoneNumber(),
				dto.getSalary(),
				dto.getJob()
				);
		return employeeDao.save(employee) ? "Success" : "Failed";
	}

	@Override
	public String update(EmployeeDTO dto) throws Exception {
		EmployeeEntity employee = new EmployeeEntity(
				dto.getId(),
				dto.getfName(),
				dto.getlName(),
				dto.getEmail(),
				dto.getPhoneNumber(),
				dto.getSalary(),
				dto.getJob());
		return employeeDao.update(employee) ? "Success" : "Failed";
	}

	@Override
	public String delete(Integer id) throws Exception {
		return employeeDao.delete(id) ? "Success" : "Failed";
	}

	@Override
	public EmployeeDTO search(Integer id) throws Exception {
		EmployeeEntity employee = employeeDao.search(id);
		if(employee != null) {
			return new EmployeeDTO(
					employee.getId(),
					employee.getfName(),
					employee.getlName(),
					employee.getEmail(),
					employee.getPhoneNumber(),
					employee.getSalary(),
					employee.getJob()
					
					);
		}
		return null;
	}

	@Override
	public ArrayList<EmployeeDTO> getAll() throws Exception {
		ArrayList<EmployeeEntity> employee = employeeDao.getAll();
		ArrayList<EmployeeDTO> dtos = new ArrayList<>();
		for(EmployeeEntity employees : employee) {
			dtos.add(new EmployeeDTO(
					employees.getId(),
					employees.getfName(),
					employees.getlName(),
					employees.getEmail(),
					employees.getPhoneNumber(),
					employees.getSalary(),
					employees.getJob()
					));
		}
		return dtos;
	}

}
