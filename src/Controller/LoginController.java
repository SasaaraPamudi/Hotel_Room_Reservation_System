package Controller;

import java.io.IOException;
import java.io.InputStream;
import java.util.Scanner;
import Service.LoginService;
import com.sun.net.httpserver.HttpExchange;

public class LoginController extends BaseController {
    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
            sendResponse(exchange, "", 204);
            return;
        }

        String response = "";
        int statusCode = 200;

        try {
            if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                InputStream is = exchange.getRequestBody();
                Scanner s = new Scanner(is).useDelimiter("\\A");
                String body = s.hasNext() ? s.next() : "";

                String username = extractValue(body, "username");
                String password = extractValue(body, "password");

                boolean isAuthenticated = loginService.authenticate(username, password);

                if (isAuthenticated) {
                    String role = username.equalsIgnoreCase("admin_user") ? "admin" : "staff";
                    
                    response = String.format(
                        "{\"message\": \"Login Successful\", \"status\": \"success\", \"username\": \"%s\", \"role\": \"%s\"}",
                        username, role
                    );
                    statusCode = 200;
                } else {
                    response = "{\"message\": \"Invalid Username or Password\", \"status\": \"fail\"}";
                    statusCode = 401; 
                }
            } else {
                statusCode = 405;
                response = "{\"message\": \"Method Not Allowed. Use POST.\"}";
            }
        } catch (Exception e) {
            statusCode = 500;
            response = "{\"message\": \"Server Error: " + e.getMessage() + "\"}";
            e.printStackTrace(); 
        }

        sendResponse(exchange, response, statusCode);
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
}