package org.esteban.springboot.springmvc.app;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class RestServer {
    public static void main(String[] args) throws IOException {
        HttpServer httpServer = HttpServer.create(new InetSocketAddress(8000),0);

        httpServer.createContext("/saludo", new SaludoHandler());
        httpServer.setExecutor(null);
        System.out.println("Servidor REST ejecutandose en http://localhost:8000/saludo");
        httpServer.start();

    }
    static class SaludoHandler implements HttpHandler{

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("GET".equals(exchange.getRequestMethod())) {
                    String respuestaJson = "{\"mensaje\": \"Hola desde el servidor REST!\"}";
                    exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
                    exchange.sendResponseHeaders(200, respuestaJson.getBytes().length);

                    OutputStream os = exchange.getResponseBody();
                    os.write(respuestaJson.getBytes());
                    os.close();
                } else {
                    exchange.sendResponseHeaders(405, -1);
                }
        }
    }
}