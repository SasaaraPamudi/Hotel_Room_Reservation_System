package Service;

import java.util.ArrayList;

import DAO.DaoFactory;
import DAO.DaoTypes;
import DAO.RoomDao;
import DTO.RoomDTO;
import Entity.RoomEntity;

public class RoomServiceImpl implements RoomService {
	
	private final RoomDao roomDao = (RoomDao) DaoFactory.getInstance().getDao(DaoTypes.ROOM);

	@Override
	public String save(RoomDTO dto) throws Exception {
		RoomEntity room = new RoomEntity(
				dto.getRoomNumber(),
				dto.getType(),
				dto.getStatus(),
				dto.getPricePerNight()
				);
		return roomDao.save(room) ? "Success" : "Failed";
	}

	@Override
	public String update(RoomDTO dto) throws Exception {
		RoomEntity room = new RoomEntity(
				dto.getRoomNumber(),
				dto.getType(),
				dto.getStatus(),
				dto.getPricePerNight()
				);
		return roomDao.update(room) ? "Success" : "Failed";
	}

	@Override
	public String delete(Integer roomNumber) throws Exception {
		return roomDao.delete(roomNumber) ? "Success" : "Failed";
		
	}

	@Override
	public RoomDTO search(Integer roomNumber) throws Exception {
		RoomEntity room = roomDao.search(roomNumber);
		if (room != null) {
			return new RoomDTO(
					room.getRoomNumber(),
					room.getType(),
					room.getStatus(),
					room.getPricePerNight()
					);
		}
		return null;
	}

	@Override
	public ArrayList<RoomDTO> getAll() throws Exception {
		ArrayList<RoomEntity> rooms = roomDao.getAll();
		ArrayList<RoomDTO> dtos = new ArrayList<>();
		for (RoomEntity room : rooms) {
			dtos.add(new RoomDTO(
					room.getRoomNumber(),
					room.getType(),
					room.getStatus(),
					room.getPricePerNight()
					));
		}
		return dtos;
	}

}
