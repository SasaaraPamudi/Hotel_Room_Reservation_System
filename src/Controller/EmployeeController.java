package Controller;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;

import DTO.EmployeeDTO;
import Service.EmployeeService;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

public class EmployeeController implements HttpHandler {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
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
                        EmployeeDTO employee = employeeService.search(id);
                        if (employee != null) {
                            response = employee.toString();
                        } else {
                            response = "Employee Not Found";
                            statusCode = 404;
                        }
                    } else {
                        ArrayList<EmployeeDTO> employees = employeeService.getAll();
                        response = (employees != null) ? employees.toString() : "[]";
                    }
                    break;

                case "POST":
                    EmployeeDTO newEmployee = new EmployeeDTO(); 
                    response = employeeService.save(newEmployee);
                    statusCode = response.equals("Success") ? 201 : 400;
                    break;

                case "PUT":
                    EmployeeDTO updateEmployee = new EmployeeDTO();
                    response = employeeService.update(updateEmployee);
                    statusCode = response.equals("Success") ? 200 : 400;
                    break;

                case "DELETE":
                    String deleteQuery = exchange.getRequestURI().getQuery();
                    if (deleteQuery != null && deleteQuery.contains("id=")) {
                        Integer idToDelete = Integer.parseInt(deleteQuery.split("=")[1]);
                        response = employeeService.delete(idToDelete);
                        statusCode = response.equals("Success") ? 200 : 404;
                    } else {
                        response = "Employee ID Required";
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