package Service;

import DAO.DaoFactory;
import DAO.DaoTypes;
import DAO.UserDao;
import Entity.UserEntity;

public class LoginServiceImpl implements LoginService {
    private final UserDao userDao;
    public LoginServiceImpl() {
        this.userDao = (UserDao) DaoFactory.getInstance().getDao(DaoTypes.USER);
    }

    @Override
    public boolean authenticate(String username, String password) throws Exception {
        if (this.userDao == null) {
            throw new Exception("Critical Error: UserDao could not be initialized by the DaoFactory.");
        }
        UserEntity user = userDao.findByUsernameAndPassword(username, password);
        return user != null;
    }
}