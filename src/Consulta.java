import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Consulta {
    public Pelicula buscaPelicula(int numeroDePelicula){
        URI direccion = URI.create("https://swapi.py4e.com/api/films/"+numeroDePelicula+"/");

        // Crea una nueva instancia del cliente HTTP
        HttpClient client = HttpClient.newHttpClient();
        // Inicia la construcción de una solicitud HTTP (HttpRequest) usando el patrón Builder
        HttpRequest request = HttpRequest.newBuilder().uri(direccion).build();

        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), Pelicula.class);

        } catch (Exception e) {
            throw new RuntimeException("No encontré esa película.");
        }
    }
}
