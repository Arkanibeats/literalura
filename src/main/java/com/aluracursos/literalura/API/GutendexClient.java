package com.aluracursos.literalura.API;



import com.google.gson.*;
import com.aluracursos.literalura.model.Libro;
import java.io.IOException;
import java.net.URI;
import java.net.http.*;
import java.util.ArrayList;
import java.util.List;

public class GutendexClient {
    private static final String URL_BASE = "https://gutendex.com/books/?search=";

    public List<Libro> buscarLibros(String termino) {
        List<Libro> libros = new ArrayList<>();
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + termino.replace(" ", "%20")))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
            JsonArray resultados = json.getAsJsonArray("results");

            for (JsonElement elemento : resultados) {
                JsonObject libroJson = elemento.getAsJsonObject();
                String nombre = libroJson.get("title").getAsString();
                String idioma = libroJson.getAsJsonArray("languages").get(0).getAsString();
                int descargas = libroJson.get("download_count").getAsInt();

                JsonObject autorJson = libroJson.getAsJsonArray("authors").get(0).getAsJsonObject();
                String autor = autorJson.get("name").getAsString();
                int nacimiento = autorJson.has("birth_year") && !autorJson.get("birth_year").isJsonNull()
                        ? autorJson.get("birth_year").getAsInt()
                        : 0;
                Integer fallecimiento = autorJson.has("death_year") && !autorJson.get("death_year").isJsonNull()
                        ? autorJson.get("death_year").getAsInt()
                        : null;

                libros.add(new Libro(nombre, autor, idioma, descargas, nacimiento, fallecimiento));
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("❌ Error al conectar con Gutendex: " + e.getMessage());
        }

        return libros;
    }
}