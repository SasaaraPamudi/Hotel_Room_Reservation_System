/**
 * 
 */
/**
 * 
 */
module Hotel_Room_Reservation_System {
    requires java.sql;
    requires jdk.httpserver;
    requires java.management;
    requires org.junit.jupiter.api;
    
    exports DTO;
    exports Service;
    exports DAO;
    exports Entity;
    
    opens test to org.junit.platform.commons;
}