package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import DB.DBConnection;
import Entity.UserEntity;
import Role.Role;

public class UserDaoImpl implements UserDao{

	@Override
	public boolean save(UserEntity user) throws Exception {
		String query = "INSERT INTO users (user_id, username, password, role) VALUES (?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, user.getUserID());
            stmt.setString(2, user.getUserName());
            stmt.setString(3, user.getPassword());
            stmt.setString(4, user.getRole().name());

            return stmt.executeUpdate() > 0;
        }

	}

	@Override
	public boolean update(UserEntity user) throws Exception {
		String query = "UPDATE users SET username=?, password=?, role=? WHERE user_id=?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, user.getUserName());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getRole().name());
            stmt.setInt(4, user.getUserID());

            return stmt.executeUpdate() > 0;
        }
	}

	@Override
	public boolean delete(Integer userId) throws Exception {
		String query = "DELETE FROM users WHERE user_id=?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, userId);
            return stmt.executeUpdate() > 0;
        }
	}

	@Override
	public UserEntity search(Integer userId) throws Exception {
		String query = "SELECT * FROM users WHERE user_id=?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToUser(rs);
            }
        }
        return null;
    }

	@Override
	public ArrayList<UserEntity> getAll() throws Exception {
		String query = "SELECT * FROM users";
        ArrayList<UserEntity> userList = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                userList.add(mapResultSetToUser(rs));
            }
        }
        return userList;
    }

	@Override
    public UserEntity findByUsername(String username) throws Exception {
        String query = "SELECT * FROM users WHERE username=?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToUser(rs);
            }
        }
        return null;
    }


    @Override
    public ArrayList<UserEntity> findByRole(Role role) throws Exception {
        String query = "SELECT * FROM users WHERE role=?";
        ArrayList<UserEntity> users = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, role.name());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                users.add(mapResultSetToUser(rs));
            }
        }
        return users;
    }




    @Override
    public UserEntity findByUsernameAndPassword(String username, String password) throws Exception {
        String query = "SELECT * FROM users WHERE username=? AND password=?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToUser(rs);
            }
        }
        return null;
    }
	
	private UserEntity mapResultSetToUser(ResultSet rs) throws Exception {
        return new UserEntity(
                rs.getInt("user_id"),
                rs.getString("username"),
                rs.getString("password"),
                Role.valueOf(rs.getString("role").toUpperCase())
        );
        
	}

}
