/*
Autor: Alexandru Tofan
Fecha: 21/10/2026
Descripción: Vamos a modular el juego de la version pasada para reducir el contenido de este mismo.
*/

import java.util.Arrays;
import java.util.Random;
import util.ColoresANSI;
import util.LectorConsola;

public class RuletaRusa {

// Mostramos el título.
    public static void mostrarTitulo() {
        System.out.println(ColoresANSI.ROJO_BRILLANTE + ColoresANSI.NEGRITA);
        System.out.println("============================================================");
        System.out.println("|                        RULETA RUSA                       |");
        System.out.println("============================================================" + ColoresANSI.RESET);
    }

    // Pedimos nombre de jugadores.
    public static void pedirNombresJugadores(String[] jugadores) {
        for (int i = 0; i < jugadores.length; i++) {
            System.out.println(ColoresANSI.CIAN + "----------------------------------------------" + ColoresANSI.RESET);
            jugadores[i] = LectorConsola.pedirTextoNoVacio("Introduce el nombre del jugador " + (i + 1) + ": ");
            System.out.println(ColoresANSI.CIAN + "----------------------------------------------" + ColoresANSI.RESET);
        }
    }

    // Imprime los jugadores que van a participar en la partida.
    public static void mostrarListaJugadores(String[] jugadores) {
        System.out.println(ColoresANSI.CIAN + "--------------------------------" + ColoresANSI.RESET);
        System.out.println(ColoresANSI.NEGRITA + "\n----- LISTA DE JUGADORES -----" + ColoresANSI.RESET);
        System.out.println(Arrays.toString(jugadores));
        System.out.println(ColoresANSI.CIAN + "--------------------------------" + ColoresANSI.RESET);
    }

    // Escribe las opciones del turno
    public static void mostrarMenu(String jugadorElegido) {
        System.out.println(ColoresANSI.AMARILLO_BRILLANTE + "\n-----------------------" + ColoresANSI.RESET);
        System.out.println(ColoresANSI.NEGRITA + "TURNO DE: " + ColoresANSI.CIAN_BRILLANTE + jugadorElegido + ColoresANSI.RESET);
        System.out.println(ColoresANSI.AMARILLO_BRILLANTE + "-------------------------" + ColoresANSI.RESET);
        System.out.println("¿Qué opción eliges?: ");
        System.out.println("1---------- TOMAR PISTOLA Y TENTAR A LA SUERTE ----------");
        System.out.println("2---------- PASAR TURNO ----------");
    }
}

