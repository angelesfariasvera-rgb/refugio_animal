package util;

import java.util.Scanner;

public class InputUtil {

    private static Scanner sc = new Scanner(System.in);

    // Lee un número entero, valida que sea correcto y evita que el programa explote si escriben letras
    public static int leerInt() {
        while (!sc.hasNextInt()) {
            System.out.println("Por favor ingresa un número válido:");
            sc.next();
        }
        int valor = sc.nextInt();
        sc.nextLine(); // limpiamos el salto de línea pendiente
        return valor;
    }

    // Lee una línea de texto (nombre, etc)
    public static String leerString() {
        return sc.nextLine();
    }

    // Lee un entero usando try/catch con Integer.parseInt
    // Si el usuario escribe algo que no es número, atrapamos la excepción y repetimos
    public static int leerEdad() {
        int edad = -1;
        boolean valido = false;

        while (!valido) {
            System.out.println("Ingrese la edad:");
            String input = sc.nextLine();

            try {
                edad = Integer.parseInt(input);
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Edad inválida, debe ser un número entero.");
            }
        }

        return edad;
    }
}