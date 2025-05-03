import java.io.IOException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Consulta consulta = new Consulta();

        System.out.print("Ingresa el número de la película (1 a 6): ");
        int numero = scanner.nextInt();
        try {
            Pelicula pelicula = consulta.buscaPelicula(numero);
            System.out.println("\n--- Información de la Película ---");
            System.out.println("Título: " + pelicula.title());
            System.out.println("Episodio: " + pelicula.episode_id());
            System.out.println("Director: " + pelicula.director());
            System.out.println("Productor: " + pelicula.producer());
            System.out.println("Fecha de estreno: " + pelicula.release_date());
            System.out.println("Texto inicial:\n" + pelicula.opening_crawl());
            System.out.println("\n----------------------------------");
            GuardarPelicula generador = new GuardarPelicula();
            generador.guardarJson(pelicula);
        } catch (NumberFormatException e) {
            System.out.println("Número no encontrado " + e.getMessage());
        } catch (RuntimeException | IOException e) {
            System.out.println(e.getMessage());
            System.out.println("Finalizando la aplicación.");
        }
        scanner.close();
    }
}