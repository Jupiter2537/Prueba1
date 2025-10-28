// Define el paquete al que pertenece esta clase. 
// Sirve para mantener la estructura ordenada dentro del proyecto.
package com.pagina.pagina4;

// Importa las anotaciones y clases necesarias de Spring y Java.
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

// La anotación @Repository indica que esta clase pertenece a la capa de acceso a datos (DAO).
// Spring la detecta automáticamente como un componente encargado de manejar operaciones relacionadas con la persistencia.
@Repository
public class UsuarioRepository {

    // Lista en memoria que actúa como una base de datos temporal.
    // Aquí se almacenan los objetos Usuario registrados.
    private List<Usuario> usuarios = new ArrayList<>();

   
    // MÉTODO: registrar
    // Descripción: agrega un nuevo usuario a la lista.
   
    public void registrar(Usuario usuario) {
        // Añade el objeto Usuario recibido al listado de usuarios.
        usuarios.add(usuario);
    }

   
    // MÉTODO: buscarPorCorreo
    // Descripción: busca un usuario en la lista usando su correo electrónico.
    
    public Usuario buscarPorCorreo(String correo) {
        // Se usa programación funcional con Streams para recorrer la lista.
        // filter(...) selecciona los usuarios cuyo correo coincida con el argumento recibido.
        // equalsIgnoreCase(...) permite comparar ignorando mayúsculas y minúsculas.
        // findFirst() devuelve el primer usuario encontrado.
        // orElse(null) indica que, si no hay coincidencias, se retorna null.
        return usuarios.stream()
                .filter(u -> u.getCorreo().equalsIgnoreCase(correo))
                .findFirst()
                .orElse(null);
    }

    
    // MÉTODO: existeUsuario
    // Descripción: verifica si ya existe un usuario con el correo indicado.
    
    public boolean existeUsuario(String correo) {
        // Usa el método anyMatch() para comprobar si algún usuario de la lista
        // tiene un correo igual (sin importar mayúsculas/minúsculas).
        // Devuelve true si existe al menos uno, o false en caso contrario.
        return usuarios.stream().anyMatch(u -> u.getCorreo().equalsIgnoreCase(correo));
    }
}
