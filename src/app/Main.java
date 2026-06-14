package app;

import services.RefugioService;

public class Main {
    public static void main(String[] args) {
        // Punto de entrada: arrancamos el servicio del refugio
        RefugioService refugio = new RefugioService();
        refugio.iniciar();
    }
}