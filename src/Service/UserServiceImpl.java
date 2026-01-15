package Service;

import java.util.ArrayList;

import DAO.DaoFactory;
import DAO.DaoTypes;
import DAO.UserDao;
import DTO.UserDTO;
import Entity.UserEntity;

public class UserServiceImpl implements UserService {

    private final UserDao userDao =
            (UserDao) DaoFactory.getInstance().getDao(DaoTypes.GUEST);

    @Override
    public String save(UserDTO dto) throws Exception {
        UserEntity user = new UserEntity(
                dto.getUserID(),
                dto.getUserName(),
                dto.getPassword(),
                dto.getRole()
        );
        return userDao.save(user) ? "Success" : "Failed";
    }

    @Override
    public String update(UserDTO dto) throws Exception {
        UserEntity user = new UserEntity(
                dto.getUserID(),
                dto.getUserName(),
                dto.getPassword(),
                dto.getRole()
        );
        return userDao.update(user) ? "Success" : "Failed";
    }

    @Override
    public String delete(Integer userID) throws Exception {
        return userDao.delete(userID) ? "Success" : "Failed";
    }

    @Override
    public UserDTO search(Integer userID) throws Exception {
        UserEntity user = userDao.search(userID);
        if (user != null) {
            return new UserDTO(
                    user.getUserID(),
                    user.getUserName(),
                    user.getPassword(),
                    user.getRole()
            );
        }
        return null;
    }


    @Override
    public UserDTO login(String username, String password) throws Exception {
        UserEntity user = userDao.findByUsernameAndPassword(username, password);
        if (user != null) {
            return new UserDTO(
                    user.getUserID(),
                    user.getUserName(),
                    user.getPassword(),
                    user.getRole()
            );
        }
        return null;
    }



    @Override
    public ArrayList<UserDTO> getAll() throws Exception {
        ArrayList<UserEntity> users = userDao.getAll();
        ArrayList<UserDTO> dtos = new ArrayList<>();
        for (UserEntity user : users) {
            dtos.add(new UserDTO(
                    user.getUserID(),
                    user.getUserName(),
                    user.getPassword(),
                    user.getRole()
            ));
        }
        return dtos;
    }
}
