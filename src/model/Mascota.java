package model;

// Clase abstracta base para Perro y Gato
public abstract class Mascota {
    protected String nombre;
    protected int edad;

    public Mascota(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Cada mascota hace su propio sonido (se implementa en las clases hijas)
    public abstract void hacerSonido();

    // Muestra los datos básicos de la mascota
    public void mostrarInfo() {
        System.out.println(nombre + " | Edad: " + edad);

    }
    public String getNombre() {
        return nombre;
    }
}