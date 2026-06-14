package model;

import java.util.ArrayList;
import java.util.List;

// Un cliente es una persona que puede tener varias mascotas registradas
public class Cliente extends Persona {

    private final ArrayList<Mascota> mascotas = new ArrayList<>();

    public Cliente(String nombre) {
        super(nombre);
    }

    // Agrega una mascota a la lista del cliente
    public void agregarMascota(Mascota m) {
        mascotas.add(m);
    }

    public List<Mascota> getMascotas() {
        return mascotas;
    }
}
