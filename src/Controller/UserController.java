package Controller;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.stream.Collectors;

import DTO.UserDTO;
import Service.UserService;
import com.sun.net.httpserver.HttpExchange;

public class UserController extends BaseController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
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
            switch (method.toUpperCase()) {
                case "GET":
                    String query = exchange.getRequestURI().getQuery();
                    if (query != null && query.contains("id=")) {
                        Integer id = Integer.parseInt(query.split("=")[1]);
                        UserDTO user = userService.search(id);
                        if (user != null) {
                            response = toJson(user);
                        } else {
                            response = "{\"message\":\"User Not Found\"}";
                            statusCode = 404;
                        }
                    } else {
                        ArrayList<UserDTO> users = userService.getAll();
                        response = (users != null) ? 
                            "[" + users.stream().map(this::toJson).collect(Collectors.joining(",")) + "]" 
                            : "[]";
                    }
                    break;

                case "POST":
                    UserDTO newUser = parseRequestBody(exchange);
                    String saveResult = userService.save(newUser);
                    statusCode = "Success".equalsIgnoreCase(saveResult) ? 201 : 400;
                    response = "{\"status\":\"" + saveResult + "\"}";
                    break;

                case "PUT":
                    UserDTO updateUser = parseRequestBody(exchange);
                    String updateResult = userService.update(updateUser);
                    statusCode = "Success".equalsIgnoreCase(updateResult) ? 200 : 400;
                    response = "{\"status\":\"" + updateResult + "\"}";
                    break;

                case "DELETE":
                    String deleteQuery = exchange.getRequestURI().getQuery();
                    if (deleteQuery != null && deleteQuery.contains("id=")) {
                        Integer idToDelete = Integer.parseInt(deleteQuery.split("=")[1]);
                        String deleteResult = userService.delete(idToDelete);
                        statusCode = "Success".equalsIgnoreCase(deleteResult) ? 200 : 404;
                        response = "{\"status\":\"" + deleteResult + "\"}";
                    } else {
                        response = "{\"error\":\"User ID Required\"}";
                        statusCode = 400;
                    }
                    break;

                default:
                    statusCode = 405;
                    response = "{\"error\":\"Method Not Allowed\"}";
            }
        } catch (Exception e) {
            statusCode = 500;
            response = "{\"error\":\"Server Error: " + e.getMessage() + "\"}";
            e.printStackTrace(); 
        }

        sendResponse(exchange, response, statusCode);
    }

    private UserDTO parseRequestBody(HttpExchange exchange) throws IOException {
        InputStream is = exchange.getRequestBody();
        String body = new String(is.readAllBytes(), StandardCharsets.UTF_8);
        UserDTO dto = new UserDTO();
        if (body.contains("\"userName\"")) {
            dto.setUserName(extractValue(body, "userName"));
        }
        if (body.contains("\"password\"")) {
            dto.setPassword(extractValue(body, "password"));
        }
        if (body.contains("\"role\"")) {
        }
        return dto;
    }

    private String extractValue(String json, String key) {
        try {
            String pattern = "\"" + key + "\":\"";
            int start = json.indexOf(pattern) + pattern.length();
            int end = json.indexOf("\"", start);
            return json.substring(start, end);
        } catch (Exception e) {
            return "";
        }
    }

    private String toJson(UserDTO user) {
        String roleStr = (user.getRole() != null) ? user.getRole().toString() : "USER";
        return String.format("{\"userID\":%d, \"userName\":\"%s\", \"role\":\"%s\"}", 
            user.getUserID(), user.getUserName(), roleStr);
    }
}