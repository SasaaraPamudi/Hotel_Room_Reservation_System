package Service;

import java.util.ArrayList;

import DTO.ReservationDTO;

public interface ReservationService extends SuperService {
	String save(ReservationDTO dto) throws Exception;
	
	String update(ReservationDTO dto) throws Exception;
	
	String delete(Integer id) throws Exception;
	
	ReservationDTO search(Integer id) throws Exception;
	
	ArrayList<ReservationDTO> getAll() throws Exception;
	
	ArrayList<ReservationDTO> getReservationsByGuests(Integer id) throws Exception;
	

}
