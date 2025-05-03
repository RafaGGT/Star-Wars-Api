import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;

public class GuardarPelicula {
    public void guardarJson(Pelicula pelicula) throws IOException {
        // Crea un objeto Gson con configuración de impresión mas legible
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            // Crea un archivo llamado con el título de la película
            FileWriter escritura = new FileWriter(pelicula.title()+".json");
            // Convierte el objeto Pelicula a una cadena JSON y lo escribe en el archivo.
            escritura.write(gson.toJson(pelicula));
            escritura.close();
        }
}
