
package com.pagina.pagina4;

import java.util.ArrayList;
import java.util.List;

// La clase Pedido representa un pedido o una orden dentro del sistema.
// Contiene los productos (items) que el usuario ha agregado al carrito
// y el total correspondiente del pedido.
public class Pedido {

    // Lista que almacena los objetos de tipo ItemCarrito.
    // Cada elemento representa un producto añadido al pedido.
    private List<ItemCarrito> items = new ArrayList<>();

    // Variable que guarda el monto total del pedido.
    // Este valor representa la suma de los precios de todos los productos agregados.
    private double total;

    public Pedido() {}

    // Permite crear un objeto Pedido con una lista de items y un valor total específico.
    public Pedido(List<ItemCarrito> items, double total) {
        this.items = items;
        this.total = total;
    }

    public List<ItemCarrito> getItems() {
        return items;
    }

    public void setItems(List<ItemCarrito> items) {
        this.items = items;
    }

    public double getTotal() {
        return total;
    }
    public void setTotal(double total) {
        this.total = total;
    }
}
