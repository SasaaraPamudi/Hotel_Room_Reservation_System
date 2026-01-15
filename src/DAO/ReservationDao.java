package DAO;

import java.util.ArrayList;

import Entity.ReservationEntity;

public interface ReservationDao extends CrudDao<ReservationEntity,Integer>{
	boolean save(ReservationEntity reservation) throws Exception;
	
	boolean update(ReservationEntity reservation) throws Exception;
	
	boolean delete(Integer reservationID) throws Exception;
	
	ReservationEntity search(Integer reservationID) throws Exception;
	
	ArrayList<ReservationEntity> getAll() throws Exception;
	
	ArrayList<ReservationEntity> findByGuest(int guestId) throws Exception;

}
