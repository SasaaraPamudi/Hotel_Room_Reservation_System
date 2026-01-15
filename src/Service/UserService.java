package Service;

import java.util.ArrayList;

import DTO.UserDTO;

public interface UserService extends SuperService {
	String save(UserDTO dto) throws Exception;

    String update(UserDTO dto) throws Exception;

    String delete(Integer userID) throws Exception;

    UserDTO search(Integer userID) throws Exception;

    UserDTO login(String username, String password) throws Exception;

    ArrayList<UserDTO> getAll() throws Exception;

}
