
package com.pagina.pagina4;

import java.util.ArrayList;
import java.util.List;

// La clase Carrito representa el carrito de compras del usuario.
// Contiene una lista de productos seleccionados (items) y métodos para gestionarlos.
public class Carrito {

    // Cada elemento es un objeto de la clase ItemCarrito.
    private List<ItemCarrito> items = new ArrayList<>();

    // Método que agrega un nuevo ítem al carrito.
    // Si el producto con el mismo ID y tamaño ya existe, solo aumenta la cantidad.
    public void agregarItem(Opcion opcion, int cantidad) {
        // Recorre todos los ítems ya existentes en el carrito.
        for (ItemCarrito item : items) {
            // Verifica si el producto que se intenta agregar ya está en el carrito
            // comparando su ID y su tamaño.
            if (item.getOpcion().getId().equals(opcion.getId()) &&
                item.getOpcion().getTamaño().equals(opcion.getTamaño())) {

                // Si el producto ya está en el carrito, se incrementa la cantidad.
                item.setCantidad(item.getCantidad() + cantidad);
                return; // Sale del método sin agregar un nuevo elemento.
            }
        }

        // Si el producto no estaba en el carrito, se agrega como un nuevo ItemCarrito.
        items.add(new ItemCarrito(opcion, cantidad));
    }

    // Método para actualizar la cantidad de un producto que ya está en el carrito.
    // Recibe el ID del producto, su tamaño y la nueva cantidad.
    public void actualizarCantidad(Long id, String tamaño, int nuevaCantidad) {
        // Recorre los elementos del carrito para buscar el producto indicado.
        for (ItemCarrito item : items) {
            if (item.getOpcion().getId().equals(id) &&
                item.getOpcion().getTamaño().equals(tamaño)) {

                // Si la nueva cantidad es menor a 1, se establece como 1
                // para evitar cantidades inválidas.
                if (nuevaCantidad < 1) {
                    nuevaCantidad = 1;
                }

                // Actualiza la cantidad del producto.
                item.setCantidad(nuevaCantidad);
                return; // Termina la ejecución una vez se actualiza.
            }
        }
    }

    // Método que elimina un producto específico del carrito.
    // Se usa el método removeIf, que elimina los elementos que cumplan la condición indicada.
    public void eliminarItem(Long id, String tamaño) {
        items.removeIf(item -> item.getOpcion().getId().equals(id) &&
                               item.getOpcion().getTamaño().equals(tamaño));
    }

    // Método que calcula el valor total del carrito.
    // Multiplica el precio por la cantidad de cada producto y suma los resultados.
    public double calcularTotal() {
        return items.stream()
                    .mapToDouble(item -> item.getOpcion().getPrecio() * item.getCantidad())
                    .sum();
    }

    // Método que vacía el carrito completamente.
    // Elimina todos los elementos de la lista de ítems.
    public void vaciar() {
        items.clear();
    }

    // Método getter que devuelve la lista de ítems actuales del carrito.
    public List<ItemCarrito> getItems() {
        return items;
    }

    // Método que calcula el total de unidades (cantidades) de productos dentro del carrito.
    // Es útil, por ejemplo, para mostrar cuántos productos hay en el ícono del carrito.
    public int getTotalCantidad() {
        return items.stream()
                    .mapToInt(ItemCarrito::getCantidad)
                    .sum();
    }
}
