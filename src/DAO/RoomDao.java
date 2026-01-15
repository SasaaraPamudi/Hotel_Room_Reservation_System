package DAO;

import java.util.ArrayList;

import Entity.RoomEntity;

public interface RoomDao extends CrudDao<RoomEntity, Integer> {
	boolean save(RoomEntity room) throws Exception;
	
	boolean update(RoomEntity room) throws Exception;
	
	boolean delete(Integer id) throws Exception;
	
	RoomEntity search(Integer id) throws Exception;
	
	ArrayList<RoomEntity> getAll() throws Exception;

}
