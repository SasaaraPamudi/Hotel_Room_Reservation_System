package DAO;

import java.util.ArrayList;

import Entity.EmployeeEntity;

public interface EmployeeDao extends CrudDao<EmployeeEntity,Integer> {
	boolean save(EmployeeEntity employee) throws Exception;
	
	boolean update(EmployeeEntity employee) throws Exception;
	
	boolean delete(Integer employeeId) throws Exception;
	
	EmployeeEntity search(Integer employeeId) throws Exception;
	
	ArrayList<EmployeeEntity> getAll() throws Exception;
	
	

}
