# Star Wars API

Programa de consola Java que solicita el número de una película, consulta sus datos en SWAPI y presenta la información obtenida. También incluye una clase para serializar una película en JSON.

## Tecnologías y requisitos

- Java con `java.net.http.HttpClient` (JDK 11 o posterior).
- Gson para convertir la respuesta JSON y generar el archivo de salida.
- Se necesita conexión a Internet para consultar `swapi.py4e.com`.

El repositorio contiene fuentes Java en la raíz de `src/`, pero no incluye Maven, Gradle ni una declaración de dependencias. Por ello, Gson debe estar disponible en el classpath al compilar y ejecutar desde un IDE o entorno Java configurado; no hay un comando de ejecución reproducible definido por el proyecto.

## Archivos

- `src/Principal.java`: interacción por consola.
- `src/Consulta.java`: petición HTTP y conversión de la respuesta.
- `src/Pelicula.java`: modelo de película.
- `src/GuardarPelicula.java`: escritura del modelo como JSON.
