package model;

// Clase base para cualquier persona del sistema (en este caso, los clientes)
public abstract class Persona {
    protected String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}