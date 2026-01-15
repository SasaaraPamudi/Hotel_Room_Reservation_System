package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import DB.DBConnection;
import Entity.ReservationEntity;
import Entity.GuestEntity;
import Entity.RoomEntity;
import DTO.RoomStatus;

public class ReservationDaoImpl implements ReservationDao {
	private boolean isRoomAvailable(int roomNumber, java.time.LocalDate start, java.time.LocalDate end) throws Exception {
        String query = "SELECT COUNT(*) FROM reservations WHERE room_number = ? " +
                       "AND (check_in_date <= ? AND check_out_date >= ?)";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {
            
            stmt.setInt(1, roomNumber);
            stmt.setDate(2, java.sql.Date.valueOf(end));   
            stmt.setDate(3, java.sql.Date.valueOf(start)); 
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) == 0; 
                }
            }
        }
        return false;
    }

	@Override
	public boolean save(ReservationEntity reservation) throws Exception {
	    boolean available = isRoomAvailable(
	        reservation.getRoomNumber().getRoomNumber(), 
	        reservation.getCheckInDate(), 
	        reservation.getCheckOutDate()
	    );

	    if (!available) {
	        return false; 
	    }

	    String query = "INSERT INTO reservations (guest_id, room_number, check_in_date, check_out_date, status, total_cost) VALUES (?, ?, ?, ?, ?, ?)";
	    String updateRoomStatus = "UPDATE rooms SET status = 'OCCUPIED' WHERE room_number = ?";

	    try (Connection connection = DBConnection.getConnection()) {
	        connection.setAutoCommit(false); 
	        try (PreparedStatement resStmt = connection.prepareStatement(query);
	             PreparedStatement roomStmt = connection.prepareStatement(updateRoomStatus)) { 
	           
	            resStmt.setInt(1, reservation.getGuest().getId());
	            resStmt.setInt(2, reservation.getRoomNumber().getRoomNumber());
	            resStmt.setDate(3, java.sql.Date.valueOf(reservation.getCheckInDate()));
	            resStmt.setDate(4, java.sql.Date.valueOf(reservation.getCheckOutDate()));
	            resStmt.setString(5, reservation.getStatus().name());
	            resStmt.setDouble(6, reservation.getTotalCost());
	            resStmt.executeUpdate(); 

	            roomStmt.setInt(1, reservation.getRoomNumber().getRoomNumber());
	            roomStmt.executeUpdate(); 

	            connection.commit();
	            return true;
	        } catch (Exception e) {
	            connection.rollback(); 
	            throw e;
	        }
	    }
	}
    

    @Override
    public boolean update(ReservationEntity reservation) throws Exception {
        String query = "UPDATE reservations SET guest_id=?, room_number=?, check_in_date=?, check_out_date=?, status=?, total_cost=? WHERE reservation_id=?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {
            
            stmt.setInt(1, reservation.getGuest().getId());
            stmt.setInt(2, reservation.getRoomNumber().getRoomNumber());
            stmt.setDate(3, java.sql.Date.valueOf(reservation.getCheckInDate()));
            stmt.setDate(4, java.sql.Date.valueOf(reservation.getCheckOutDate()));
            stmt.setString(5, reservation.getStatus().name());
            stmt.setDouble(6, reservation.getTotalCost());
            stmt.setInt(7, reservation.getReservationID());
            
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(Integer reservationID) throws Exception {
        String query = "DELETE FROM reservations WHERE reservation_id=?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {
            
            stmt.setInt(1, reservationID);
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public ReservationEntity search(Integer reservationID) throws Exception {
        String query = "SELECT * FROM reservations WHERE reservation_id=?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {
            
            stmt.setInt(1, reservationID);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToEntity(rs);
                }
            }
        }
        return null;
    }

    @Override
    public ArrayList<ReservationEntity> getAll() throws Exception {
        String query = "SELECT * FROM reservations";
        ArrayList<ReservationEntity> list = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                list.add(mapResultSetToEntity(rs));
            }
        }
        return list;
    }

    @Override
    public ArrayList<ReservationEntity> findByGuest(int guestId) throws Exception {
        String query = "SELECT * FROM reservations WHERE guest_id=?";
        ArrayList<ReservationEntity> list = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {
            
            stmt.setInt(1, guestId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToEntity(rs));
                }
            }
        }
        return list;
    }

    private ReservationEntity mapResultSetToEntity(ResultSet rs) throws Exception {
        GuestEntity guest = new GuestEntity(); 
        guest.setId(rs.getInt("guest_id"));
        
        RoomEntity room = new RoomEntity();
        room.setRoomNumber(rs.getInt("room_number"));
        
        return new ReservationEntity(
            rs.getInt("reservation_id"),
            guest,
            room,
            rs.getDate("check_in_date").toLocalDate(),
            rs.getDate("check_out_date").toLocalDate(),
            RoomStatus.valueOf(rs.getString("status")), 
            rs.getDouble("total_cost")
        );
    }
}