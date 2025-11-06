package org.esteban.springboot.springmvc.app;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class RestClient {
    public static void main(String[] args) {
        try {
            // URL del servicio REST
            URL url = new URL("http://localhost:8000/saludo");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();

            // Configura la solicitud
            con.setRequestMethod("GET");
            con.setRequestProperty("Accept", "application/json");

            // Lee la respuesta
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            StringBuilder respuesta = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                respuesta.append(inputLine);
            }
            in.close();

            // Muestra el resultado
            System.out.println(" Respuesta del servidor: " + respuesta.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

