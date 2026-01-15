package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import DB.DBConnection;
import Entity.RoomEntity;
import DTO.RoomStatus;
import DTO.RoomType;

public class RoomDaoImpl implements RoomDao {

    @Override
    public boolean save(RoomEntity room) throws Exception {
        String query = "INSERT INTO rooms(room_number, room_type, status, price_per_night) VALUES (?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, room.getRoomNumber());
            stmt.setString(2, room.getType().name()); 
            stmt.setString(3, room.getStatus().name()); 
            stmt.setDouble(4, room.getPricePerNight());
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(RoomEntity room) throws Exception {
        String query = "UPDATE rooms SET room_type = ?, status = ?, price_per_night = ? WHERE room_number = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, room.getType().name());
            stmt.setString(2, room.getStatus().name());
            stmt.setDouble(3, room.getPricePerNight());
            stmt.setInt(4, room.getRoomNumber());
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(Integer id) throws Exception {
        String query = "DELETE FROM rooms WHERE room_number = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public RoomEntity search(Integer id) throws Exception {
        String query = "SELECT * FROM rooms WHERE room_number = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, id);
            ResultSet rst = stmt.executeQuery();
            if (rst.next()) {
                return new RoomEntity(
                    rst.getInt("room_number"),
                    RoomType.valueOf(rst.getString("room_type")), 
                    RoomStatus.valueOf(rst.getString("status")), 
                    rst.getDouble("price_per_night")
                );
            }
        }
        return null;
    }

    @Override
    public ArrayList<RoomEntity> getAll() throws Exception {
        String query = "SELECT * FROM rooms";
        ArrayList<RoomEntity> roomList = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query);
             ResultSet rst = stmt.executeQuery()) {
            while (rst.next()) {
                roomList.add(new RoomEntity(
                    rst.getInt("room_number"),
                    RoomType.valueOf(rst.getString("room_type")),
                    RoomStatus.valueOf(rst.getString("status")),
                    rst.getDouble("price_per_night")
                ));
            }
        }
        return roomList;
    }
}