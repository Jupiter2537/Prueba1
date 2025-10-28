package com.pagina.pagina4; // Paquete al que pertenece la clase, organiza el proyecto

public class Opcion { // Clase pública que representa una opción de producto en el sistema
    private Long id;          
    private String nombre;     
    private String descripcion;
    private String tamaño;     
    private double precio;     
    private String imagen;     

    public Opcion() {} // Constructor vacío, permite crear un objeto sin inicializar atributos

    // Constructor que inicializa todos los atributos al crear un objeto Opcion
    public Opcion(Long id, String nombre, String descripcion, String tamaño, double precio, String imagen) {
        this.id = id;                
        this.nombre = nombre;         
        this.descripcion = descripcion; 
        this.tamaño = tamaño;        
        this.precio = precio;         
        this.imagen = imagen;         
    }

    // Métodos getter y setter para cada atributo
    public Long getId() { return id; } // Devuelve el id
    public void setId(Long id) { this.id = id; } // Modifica el id

    public String getNombre() { return nombre; } // Devuelve el nombre
    public void setNombre(String nombre) { this.nombre = nombre; } // Modifica el nombre

    public String getDescripcion() { return descripcion; } // Devuelve la descripción
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; } // Modifica la descripción

    public String getTamaño() { return tamaño; } // Devuelve el tamaño
    public void setTamaño(String tamaño) { this.tamaño = tamaño; } // Modifica el tamaño

    public double getPrecio() { return precio; } // Devuelve el precio
    public void setPrecio(double precio) { this.precio = precio; } // Modifica el precio

    public String getImagen() { return imagen; } // Devuelve la imagen
    public void setImagen(String imagen) { this.imagen = imagen; } // Modifica la imagen
}

//Getters (Métodos de Acceso): Se usan para obtener o leer el valor de una variable.
//Setters (Métodos de Mutación): Se usan para establecer o modificar el valor de una variable.