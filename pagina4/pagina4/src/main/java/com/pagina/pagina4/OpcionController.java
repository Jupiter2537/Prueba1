package com.pagina.pagina4; // Paquete al que pertenece el controlador

import org.springframework.stereotype.Controller; // Importa la anotación para declarar un controlador Spring
import org.springframework.ui.Model;           // Importa la interfaz Model para pasar datos a la vista
import org.springframework.web.bind.annotation.*; // Importa anotaciones de Spring MVC

import java.util.ArrayList; // Importa ArrayList
import java.util.List;      // Importa List

@Controller 
@SessionAttributes({"carrito", "usuarioActivo", "pedidosConfirmados"}) 
// Mantiene atributos en sesión para que persistan entre peticiones del mismo usuario
public class OpcionController {

    private final OpcionService opcionService; 
    // Servicio que maneja la lógica de negocio relacionada con las opciones de productos

    public OpcionController(OpcionService opcionService) {
        this.opcionService = opcionService; 
        // Inyección de dependencia: Spring proporciona la instancia de OpcionService
    }

    @ModelAttribute("carrito")
    public Carrito crearCarrito() {
        return new Carrito(); 
        // Crea un carrito vacío si no existe en la sesión
    }

    @ModelAttribute("pedidosConfirmados")
    public List<Pedido> crearListaPedidos() {
        return new ArrayList<>(); 
        // Crea una lista vacía de pedidos confirmados si no existe en sesión
    }

    @GetMapping("/") // Ruta principal del sitio
    public String mostrarMenu(
            @SessionAttribute(value = "usuarioActivo", required = false) Usuario usuario,
            @ModelAttribute("carrito") Carrito carrito,
            @ModelAttribute("pedidosConfirmados") List<Pedido> pedidosConfirmados,
            Model model) {

        if (usuario == null) return "redirect:/login"; 
        // Si no hay usuario en sesión, redirige al login

        opcionService.ajustarRutasDeImagen(); 
        // Ajusta las rutas de las imágenes de las opciones antes de enviarlas a la vista
        model.addAttribute("opciones", opcionService.listarOpciones()); 
        // Agrega todas las opciones al modelo
        model.addAttribute("usuarioActivo", usuario); // Agrega usuario al modelo
        model.addAttribute("carrito", carrito); // Agrega carrito al modelo
        model.addAttribute("pedidosConfirmados", pedidosConfirmados); // Agrega pedidos confirmados
        return "seleccion"; // Devuelve la vista "seleccion.html"
    }

    @PostMapping("/agregar") // Ruta para agregar un ítem al carrito
    public String agregarAlCarrito(@RequestParam("opcionId") Long id,
                                   @RequestParam("cantidad") int cantidad,
                                   @RequestParam("tamaño") String tamaño,
                                   @RequestParam("precio") double precio,
                                   @ModelAttribute("carrito") Carrito carrito) {

        Opcion base = opcionService.obtenerPorId(id); 
        // Obtiene la opción base desde el servicio por su id
        if (base != null) {
            Opcion personalizada = new Opcion(
                    base.getId(),
                    base.getNombre(),
                    base.getDescripcion(),
                    tamaño, // Se personaliza el tamaño
                    precio, // Se personaliza el precio
                    base.getImagen()
            );
            carrito.agregarItem(personalizada, cantidad); 
            // Agrega la opción personalizada al carrito con la cantidad indicada
        }
        return "redirect:/carrito"; 
        // Redirige a la página del carrito después de agregar el ítem
    }

    @GetMapping("/carrito") // Ruta para ver el carrito
    public String verCarrito(
            @SessionAttribute(value = "usuarioActivo", required = false) Usuario usuario,
            @ModelAttribute("carrito") Carrito carrito,
            @ModelAttribute("pedidosConfirmados") List<Pedido> pedidosConfirmados,
            Model model) {

        if (usuario == null) return "redirect:/login"; // Redirige si no hay usuario en sesión

        model.addAttribute("usuarioActivo", usuario); // Agrega usuario al modelo
        model.addAttribute("items", carrito.getItems()); // Agrega los ítems del carrito
        model.addAttribute("total", carrito.calcularTotal()); // Agrega el total del carrito
        model.addAttribute("carrito", carrito); 
        model.addAttribute("pedidosConfirmados", pedidosConfirmados);
        return "carrito"; // Devuelve la vista "carrito.html"
    }

    // Método para actualizar la cantidad de un ítem en el carrito
    @PostMapping("/actualizar")
    public String actualizarCantidad(@RequestParam("id") Long id,
                                     @RequestParam("tamaño") String tamaño,
                                     @RequestParam("cantidad") int cantidad,
                                     @ModelAttribute("carrito") Carrito carrito) {
        carrito.actualizarCantidad(id, tamaño, cantidad); 
        // Llama al método del carrito para actualizar la cantidad
        return "redirect:/carrito"; 
        // Redirige al carrito actualizado
    }

    @PostMapping("/eliminar") // Ruta para eliminar un ítem del carrito
    public String eliminarItem(@RequestParam("id") Long id,
                               @RequestParam("tamaño") String tamaño,
                               @ModelAttribute("carrito") Carrito carrito) {
        carrito.eliminarItem(id, tamaño); 
        // Llama al método del carrito para eliminar el ítem específico
        return "redirect:/carrito"; 
        // Redirige al carrito actualizado
    }

    @GetMapping("/confirmar") // Ruta para confirmar el pedido
    public String confirmarPedido(
            @SessionAttribute(value = "usuarioActivo", required = false) Usuario usuario,
            @ModelAttribute("carrito") Carrito carrito,
            @ModelAttribute("pedidosConfirmados") List<Pedido> pedidosConfirmados,
            Model model) {

        if (usuario == null) return "redirect:/login"; // Redirige si no hay usuario

        Pedido pedidoNuevo = new Pedido(new ArrayList<>(carrito.getItems()), carrito.calcularTotal()); 
        // Crea un nuevo pedido con los ítems y total actual del carrito
        pedidosConfirmados.add(pedidoNuevo); // Agrega el pedido a la lista de pedidos confirmados

        model.addAttribute("usuarioActivo", usuario);
        model.addAttribute("items", carrito.getItems());
        model.addAttribute("total", carrito.calcularTotal());
        model.addAttribute("pedidosConfirmados", pedidosConfirmados);

        carrito.vaciar(); // Vacía el carrito después de confirmar el pedido
        return "confirmacion"; // Devuelve la vista "confirmacion.html"
    }

    @GetMapping("/pedidos") // Ruta para ver todos los pedidos confirmados
    public String verPedidosConfirmados(
            @SessionAttribute(value = "usuarioActivo", required = false) Usuario usuario,
            @ModelAttribute("pedidosConfirmados") List<Pedido> pedidosConfirmados,
            Model model) {

        if (usuario == null) return "redirect:/login"; // Redirige si no hay usuario

        double totalGeneral = pedidosConfirmados.stream()
                .mapToDouble(Pedido::getTotal)
                .sum(); 
        // Calcula el total general sumando el total de cada pedido

        model.addAttribute("usuarioActivo", usuario);
        model.addAttribute("pedidosConfirmados", pedidosConfirmados);
        model.addAttribute("totalGeneral", totalGeneral);

        return "pedidoConfirmado"; // Devuelve la vista "pedidoConfirmado.html"
    }

    @GetMapping("/cancelar") // Ruta para cancelar el pedido actual
    public String cancelarPedido(@ModelAttribute("carrito") Carrito carrito) {
        carrito.vaciar(); // Vacía el carrito
        return "redirect:/"; // Redirige a la página principal
    }
}
