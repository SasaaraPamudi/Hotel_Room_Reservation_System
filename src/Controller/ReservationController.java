package Controller;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.Collectors;

import DTO.GuestDTO;
import DTO.ReservationDTO;
import DTO.RoomDTO;
import DTO.RoomStatus; 
import Service.ReservationService;
import com.sun.net.httpserver.HttpExchange;

public class ReservationController extends BaseController {
    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
            sendResponse(exchange, "", 204);
            return;
        }

        String method = exchange.getRequestMethod();
        String response = "";
        int statusCode = 200;

        try {
            if ("GET".equalsIgnoreCase(method)) {
                ArrayList<ReservationDTO> list = reservationService.getAll();
                response = (list != null) ? 
                    "[" + list.stream().map(this::convertToJson).collect(Collectors.joining(",")) + "]" 
                    : "[]";

            } else if ("POST".equalsIgnoreCase(method)) {
                InputStream is = exchange.getRequestBody();
                Scanner s = new Scanner(is).useDelimiter("\\A");
                String jsonBody = s.hasNext() ? s.next() : "";

                String guestIDStr = extractValue(jsonBody, "guestID");
                String roomNumStr = extractValue(jsonBody, "roomNumber");
                String checkIn = extractValue(jsonBody, "checkInDate");
                String checkOut = extractValue(jsonBody, "checkOutDate");
                String statusStr = extractValue(jsonBody, "status");

                ReservationDTO newDto = new ReservationDTO();

                if (guestIDStr.matches("\\d+")) {
                    GuestDTO guest = new GuestDTO();
                    guest.setId(Integer.parseInt(guestIDStr));
                    newDto.setGuest(guest);
                }

                if (roomNumStr.matches("\\d+")) {
                    RoomDTO room = new RoomDTO();
                    room.setRoomNumber(Integer.parseInt(roomNumStr));
                    newDto.setRoomNumber(room);
                }

                if (!checkIn.isEmpty()) newDto.setCheckInDate(LocalDate.parse(checkIn));
                if (!checkOut.isEmpty()) newDto.setCheckOutDate(LocalDate.parse(checkOut));

                if (!statusStr.isEmpty()) {
                    newDto.setRoomStatus(RoomStatus.valueOf(statusStr.toUpperCase()));
                }

                String result = reservationService.save(newDto);
                
                if ("Success".equalsIgnoreCase(result)) {
                    statusCode = 201;
                    response = "{\"message\": \"Reservation Saved Successfully\"}";
                } else {
                    statusCode = 400;
                    response = "{\"message\": \"Save Failed: " + result + "\"}";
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

    private String convertToJson(ReservationDTO res) {
        return String.format(
            "{\"reservationID\":%d, \"guestID\":%d, \"roomNumber\":%d, \"checkIn\":\"%s\", \"checkOut\":\"%s\", \"status\":\"%s\", \"totalCost\":%.2f}",
            res.getReservationID(),
            res.getGuest().getId(),
            res.getRoomNumber().getRoomNumber(),
            res.getCheckInDate(),
            res.getCheckOutDate(),
            res.getStatus(),
            res.getTotalCost()
        );
    }

    private String extractValue(String json, String key) {
        try {
            String pattern = "\"" + key + "\"";
            int keyIndex = json.indexOf(pattern);
            if (keyIndex == -1) return "";

            int colonIndex = json.indexOf(":", keyIndex);
            int start = colonIndex + 1;
            
            while (json.charAt(start) == ' ' || json.charAt(start) == '"') {
                start++;
            }

            int end = start;
            while (end < json.length() && 
                   json.charAt(end) != ',' && 
                   json.charAt(end) != '}' && 
                   json.charAt(end) != '"') {
                end++;
            }

            return json.substring(start, end).trim();
        } catch (Exception e) {
            return "";
        }
    }
}