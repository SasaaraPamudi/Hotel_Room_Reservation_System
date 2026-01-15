package Controller;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;

import DTO.GuestDTO;
import Service.GuestService;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

public class GuestController implements HttpHandler {
    private final GuestService guestService;

    public GuestController(GuestService guestService) {
        this.guestService = guestService;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        String response = "";
        int statusCode = 200;

        try {
            switch (method) {
                case "GET":
                    String query = exchange.getRequestURI().getQuery();
                    if (query != null && query.contains("id=")) {
                        Integer id = Integer.parseInt(query.split("=")[1]);
                        GuestDTO guest = guestService.search(id);
                        if (guest != null) {
                            response = guest.toString();
                        } else {
                            response = "Guest Not Found";
                            statusCode = 404;
                        }
                    } else {
                        ArrayList<GuestDTO> guests = guestService.getAll();
                        response = (guests != null) ? guests.toString() : "[]";
                    }
                    break;

                case "POST":
                    GuestDTO newGuest = new GuestDTO(); 
                    response = guestService.save(newGuest);
                    statusCode = response.equals("Success") ? 201 : 400;
                    break;

                case "PUT":
                    GuestDTO updateGuest = new GuestDTO();
                    response = guestService.update(updateGuest);
                    statusCode = response.equals("Success") ? 200 : 400;
                    break;

                case "DELETE":
                    String deleteQuery = exchange.getRequestURI().getQuery();
                    if (deleteQuery != null && deleteQuery.contains("id=")) {
                        Integer idToDelete = Integer.parseInt(deleteQuery.split("=")[1]);
                        response = guestService.delete(idToDelete);
                        statusCode = response.equals("Success") ? 200 : 404;
                    } else {
                        response = "Guest ID required";
                        statusCode = 400;
                    }
                    break;

                default:
                    statusCode = 405;
                    response = "Method Not Allowed";
            }
        } catch (Exception e) {
            statusCode = 500;
            response = "Server Error: " + e.getMessage();
        }

        sendResponse(exchange, response, statusCode);
    }

    private void sendResponse(HttpExchange exchange, String response, int code) throws IOException {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");

        exchange.getResponseHeaders().set("Content-Type", "application/json");
        byte[] responseBytes = response.getBytes();
        exchange.sendResponseHeaders(code, responseBytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(responseBytes);
        }
    }
}