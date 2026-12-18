package util;

import java.util.Scanner;

public class LectorConsola {
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Pide un número entero dentro de un rango [min, max].
     * Si el usuario introduce letras o un número fuera de rango, muestra error y vuelve a pedirlo.
     */
    public static int pedirEntero(String mensaje, int min, int max) {
        int numero = 0;
        boolean valido = false;

        while (!valido) {
            System.out.print(mensaje);
            if (scanner.hasNextInt()) {
                numero = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer
                if (numero >= min && numero <= max) {
                    valido = true;
                } else {
                    System.out.println(ColoresANSI.ROJO + "[ERROR] El número debe estar entre " + min + " y " + max + "." + ColoresANSI.RESET);
                }
            } else {
                System.out.println(ColoresANSI.ROJO + "[ERROR] Entrada no válida. Debes introducir un número entero." + ColoresANSI.RESET);
                scanner.nextLine(); // Descartar la entrada incorrecta (letras/símbolos)
            }
        }
        return numero;
    }

    /**
     * Pide un número decimal dentro de un rango [min, max].
     */
    public static double pedirDouble(String mensaje, double min, double max) {
        double numero = 0;
        boolean valido = false;

        while (!valido) {
            System.out.print(mensaje);
            if (scanner.hasNextDouble()) {
                numero = scanner.nextDouble();
                scanner.nextLine();
                if (numero >= min && numero <= max) {
                    valido = true;
                } else {
                    System.out.println(ColoresANSI.ROJO + "[ERROR] El valor debe estar entre " + min + " y " + max + "." + ColoresANSI.RESET);
                }
            } else {
                System.out.println(ColoresANSI.ROJO + "[ERROR] Entrada no válida. Debes introducir un número decimal." + ColoresANSI.RESET);
                scanner.nextLine();
            }
        }
        return numero;
    }

    /**
     * Pide un texto no vacío (evita cadenas vacías o compuestas solo por espacios).
     */
    public static String pedirTextoNoVacio(String mensaje) {
        String texto = "";
        boolean valido = false;

        while (!valido) {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                valido = true;
            } else {
                System.out.println(ColoresANSI.ROJO + "[ERROR] El texto no puede estar vacío ni contener solo espacios." + ColoresANSI.RESET);
            }
        }
        return texto;
    }

    /**
     * Pide confirmación Sí/No (S/N) y devuelve true para 'S' y false para 'N'.
     */
    public static boolean pedirConfirmacion(String mensaje) {
        boolean respuestaValida = false;
        boolean resultado = false;

        while (!respuestaValida) {
            System.out.print(mensaje + " (S/N): ");
            String entrada = scanner.nextLine().trim().toUpperCase();
            if (entrada.equals("S") || entrada.equals("SI") || entrada.equals("SÍ")) {
                resultado = true;
                respuestaValida = true;
            } else if (entrada.equals("N") || entrada.equals("NO")) {
                resultado = false;
                respuestaValida = true;
            } else {
                System.out.println(ColoresANSI.ROJO + "[ERROR] Responde con S (Sí) o N (No)." + ColoresANSI.RESET);
            }
        }
        return resultado;
    }

    public static void cerrar() {
        scanner.close();
    }
}