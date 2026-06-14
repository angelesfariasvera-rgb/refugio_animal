package services;

import model.Cliente;
import model.Mascota;
import model.Perro;
import model.Gato;
import interfaces.Adoptable;
import interfaces.Entrenable;
import util.InputUtil;

import java.util.ArrayList;
import java.util.List;

public class RefugioService {

    private final List<Cliente> clientes = new ArrayList<>();
    private final List<Mascota> mascotasDisponibles = new ArrayList<>(); // mascotas sin dueño, esperando adopción

    // Menú principal del refugio, se repite hasta que el usuario elija salir
    public void iniciar() {
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== REFUGIO ANIMAL ===");
            System.out.println("1) Crear cliente");
            System.out.println("2) Registrar mascota");
            System.out.println("3) Ver clientes");
            System.out.println("4) Adopción (asociar mascota a cliente)");
            System.out.println("5) Ver mascotas disponibles");
            System.out.println("0) Salir");

            int op = InputUtil.leerInt();

            switch (op) {
                case 1 -> crearCliente();
                case 2 -> registrarMascota();
                case 3 -> mostrarDatos();
                case 4 -> adoptarMascota();
                case 5 -> mostrarMascotasDisponibles();
                case 0 -> salir = true;
                default -> System.out.println("Opción inválida");
            }
        }
    }

    // Crea un cliente nuevo y lo agrega a la lista
    private void crearCliente() {
        System.out.println("Ingrese el nombre del cliente:");
        String nombre = InputUtil.leerString();
        clientes.add(new Cliente(nombre));
        System.out.println("Cliente registrado correctamente.");
    }

    // Registra una mascota (perro o gato) SIN asociarla a ningún cliente todavía
    // Queda disponible en la lista de mascotasDisponibles hasta que alguien la adopte
    private void registrarMascota() {
        System.out.println("Tipo de mascota:");
        System.out.println("1) Perro");
        System.out.println("2) Gato");
        int tipo = InputUtil.leerInt();

        System.out.println("Nombre de la mascota:");
        String nombreMascota = InputUtil.leerString();

        int edad = InputUtil.leerEdad();

        Mascota mascota;
        switch (tipo) {
            case 1 -> mascota = new Perro(nombreMascota, edad);
            case 2 -> mascota = new Gato(nombreMascota, edad);
            default -> {
                System.out.println("Tipo inválido.");
                return;
            }
        }

        mascotasDisponibles.add(mascota);
        System.out.println("Mascota registrada y disponible para adopción.");
    }

    // Muestra las mascotas que aún no han sido adoptadas
    private void mostrarMascotasDisponibles() {
        if (mascotasDisponibles.isEmpty()) {
            System.out.println("No hay mascotas disponibles.");
            return;
        }

        System.out.println("\n=== MASCOTAS DISPONIBLES ===");
        for (int i = 0; i < mascotasDisponibles.size(); i++) {
            Mascota m = mascotasDisponibles.get(i);
            System.out.print((i + 1) + ") ");
            m.mostrarInfo();

            // Mostramos el dato de adopción si la mascota lo soporta
            if (m instanceof Adoptable a) {
                System.out.println("    " + a.datosAdopcion());
            }
        }
    }

    // Sección de adopción: asocia una mascota disponible a un cliente existente
    private void adoptarMascota() {
        if (clientes.isEmpty()) {
            System.out.println("Primero debes crear un cliente.");
            return;
        }

        if (mascotasDisponibles.isEmpty()) {
            System.out.println("No hay mascotas disponibles para adopción.");
            return;
        }

        System.out.println("Seleccione el cliente que adoptará:");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + ") " + clientes.get(i).getNombre());
        }

        int idxCliente = InputUtil.leerInt() - 1;
        if (idxCliente < 0 || idxCliente >= clientes.size()) {
            System.out.println("Cliente inválido.");
            return;
        }

        System.out.println("Seleccione la mascota a adoptar:");
        for (int i = 0; i < mascotasDisponibles.size(); i++) {
            System.out.print((i + 1) + ") ");
            mascotasDisponibles.get(i).mostrarInfo();
        }

        int idxMascota = InputUtil.leerInt() - 1;
        if (idxMascota < 0 || idxMascota >= mascotasDisponibles.size()) {
            System.out.println("Mascota inválida.");
            return;
        }

        // Movemos la mascota de "disponibles" al cliente elegido
        Mascota mascota = mascotasDisponibles.remove(idxMascota);
        Cliente cliente = clientes.get(idxCliente);
        cliente.agregarMascota(mascota);

        System.out.println(mascota.getNombre() + " ha sido adoptado por " + cliente.getNombre() + " 🎉");
    }

    // Muestra todos los clientes con sus mascotas adoptadas, sonidos y entrenamiento
    private void mostrarDatos() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        for (Cliente c : clientes) {
            System.out.println("\nCliente: " + c.getNombre());

            if (c.getMascotas().isEmpty()) {
                System.out.println("  (sin mascotas)");
                continue;
            }

            for (Mascota m : c.getMascotas()) {
                System.out.print("  - ");
                m.mostrarInfo();
                m.hacerSonido();

                // Si la mascota se puede adoptar, mostramos esa info
                if (m instanceof Adoptable a) {
                    System.out.println("    " + a.datosAdopcion());
                }

                // Si la mascota se puede entrenar, la entrenamos
                if (m instanceof Entrenable e) {
                    e.entrenar();
                }
            }
        }
    }
}