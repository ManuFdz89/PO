package controller;

import com.google.gson.Gson;
import model.Libro;
import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;

public class APIController {

    public ArrayList<Libro> obtenerLibros() {
        String url = "https://stephen-king-api.onrender.com/api/books";
        ArrayList<Libro> listaTemp = new ArrayList<>();

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            JSONObject base = new JSONObject(response.body());
            JSONArray arrayLibros = base.getJSONArray("data");

            Gson gson = new Gson();
            for (int i = 0; i < arrayLibros.length(); i++) {
                String libroJson = arrayLibros.getJSONObject(i).toString();
                Libro l = gson.fromJson(libroJson, Libro.class);
                listaTemp.add(l);
            }

        } catch (Exception e) {
            System.out.println("Error detallado: " + e.getMessage());
            throw new RuntimeException("Error al conectar con la API.");
        }
        return listaTemp;
    }

    public Libro buscarLibroPorID(int id) {
        String url = "https://stephen-king-api.onrender.com/api/book/" + id;
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            JSONObject base = new JSONObject(response.body());
            JSONObject libroJson = base.getJSONObject("data");

            Gson gson = new Gson();
            return gson.fromJson(libroJson.toString(), Libro.class);

        } catch (Exception e) {
            System.out.println("No se encontró el libro con ID: " + id);
            return null;
        }
    }
}