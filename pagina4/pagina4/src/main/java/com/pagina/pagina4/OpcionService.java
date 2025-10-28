
package com.pagina.pagina4;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OpcionService {

    private final OpcionRepository opcionRepository;

    public OpcionService(OpcionRepository opcionRepository) {
        this.opcionRepository = opcionRepository;
    }

    //  MÉTODO 1: listarOpciones()
    public List<Opcion> listarOpciones() {
        return opcionRepository.findAll();
    }

    //  MÉTODO 2: obtenerPorId(Long id)
    public Opcion obtenerPorId(Long id) {
        return opcionRepository.findById(id);
    }

    //  MÉTODO 3: ajustarRutasDeImagen()
    public void ajustarRutasDeImagen() {
        // Obtiene todas las opciones de la base de datos
        List<Opcion> opciones = opcionRepository.findAll();

        // Recorre cada objeto Opcion de la lista
        for (Opcion o : opciones) {
            // Verifica que la imagen no sea nula y que no empiece ya con "/img/tacos/"
            if (o.getImagen() != null && !o.getImagen().startsWith("/img/tacos/")) {
                // Si no cumple la condición, se corrige la ruta agregando el prefijo
                o.setImagen("/img/tacos/" + o.getImagen());
            }
        }
        
    }
}
