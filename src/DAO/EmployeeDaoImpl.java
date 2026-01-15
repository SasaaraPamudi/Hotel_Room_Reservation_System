package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;

import DB.DBConnection;
import Entity.EmployeeEntity;
import java.sql.*;

public class EmployeeDaoImpl implements EmployeeDao{

	@Override
	public boolean save(EmployeeEntity employee) throws Exception {
		String query = "INSERT INTO employees(id, fname, lname, email, phone_number, salary, job_title) VALUES (?,?,?,?,?,?,?)";
		try(Connection connection = DBConnection.getConnection();
			PreparedStatement stmt = connection.prepareStatement(query)){
			stmt.setInt(1, employee.getId());
			stmt.setString(2, employee.getfName());
			stmt.setString(3, employee.getlName());
			stmt.setString(4,  employee.getEmail());
			stmt.setInt(5, employee.getPhoneNumber());
			stmt.setDouble(6, employee.getSalary());
			stmt.setString(7, employee.getJob());
			return stmt.executeUpdate()>0;
			
		}
		
	}

	@Override
	public boolean update(EmployeeEntity employee) throws Exception {
		String query = "UPDATE employees SET fname=?, lname=?, email=?, phone_number=?, salary=?, job_title=? WHERE id=?";
		try(Connection connection = DBConnection.getConnection();
			PreparedStatement stmt = connection.prepareStatement(query)){
			
			stmt.setString(1,employee.getfName());
			stmt.setString(2, employee.getlName());
			stmt.setString(3, employee.getEmail());
			stmt.setInt(4, employee.getPhoneNumber());
			stmt.setDouble(5,  employee.getSalary());
			stmt.setString(6, employee.getJob());
			stmt.setInt(7,  employee.getId());
			return stmt.executeUpdate()>0;
		}
		
		
	}

	@Override
	public boolean delete(Integer employeeId) throws Exception {
		String query = "DELETE FROM employees WHERE id=?";
		try(Connection connection = DBConnection.getConnection();
			PreparedStatement stmt = connection.prepareStatement(query)){
			
			stmt.setInt(1, employeeId);
			return stmt.executeUpdate()>0;
		}
		
		
	}


	@Override
	public ArrayList<EmployeeEntity> getAll() throws Exception {
		String query = "SELECT * FROM employees";
		ArrayList<EmployeeEntity> employeeList = new ArrayList<>();
		
		try (Connection connection = DBConnection.getConnection();
	             Statement stmt = connection.createStatement();
	             ResultSet rs = stmt.executeQuery(query)){
			
			while(rs.next ()) {
				employeeList.add(new EmployeeEntity(
						rs.getInt("id"),
						rs.getString("fname"),
						rs.getString("lname"),
						rs.getString("email"),
						rs.getInt("phone_number"),
						rs.getDouble("salary"),
						rs.getString("job_title")
						
				));
			}
		}
		
		
		return employeeList;
	}

	
	@Override
	public EmployeeEntity search(Integer id) throws Exception {
		 String query = "SELECT * FROM employees WHERE id=?";
	        try (Connection connection = DBConnection.getConnection();
	             PreparedStatement stmt = connection.prepareStatement(query)){
	        	stmt.setInt(1, id);
	        	ResultSet rs = stmt.executeQuery();
	        	if(rs.next()) {
	        		return new EmployeeEntity(
	        				rs.getInt("id"),
	    	        		rs.getString("fname"),
	    	        		rs.getString("lname"),
	    	        		rs.getString("email"),
	    	        		rs.getInt("phone_number"),
	    	        		rs.getDouble("salary"),
	    	        		rs.getString("job_title")
	        				);
	        	}
	        	
	        }
		return null;
	}

	
	
	


	
}
