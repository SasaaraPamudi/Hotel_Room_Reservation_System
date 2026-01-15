package DAO;

import java.util.ArrayList;

import Entity.UserEntity;
import Role.Role;

public interface UserDao extends CrudDao<UserEntity, Integer>{
	boolean save(UserEntity user) throws Exception;

    boolean update(UserEntity user) throws Exception;

    boolean delete(Integer userId) throws Exception;

    UserEntity search(Integer userId) throws Exception;

    ArrayList<UserEntity> getAll() throws Exception;
    
    UserEntity findByUsername(String username) throws Exception;

    ArrayList<UserEntity> findByRole(Role role) throws Exception;

    UserEntity findByUsernameAndPassword(String username, String password) throws Exception;

}
