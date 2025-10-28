// Define el paquete donde se encuentra esta clase.
// Es importante porque organiza el código dentro del proyecto.
package com.pagina.pagina4;

// Importa las clases necesarias para ejecutar pruebas con JUnit 5 y Spring Boot.
import org.junit.jupiter.api.Test;           // Permite marcar un método como una prueba (test unitario).
import org.springframework.boot.test.context.SpringBootTest; // Carga el contexto completo de Spring Boot para pruebas.

// Anotación que indica que esta clase es una clase de pruebas de Spring Boot.
// Esto le dice a Spring que debe iniciar todo el contexto de la aplicación (beans, configuración, etc.)
// para verificar que todo se carga correctamente.
@SpringBootTest
class Pagina4ApplicationTests {

    // Método de prueba (test) principal.
    // La anotación @Test indica que este método se ejecutará como parte de las pruebas automatizadas.
    @Test
    void contextLoads() {
        // Este método no tiene código dentro porque su función es simplemente comprobar
        // que el contexto de la aplicación se carga correctamente.
        // Si algo falla en la configuración del proyecto (por ejemplo, un error en los beans, rutas o dependencias),
        // esta prueba fallará automáticamente.
    }

}
