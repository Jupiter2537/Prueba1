package com.pagina.pagina4;

import org.springframework.stereotype.Repository;
import java.util.ArrayList; 
import java.util.List;     

@Repository // Indica que esta clase es un repositorio de Spring, maneja el acceso a datos
public class OpcionRepository {

    private List<Opcion> opciones = new ArrayList<>(); 
    // Lista interna que simula una base de datos de opciones de productos

    public OpcionRepository() {
        // Constructor que inicializa la lista con opciones de ejemplo

        

        opciones.add(new Opcion(1L, "Tacos al Pastor",
                "Tradicionales con piña y carne de cerdo",
                "N/A", 10000, "/img/tacos/pastor.jpg")); 
        // Se agrega una opción de taco al pastor

        opciones.add(new Opcion(2L, "Tacos de Carne Asada",
                "Carne asada al estilo mexicano",
                "N/A", 11000, "/img/tacos/carne_asada.jpg"));
        // Tacos de carne asada

        opciones.add(new Opcion(3L, "Tacos de Pollo",
                "Pollo marinado con especias",
                "N/A", 10000, "/img/tacos/pollo.jpg"));
        // Tacos de pollo

        opciones.add(new Opcion(4L, "Tacos de Chorizo",
                "Chorizo picante con cebolla y cilantro",
                "N/A", 11000, "/img/tacos/chorizo.jpg"));
        // Tacos de chorizo

        opciones.add(new Opcion(5L, "Tacos de Pescado",
                "Crujientes con salsa tártara y repollo",
                "N/A", 12000, "/img/tacos/pescado.jpg"));
        // Tacos de pescado

        opciones.add(new Opcion(6L, "Tacos Veganos",
                "Rellenos de vegetales frescos y guacamole",
                "N/A", 10000, "/img/tacos/veganos.jpg"));
        // Tacos veganos

        opciones.add(new Opcion(7L, "Tacos de Barbacoa",
                "Carne desmenuzada cocinada lentamente",
                "N/A", 12000, "/img/tacos/barbacoa.jpg"));
        // Tacos de barbacoa

        opciones.add(new Opcion(8L, "Tacos de Camarón",
                "Con camarones salteados y toque de limón",
                "N/A", 13000, "/img/tacos/camaron.jpg"));
        // Tacos de camarón

        opciones.add(new Opcion(9L, "Tacos Mixtos",
                "Combinación de carnes al estilo del chef",
                "N/A", 14000, "/img/tacos/mixtos.jpg"));
        // Tacos mixtos

        opciones.add(new Opcion(10L, "Tacos de Cochinita Pibil",
                "Cerdo marinado en achiote y naranja agria",
                "N/A", 13000, "/img/tacos/cochinita.jpg"));
        // Tacos de cochinita pibil

        opciones.add(new Opcion(11L, "Hit de Mango",
                "Refrescante jugo Hit sabor mango.",
                "Estándar (1L)", 7000, "/img/tacos/hitmango.jpg"));
        // Jugo Hit sabor mango

        opciones.add(new Opcion(12L, "Hit de Lulo",
                "Delicioso jugo Hit sabor lulo.",
                "Estándar (1L)", 7000, "/img/tacos/hitlulo.jpg"));
        // Jugo Hit sabor lulo
    }

    public List<Opcion> findAll() {
        return opciones; 
        // Devuelve todas las opciones disponibles
    }

    public Opcion findById(Long id) {
        return opciones.stream()
                .filter(o -> o.getId().equals(id)) // Busca la opción cuyo id coincida
                .findFirst()                       // Toma el primer resultado encontrado
                .orElse(null);                     // Si no se encuentra, devuelve null
    }
}
