package com.student.app;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import com.student.model.Student;
import com.student.service.StudentManager;

import java.io.*;
import java.net.InetSocketAddress;
import java.util.List;
import java.util.stream.Collectors;

/**
 * A simple Java Web Server that provides a REST API for the Student Records.
 * No external libraries (like Spring) required - using built-in Java 17 features.
 */
public class WebManagerServer {
    private static final StudentManager manager = new StudentManager();

    public static void startServer() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        // Endpoint: Add Student
        server.createContext("/api/students/add", new AddHandler());
        
        // Endpoint: List All
        server.createContext("/api/students/all", new ListHandler());
        
        // Endpoint: Delete
        server.createContext("/api/students/delete", new DeleteHandler());

        server.setExecutor(null); // Use default executor
        System.out.println("🚀 Java DSA Server started at http://localhost:8080");
        server.start();
    }

    static class ListHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            addCorsHeaders(exchange);
            List<Student> students = manager.getAllStudents();
            String response = toJson(students);
            sendResponse(exchange, response, 200);
        }
    }

    static class AddHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            addCorsHeaders(exchange);
            if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                InputStream is = exchange.getRequestBody();
                String body = new BufferedReader(new InputStreamReader(is)).lines().collect(Collectors.joining("\n"));
                
                // Manual JSON Parsing (Primitive but works for small projects)
                int roll = Integer.parseInt(extractValue(body, "rollNumber"));
                String name = extractValue(body, "name");
                double marks = Double.parseDouble(extractValue(body, "marks"));

                if (manager.addStudent(roll, name, marks)) {
                    sendResponse(exchange, "Added Successfully", 200);
                } else {
                    sendResponse(exchange, "Duplicate Roll Number", 400);
                }
            }
        }
    }

    static class DeleteHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            addCorsHeaders(exchange);
            String query = exchange.getRequestURI().getQuery();
            int roll = Integer.parseInt(query.split("=")[1]);
            if (manager.deleteStudent(roll)) {
                sendResponse(exchange, "Deleted", 200);
            } else {
                sendResponse(exchange, "Not Found", 404);
            }
        }
    }

    // --- Helper Methods ---
    private static void addCorsHeaders(HttpExchange exchange) {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, DELETE, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
    }

    private static void sendResponse(HttpExchange exchange, String response, int code) throws IOException {
        exchange.sendResponseHeaders(code, response.getBytes().length);
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }

    private static String toJson(List<Student> list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            Student s = list.get(i);
            sb.append(String.format("{\"rollNumber\":%d, \"name\":\"%s\", \"marks\":%.2f, \"grade\":\"%s\"}", 
                    s.getRollNumber(), s.getName(), s.getMarks(), s.getGrade()));
            if (i < list.size() - 1) sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }

    private static String extractValue(String json, String key) {
        String pattern = "\"" + key + "\":";
        int start = json.indexOf(pattern) + pattern.length();
        int end = json.indexOf(",", start);
        if (end == -1) end = json.indexOf("}", start);
        String val = json.substring(start, end).replace("\"", "").trim();
        return val;
    }

    public static void main(String[] args) throws IOException {
        startServer();
    }
}
