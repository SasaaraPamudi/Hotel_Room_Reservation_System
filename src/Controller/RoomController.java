package Controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.stream.Collectors;
import DTO.RoomDTO;
import Service.RoomService;
import com.sun.net.httpserver.HttpExchange;

public class RoomController extends BaseController {
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (handlePreflight(exchange)) {
            return;
        }

        String method = exchange.getRequestMethod();
        String response = "";
        int statusCode = 200;

        try {
            if ("GET".equalsIgnoreCase(method)) {
                String query = exchange.getRequestURI().getQuery();
                
                if (query != null && query.contains("roomNumber=")) {
                    Integer roomNumber = Integer.parseInt(query.split("=")[1]);
                    RoomDTO room = roomService.search(roomNumber);
                    
                    if (room != null) {
                        response = convertToJson(room);
                        statusCode = 200;
                    } else {
                        response = "{\"message\": \"Room Not Found\"}";
                        statusCode = 404;
                    }
                } else {
                    ArrayList<RoomDTO> rooms = roomService.getAll();
                    response = (rooms != null) ? 
                        "[" + rooms.stream().map(this::convertToJson).collect(Collectors.joining(",")) + "]" 
                        : "[]";
                }
            } else {
                statusCode = 405;
                response = "{\"message\": \"Method Not Allowed\"}";
            }
        } catch (Exception e) {
            statusCode = 500;
            response = "{\"error\": \"Server Error: " + e.getMessage() + "\"}";
            e.printStackTrace(); 
        }

        sendResponse(exchange, response, statusCode);
    }

    private String convertToJson(RoomDTO room) {
        return String.format(
            "{\"roomNumber\":%d, \"type\":\"%s\", \"status\":\"%s\", \"pricePerNight\":%.2f}",
            room.getRoomNumber(), room.getType(), room.getStatus(), room.getPricePerNight()
        );
    }
}