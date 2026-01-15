package Controller;

import com.sun.net.httpserver.HttpServer;

import Service.LoginService;
import Service.LoginServiceImpl;
import Service.ReservationService;
import Service.ReservationServiceImpl;
import Service.RoomService;
import Service.RoomServiceImpl;
import Service.GuestService;
import Service.GuestServiceImpl;
import Service.EmployeeService;
import Service.EmployeeServiceImpl;

import java.net.InetSocketAddress;
import java.util.concurrent.Executors;

public class HotelHttpServer {
    public static void main(String[] args) throws Exception {
        int port = 9191;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        
        LoginService loginService = new LoginServiceImpl();
        ReservationService reservationService = new ReservationServiceImpl();
        RoomService roomService = new RoomServiceImpl();
        GuestService guestService = new GuestServiceImpl();
        EmployeeService employeeService = new EmployeeServiceImpl();
        
        server.createContext("/api/login", new LoginController(loginService));
        server.createContext("/api/reservations", new ReservationController(reservationService));
        server.createContext("/api/rooms", new RoomController(roomService));
        server.createContext("/api/guests", new GuestController(guestService));
        server.createContext("/api/employees", new EmployeeController(employeeService));

        server.setExecutor(Executors.newFixedThreadPool(10));
        server.start();

        System.out.println("=================================================");
        System.out.println("   Hotel Management Server Started Successfully   ");
        System.out.println("   URL: http://localhost:" + port                );
        System.out.println("=================================================");
    }
}