package DAO;

public class DaoFactory {
	private static DaoFactory daoFactory;
	
	private DaoFactory() {}
	
	public static DaoFactory getInstance() {
		if(daoFactory ==null) {
			daoFactory = new DaoFactory();
		}
		return daoFactory;
		
	}
	
	public SuperDao getDao(DaoTypes type) {
		switch(type) {
			case EMPLOYEE:
				return new EmployeeDaoImpl();
			case GUEST:
				return new GuestDaoImpl();
			case RESERVATION:
				return new ReservationDaoImpl();
			case ROOM:
				return new RoomDaoImpl();
			case USER:
				return new UserDaoImpl();
			default:
				return null;
			
		}
	}

}
