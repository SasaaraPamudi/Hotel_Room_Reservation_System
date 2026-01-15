package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import DB.DBConnection;
import Entity.GuestEntity;

public class GuestDaoImpl implements GuestDao {

	@Override
	public boolean save(GuestEntity guest) throws Exception {
		String query = "INSERT INTO guests(id, fname, lname, email, phoneNumber, address, discount) VALUES (?, ?, ?, ?, ?, ?, ?)";
		try (Connection connection = DBConnection.getConnection();
	             PreparedStatement stmt = connection.prepareStatement(query)) {
			stmt.setInt(1, guest.getId());
			stmt.setString(2,  guest.getfName());
			stmt.setString(3,guest.getlName());
			stmt.setString(4, guest.getEmail());
			stmt.setInt(5, guest.getPhoneNumber());
			stmt.setString(6, guest.getAddress());
			stmt.setInt(7, guest.getDiscount());
			
			return stmt.executeUpdate() > 0;
		}
		
	}

	@Override
	public boolean update(GuestEntity guest) throws Exception {
		String query = "UPDATE guests SET fname=?, lname=?, email=?, phoneNumber=?, address=?, discount=? WHERE id=?";
		try (Connection connection = DBConnection.getConnection();
	             PreparedStatement stmt = connection.prepareStatement(query)) {
			stmt.setString(1,  guest.getfName());
			stmt.setString(2,guest.getlName());
			stmt.setString(3, guest.getEmail());
			stmt.setInt(4, guest.getPhoneNumber());
			stmt.setString(5, guest.getAddress());
			stmt.setInt(6, guest.getDiscount());
			stmt.setInt(7, guest.getId());
			
			 return stmt.executeUpdate() > 0;
		}
			
		
	}

	@Override
	public boolean delete(Integer guestId) throws Exception {
		String query = "DELETE FROM guests WHERE id=?";// TODO Auto-generated method stub
		 try (Connection connection = DBConnection.getConnection();
	             PreparedStatement stmt = connection.prepareStatement(query)) {

	            stmt.setInt(1, guestId);
	            return stmt.executeUpdate() > 0;
	        }
	}

	@Override
	public GuestEntity search(Integer guestId) throws Exception {
		String query = "SELECT * FROM guests WHERE id=?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, guestId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new GuestEntity(
                        rs.getInt("id"),
                        rs.getString("fname"),
                        rs.getString("lname"),
                        rs.getString("email"),
                        rs.getInt("phoneNumber"),
                        rs.getString("address"),
                        rs.getInt("discount")
                );
            }
        }
        return null;
	}

	@Override
	public ArrayList<GuestEntity> getAll() throws Exception {
		String query = "SELECT * FROM guests";
		ArrayList<GuestEntity> guestList = new ArrayList<>();
		
		try (Connection connection = DBConnection.getConnection();
	             Statement stmt = connection.createStatement();
	             ResultSet rs = stmt.executeQuery(query)) {
			while(rs.next()) {
				guestList.add(new GuestEntity(
						rs.getInt("id"),
                        rs.getString("fname"),
                        rs.getString("lname"),
                        rs.getString("email"),
                        rs.getInt("phoneNumber"),
                        rs.getString("address"),
                        rs.getInt("discount")
						
					));	
			}
			
		}
		return guestList;
	}

	@Override
	public GuestEntity findByGuestFNameAndLName(String fname, String lname) {
		String query = "SELECT * FROM guests WHERE fname=? AND lname=?";
		try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {
			
			stmt.setString(1, fname);
			stmt.setString(2, lname);
			
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					return new GuestEntity(
						rs.getInt("id"),
						rs.getString("fname"),
						rs.getString("lname"),
						rs.getString("email"),
						rs.getInt("phoneNumber"),
						rs.getString("address"),
						rs.getInt("discount")
					);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
}

