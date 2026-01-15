package DAO;

import java.util.ArrayList;

import Entity.GuestEntity;

public interface GuestDao extends CrudDao<GuestEntity, Integer> {
	boolean save(GuestEntity guest) throws Exception;
	
	boolean update(GuestEntity guest) throws Exception;
	
	boolean delete(Integer guestId) throws Exception;
	
	GuestEntity search(Integer guestId) throws Exception;
	
	ArrayList<GuestEntity> getAll() throws Exception;
	
	GuestEntity findByGuestFNameAndLName(String fname, String lname) throws Exception;
	
	

}
