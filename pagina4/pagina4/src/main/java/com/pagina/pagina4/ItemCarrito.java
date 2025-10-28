package com.pagina.pagina4; 

public class ItemCarrito { // Clase pública que representa un ítem dentro del carrito de compras
    private Opcion opcion;   
    private int cantidad;    

    // Constructor que inicializa los atributos opcion y cantidad al crear un objeto ItemCarrito
    public ItemCarrito(Opcion opcion, int cantidad) {
        this.opcion = opcion;     
        this.cantidad = cantidad; 
    }

    // Método getter que devuelve la opción del producto asociada a este ítem
    public Opcion getOpcion() { 
        return opcion; 
    }

    // Método getter que devuelve la cantidad de unidades de este ítem
    public int getCantidad() { 
        return cantidad; 
    }

    // Método setter que permite modificar la cantidad de unidades de este ítem
    public void setCantidad(int cantidad) { 
        this.cantidad = cantidad; 
    }
}
