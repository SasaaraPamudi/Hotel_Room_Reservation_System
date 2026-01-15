package Service;

import java.util.ArrayList;

import DTO.GuestDTO;

public interface GuestService extends SuperService {
	
	String save(GuestDTO dto) throws Exception;
	
	String update(GuestDTO dto) throws Exception;
	
	String delete(Integer id) throws Exception;
	
	GuestDTO search(Integer id) throws Exception;
	
	ArrayList<GuestDTO> getAll() throws Exception;

}
