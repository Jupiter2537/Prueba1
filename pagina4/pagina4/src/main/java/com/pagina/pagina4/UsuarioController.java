// Indica el paquete al que pertenece la clase. Esto organiza el código dentro del proyecto.
package com.pagina.pagina4;

// Importaciones necesarias de Spring Framework y del modelo MVC.
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

// La anotación @Controller indica que esta clase actúa como un controlador en el patrón MVC.
// Se encarga de manejar las solicitudes HTTP (GET, POST, etc.) y retornar vistas (archivos HTML o plantillas).
@Controller

// La anotación @SessionAttributes indica que ciertos atributos deben mantenerse activos durante toda la sesión del usuario.
// En este caso, se guardan los datos del "usuarioActivo" y del "carrito" para que estén disponibles mientras el usuario navega.
@SessionAttributes({"usuarioActivo", "carrito"})
public class UsuarioController {

    // Inyección de dependencia del servicio UsuarioService.
    // Este servicio maneja la lógica de negocio relacionada con los usuarios (registro, inicio de sesión, etc.).
    private final UsuarioService usuarioService;

    // Constructor que recibe el servicio de usuarios y lo asigna a la variable interna.
    // Spring se encarga de inyectarlo automáticamente cuando crea el controlador.
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    
    // MÉTODO 1: Mostrar el formulario de registro
    

    // La anotación @GetMapping indica que este método responde a solicitudes HTTP GET en la ruta "/registro".
    @GetMapping("/registro")
    public String mostrarRegistro(Model model) {
        // Se agrega un nuevo objeto Usuario vacío al modelo.
        // Este objeto se utiliza para enlazar los datos del formulario de registro.
        model.addAttribute("usuario", new Usuario());

        // Devuelve el nombre de la vista "registro".
        // Spring buscará un archivo registro.html (u otra plantilla con ese nombre) en las carpetas de vistas.
        return "registro";
    }

    
    // MÉTODO 2: Procesar el registro de un nuevo usuario
   

    // La anotación @PostMapping indica que este método responde a solicitudes HTTP POST en la ruta "/registro".
    // Se usa para recibir los datos del formulario de registro.
    @PostMapping("/registro")
    public String registrarUsuario(@ModelAttribute Usuario usuario, Model model) {
        // Se llama al servicio para registrar el usuario.
        // El método registrarUsuario devuelve un valor booleano que indica si el registro fue exitoso.
        boolean exito = usuarioService.registrarUsuario(usuario);

        // Si el registro fue exitoso:
        if (exito) {
            // Se agrega un mensaje de éxito al modelo.
            model.addAttribute("mensaje", "Registro exitoso. Ahora inicia sesión.");

            // Se redirige al usuario a la vista de inicio de sesión.
            return "login";
        } else {
            // Si el correo ya está registrado, se agrega un mensaje de error.
            model.addAttribute("error", "El correo ya está registrado.");

            // Se retorna nuevamente a la vista de registro para que el usuario corrija los datos.
            return "registro";
        }
    }

    
    // MÉTODO 3: Mostrar el formulario de inicio de sesión
   

    // Muestra la vista del login cuando se accede por GET a "/login".
    @GetMapping("/login")
    public String mostrarLogin() {
        // Retorna la vista login.html (o plantilla equivalente).
        return "login";
    }

    // MÉTODO 4: Procesar el inicio de sesión
   

    // Procesa la solicitud de inicio de sesión cuando el usuario envía el formulario.
    // Se usa @RequestParam para obtener los valores enviados desde el formulario (correo y contraseña).
    @PostMapping("/login")
    public String iniciarSesion(@RequestParam String correo,
                                @RequestParam String contraseña,
                                Model model) {

        // Llama al servicio para autenticar al usuario con las credenciales proporcionadas.
        Usuario usuario = usuarioService.iniciarSesion(correo, contraseña);

        // Si las credenciales son correctas:
        if (usuario != null) {
            // Se guarda el usuario activo en la sesión, con el nombre "usuarioActivo".
            model.addAttribute("usuarioActivo", usuario);

            // Redirige al usuario a la página principal (ruta "/").
            // "redirect:/" indica una redirección HTTP a la URL base del sitio.
            return "redirect:/";
        } else {
            // Si las credenciales no son válidas, se muestra un mensaje de error.
            model.addAttribute("error", "Credenciales incorrectas.");

            // Retorna nuevamente al formulario de login para intentar otra vez.
            return "login";
        }
    }
    // MÉTODO 5: Cerrar sesión
    

    // Este método se ejecuta cuando el usuario hace clic en cerrar sesión (ruta "/logout").
    @GetMapping("/logout")
    public String cerrarSesion(SessionStatus status) {
        // Marca la sesión como completa, lo que elimina los atributos de sesión
        // declarados en @SessionAttributes (como "usuarioActivo" y "carrito").
        status.setComplete();

        // Redirige al usuario nuevamente al formulario de inicio de sesión.
        return "redirect:/login";
    }
}
