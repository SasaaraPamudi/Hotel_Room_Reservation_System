package Service;

import DTO.RoomDTO;
import java.util.ArrayList;

public interface RoomService extends SuperService {
    String save(RoomDTO dto) throws Exception;
    
    String update(RoomDTO dto) throws Exception;
    
    String delete(Integer roomNumber) throws Exception;
    
    RoomDTO search(Integer roomNumber) throws Exception;
    
    ArrayList<RoomDTO> getAll() throws Exception;
}