package Service;

import java.util.ArrayList;

import DAO.DaoFactory;
import DAO.DaoTypes;
import DAO.GuestDao;
import DTO.GuestDTO;
import Entity.GuestEntity;

public class GuestServiceImpl implements GuestService {
	
	private final GuestDao guestDao = (GuestDao) DaoFactory.getInstance().getDao(DaoTypes.GUEST);

	@Override
	public String save(GuestDTO dto) throws Exception {
		GuestEntity guest = new GuestEntity(
				dto.getId(),
				dto.getfName(),
				dto.getlName(),
				dto.getEmail(),
				dto.getPhoneNumber(),
				dto.getAddress(),
				dto.getDiscount()
				);
				
		return guestDao.save(guest) ? "Success" : "Failed";
	}

	@Override
	public String update(GuestDTO dto) throws Exception {
		GuestEntity guest = new GuestEntity(
				dto.getId(),
				dto.getfName(),
				dto.getlName(),
				dto.getEmail(),
				dto.getPhoneNumber(),
				dto.getAddress(),
				dto.getDiscount()
				);
		
		return guestDao.update(guest) ? "Success" : "Failed";
		
	}

	@Override
	public String delete(Integer id) throws Exception {
		return guestDao.delete(id) ? "Success" : "Failed";
	}

	@Override
	public GuestDTO search(Integer id) throws Exception {
		GuestEntity guest = guestDao.search(id);
		if (guest != null) {
			return new GuestDTO(
					guest.getId(),
					guest.getfName(),
					guest.getlName(),
					guest.getEmail(),
					guest.getPhoneNumber(),
					guest.getAddress(),
					guest.getDiscount()
					);
		}
		return null;
	}

	@Override
	public ArrayList<GuestDTO> getAll() throws Exception {
		ArrayList<GuestEntity> guest = guestDao.getAll();
		ArrayList<GuestDTO> dtos = new ArrayList<>();
		for(GuestEntity guests : guest) {
			dtos.add(new GuestDTO(
					guests.getId(),
					guests.getfName(),
					guests.getlName(),
					guests.getEmail(),
					guests.getPhoneNumber(),
					guests.getAddress(),
					guests.getDiscount()
					));
		
	}
	return dtos;

}

}
