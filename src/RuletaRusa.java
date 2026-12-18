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
    
    //Declaramos constantes
    private static final int TOTALVIDAS = 3;
    private static final Random random = new Random();

    //Juntamos todos los métodos para que el juego ejecute correctamente.
    public static void main(String[] args) {
        mostrarTitulo();

        System.out.println(ColoresANSI.CIAN + "------------------------------------------------------------" + ColoresANSI.RESET);
        int totalJugadores = LectorConsola.pedirEntero(
                "Bienvenido, ¿cuántos jugadores vais a participar? (De 2 a 4): ", 2, 4);
        System.out.println(ColoresANSI.CIAN + "------------------------------------------------------------" + ColoresANSI.RESET);

        // Creamos los arrays de jugadores y sus respectivas vidas.
        String[] jugadores = new String[totalJugadores];
        int[] vidasJugadores = new int[totalJugadores];
        Arrays.fill(vidasJugadores, TOTALVIDAS);

        pedirNombresJugadores(jugadores);
        mostrarListaJugadores(jugadores);

        // Random selecciona un jugador inicial y lo guarda en turnoActual.
        int turnoActual = random.nextInt(jugadores.length);

        boolean partidaActiva = true;
        while (partidaActiva) {
            if (vidasJugadores[turnoActual] <= 0) {
                System.out.println(ColoresANSI.ROJO + "\n " + jugadores[turnoActual]
                        + " está muerto y no puede jugar. Se salta su turno." + ColoresANSI.RESET);
            } else {
                mostrarMenu(jugadores[turnoActual]);
                int accion1 = LectorConsola.pedirEntero("Elige una opción (1 o 2):", 1, 2);
                ejecutarOpcion(accion1, turnoActual, jugadores, vidasJugadores);
            }

            turnoActual = avanzarTurno(turnoActual, jugadores.length);

            if (contarJugadoresVivos(vidasJugadores) <= 1) {
                partidaActiva = false;
                anunciarGanador(jugadores, vidasJugadores);
            }
        }

        LectorConsola.cerrar();
    }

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

    // Escribe las opciones del turno.
    public static void mostrarMenu(String jugadorElegido) {
        System.out.println(ColoresANSI.AMARILLO_BRILLANTE + "\n-----------------------" + ColoresANSI.RESET);
        System.out.println(ColoresANSI.NEGRITA + "TURNO DE: " + ColoresANSI.CIAN_BRILLANTE + jugadorElegido + ColoresANSI.RESET);
        System.out.println(ColoresANSI.AMARILLO_BRILLANTE + "-------------------------" + ColoresANSI.RESET);
        System.out.println("¿Qué opción eliges?: ");
        System.out.println("1---------- TOMAR PISTOLA Y TENTAR A LA SUERTE ----------");
        System.out.println("2---------- PASAR TURNO ----------");
    }

    // Creamos la opcion 1.
    public static void tomarPistolaYDisparar(int turnoActual, String[] jugadores, int[] vidasJugadores) {
        String jugadorElegido = jugadores[turnoActual];
        int disparar = elegirObjetivo(jugadores, vidasJugadores);

        int aleatorioBala = random.nextInt(2);
        boolean esBalaReal = (aleatorioBala == 1);

        if (vidasJugadores[disparar] <= 0) {
            System.out.println(ColoresANSI.ROJO
                    + "\n ¡Este jugador ya está muerto! No puedes disparar a un cadaver. Pierdes el turno:\n"
                    + ColoresANSI.RESET);
        } else if (esBalaReal) {
            System.out.println(ColoresANSI.AMARILLO + "\n¡" + jugadorElegido + " apunta a "
                    + jugadores[disparar] + " y aprieta el gatillo!" + ColoresANSI.RESET);
            vidasJugadores[disparar]--;
            System.out.println(ColoresANSI.ROJO_BRILLANTE + ColoresANSI.NEGRITA + "¡BANG! ¡Era una bala de verdad! A "
                    + jugadores[disparar] + " le quedan " + vidasJugadores[disparar] + " vidas." + ColoresANSI.RESET);

            if (vidasJugadores[disparar] <= 0) {
                System.out.println(ColoresANSI.ROJO + "¡" + jugadores[disparar]
                        + " ha sido ELIMINADO de la partida!" + ColoresANSI.RESET);
            }
        } else {
            System.out.println(ColoresANSI.AMARILLO + "\n¡" + jugadorElegido + " apunta a "
                    + jugadores[disparar] + " y aprieta el gatillo!" + ColoresANSI.RESET);
            System.out.println(ColoresANSI.VERDE_BRILLANTE + "¡CLICK! Era una bala de fogueo. "
                    + jugadores[disparar] + " se salva por ahora." + ColoresANSI.RESET);
        }
    }

    // Creamos la opcion 2.
    public static void pasarTurno(String jugadorElegido) {
        System.out.println(ColoresANSI.CIAN + "\n[ACCIÓN] " + jugadorElegido
                + " decide pasar el turno." + ColoresANSI.RESET);
    }

    // Elegimos objetivo.
    public static int elegirObjetivo(String[] jugadores, int[] vidasJugadores) {
        int disparar = 0;
        boolean jugadorValido = false;

        while (!jugadorValido) {
            //System.out.println("\nIndica el número del jugador al que quieres disparar:");
            for (int i = 0; i < jugadores.length; i++) {
                String colorVida = (vidasJugadores[i] > 0) ? ColoresANSI.VERDE : ColoresANSI.ROJO;
                System.out.println((i + 1) + ". " + jugadores[i] + colorVida + " [Vidas: " + vidasJugadores[i] + "]" + ColoresANSI.RESET);
            }

            disparar = LectorConsola.pedirEntero("\nIntroduce a quien quieres disparar: ", 1, jugadores.length) - 1;

            if (disparar >= 0 && disparar <= jugadores.length - 1) {
                jugadorValido = true;
            }else {
                System.out.println("Selecciona un jugador valido");
            }
        }
        return disparar;
    }

    // Ejecutamos la opción elegida.
    public static void ejecutarOpcion(int accion1, int turnoActual, String[] jugadores, int[] vidasJugadores) {
        if (accion1 == 1) {
            tomarPistolaYDisparar(turnoActual, jugadores, vidasJugadores);
        } else if (accion1 == 2) {
            pasarTurno(jugadores[turnoActual]);
        }
    }

    // Pasamos al siguiente jugador.
    public static int avanzarTurno(int turnoActual, int totalJugadores) {
        turnoActual++;
        if (turnoActual >= totalJugadores) {
            turnoActual = 0;
        }
        return turnoActual;
    }

    // Comprobamos que jugadores tienen 0 vidas.
    public static int contarJugadoresVivos(int[] vidasJugadores) {
        int jugadoresVivos = 0;
        for (int i = 0; i < vidasJugadores.length; i++) {
            if (vidasJugadores[i] > 0) {
                jugadoresVivos++;
            }
        }
        return jugadoresVivos;
    }

    // Mensaje de victoria.
    public static void anunciarGanador(String[] jugadores, int[] vidasJugadores) {
        String ultimoSuperviviente = "";
        for (int i = 0; i < jugadores.length; i++) {
            if (vidasJugadores[i] > 0) {
                ultimoSuperviviente = jugadores[i];
            }
        }
        System.out.println(ColoresANSI.VERDE_BRILLANTE + ColoresANSI.NEGRITA
                + "\nEnhorabuena " + ultimoSuperviviente + " has sido el ultimo jugador con vida"
                + ColoresANSI.RESET);
    }
}


