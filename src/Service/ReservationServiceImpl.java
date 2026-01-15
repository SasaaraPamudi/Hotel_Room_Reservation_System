package Service;

import java.util.ArrayList;
import DAO.DaoFactory;
import DAO.DaoTypes;
import DAO.ReservationDao;
import DTO.ReservationDTO;
import DTO.GuestDTO;
import DTO.RoomDTO;
import Entity.ReservationEntity;
import Entity.GuestEntity;
import Entity.RoomEntity;

public class ReservationServiceImpl implements ReservationService {
    
    private final ReservationDao reservationDao = (ReservationDao) DaoFactory.getInstance().getDao(DaoTypes.RESERVATION);

    @Override
    public String save(ReservationDTO dto) throws Exception {
        ReservationEntity entity = convertToEntity(dto);

        boolean isSaved = reservationDao.save(entity);

        if (isSaved) {
            return "Success";
        } else {
            return "Room is already occupied for the selected dates";
        }
    }

    private ReservationEntity convertToEntity(ReservationDTO dto) {
        GuestEntity guest = new GuestEntity();
        guest.setId(dto.getGuest().getId());

        RoomEntity room = new RoomEntity();
        room.setRoomNumber(dto.getRoomNumber().getRoomNumber());

        return new ReservationEntity(
            dto.getReservationID(),
            guest,
            room,
            dto.getCheckInDate(),
            dto.getCheckOutDate(),
            dto.getStatus(),
            dto.getTotalCost()
        );
    }

    @Override
    public String update(ReservationDTO dto) throws Exception {
        ReservationEntity entity = mapDtoToEntity(dto);
        return reservationDao.update(entity) ? "Success" : "Failed";
    }

    @Override
    public String delete(Integer id) throws Exception {
        return reservationDao.delete(id) ? "Success" : "Failed";
    }

    @Override
    public ReservationDTO search(Integer id) throws Exception {
        ReservationEntity entity = reservationDao.search(id);
        if (entity != null) {
            return mapEntityToDto(entity);
        }
        return null;
    }

    @Override
    public ArrayList<ReservationDTO> getAll() throws Exception {
        ArrayList<ReservationEntity> entities = reservationDao.getAll();
        ArrayList<ReservationDTO> dtos = new ArrayList<>();
        for (ReservationEntity entity : entities) {
            dtos.add(mapEntityToDto(entity));
        }
        return dtos;
    }


    private ReservationEntity mapDtoToEntity(ReservationDTO dto) {
        GuestEntity guestEntity = new GuestEntity();
        if (dto.getGuest() != null) {
            guestEntity.setId(dto.getGuest().getId());
        }

        RoomEntity roomEntity = new RoomEntity();
        if (dto.getRoomNumber() != null) {
            roomEntity.setRoomNumber(dto.getRoomNumber().getRoomNumber());
        }


        return new ReservationEntity(
            dto.getReservationID(),
            guestEntity,    
            roomEntity,     
            dto.getCheckInDate(),
            dto.getCheckOutDate(),
            dto.getStatus(),
            dto.getTotalCost()
        );
    }

    private ReservationDTO mapEntityToDto(ReservationEntity entity) {
        GuestDTO guestDto = new GuestDTO();
        if (entity.getGuest() != null) {
            guestDto.setId(entity.getGuest().getId());
        }

        RoomDTO roomDto = new RoomDTO();
        if (entity.getRoomNumber() != null) {
            roomDto.setRoomNumber(entity.getRoomNumber().getRoomNumber());
        }

        return new ReservationDTO(
            entity.getReservationID(),
            guestDto,
            roomDto,
            entity.getCheckInDate(),
            entity.getCheckOutDate(),
            entity.getStatus(),
            entity.getTotalCost()
        );
    }

    @Override
    public ArrayList<ReservationDTO> getReservationsByGuests(Integer id) throws Exception {
        return null;
    }
}