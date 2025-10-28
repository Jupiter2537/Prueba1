// Indica el paquete al que pertenece esta clase.
// En este caso, forma parte del paquete principal de la aplicación.
package com.pagina.pagina4;

// La clase Usuario representa la información personal de un cliente o usuario dentro del sistema.
// Contiene los datos básicos necesarios para identificar y contactar al usuario.
public class Usuario {

    // Atributo que almacena el nombre completo del usuario.
    private String nombre;

    // Atributo que guarda la dirección física del usuario.
    // Puede utilizarse para envíos o información de contacto.
    private String direccion;

    // Atributo que contiene el número telefónico del usuario.
    private String telefono;

    // Atributo que almacena el correo electrónico del usuario.
    // Generalmente se utiliza para comunicación o autenticación.
    private String correo;

    // Atributo que guarda la contraseña del usuario.
    // Es importante que este dato sea protegido adecuadamente en una aplicación real.
    private String contraseña;

    // Constructor vacío.
    // Permite crear un objeto Usuario sin asignar valores iniciales.
    // Es útil cuando se desea crear una instancia y luego establecer los valores con los métodos setter.
    public Usuario() {}

    // Constructor con parámetros.
    // Permite inicializar todos los atributos del usuario desde el momento de la creación del objeto.
    public Usuario(String nombre, String direccion, String telefono, String correo, String contraseña) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.contraseña = contraseña;
    }

    // Método getter que devuelve el nombre del usuario.
    public String getNombre() { 
        return nombre; 
    }

    // Método setter que permite modificar el nombre del usuario.
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    // Método getter que devuelve la dirección del usuario.
    public String getDireccion() { 
        return direccion; 
    }

    // Método setter que permite modificar la dirección del usuario.
    public void setDireccion(String direccion) { 
        this.direccion = direccion; 
    }

    // Método getter que devuelve el número de teléfono del usuario.
    public String getTelefono() { 
        return telefono; 
    }

    // Método setter que permite modificar el número telefónico del usuario.
    public void setTelefono(String telefono) { 
        this.telefono = telefono; 
    }

    // Método getter que devuelve el correo electrónico del usuario.
    public String getCorreo() { 
        return correo; 
    }

    // Método setter que permite modificar el correo electrónico del usuario.
    public void setCorreo(String correo) { 
        this.correo = correo; 
    }

    // Método getter que devuelve la contraseña del usuario.
    public String getContraseña() { 
        return contraseña; 
    }

    // Método setter que permite modificar la contraseña del usuario.
    public void setContraseña(String contraseña) { 
        this.contraseña = contraseña; 
    }
}
