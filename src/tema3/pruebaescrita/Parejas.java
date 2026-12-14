package tema3.pruebaescrita;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

/**
 * Ejercicio 3, opción A (Matrices) - Juego de parejas.
 * Prueba escrita 1.ª evaluación 2026-2027 - Programación (CFGS DAW).
 *
 * Un tablero de 4x4 tiene las letras de la A a la H, cada una dos veces, boca abajo.
 * En cada turno el jugador levanta dos cartas: si tienen la misma letra, se quedan
 * descubiertas; si no, se vuelven a tapar. La partida termina cuando están todas
 * descubiertas.
 *
 * Se usan dos matrices del mismo tamaño:
 *   - char[][] tablero: la letra de cada carta.
 *   - boolean[][] descubiertas: true si la carta está boca arriba.
 *
 * Alumno/a: ______________________________
 */
public class Parejas {

    // ======================== CONSTANTES (no modificar) ========================
    static final int TAM = 4;
    static final char OCULTA = '?';
    static final Random RANDOM = new Random();

    /** Pon true para ejecutar las pruebas automáticas en lugar de jugar. */
    static final boolean MODO_PRUEBAS = true;

    // ============================ PROGRAMA PRINCIPAL ============================
    // (ya hecho, no hace falta modificarlo)

    public static void main(String[] args) {
        if (MODO_PRUEBAS) {
            pruebas();
            return;
        }
        try {   // el catch es por si algún método aún está sin hacer
            jugar(new Scanner(System.in));
        } catch (UnsupportedOperationException e) {
            System.out.println("Método sin hacer: " + e.getMessage());
        }
    }

    /** Juega una partida completa. */
    static void jugar(Scanner sc) {
        char[][] tablero = new char[TAM][TAM];
        boolean[][] descubiertas = new boolean[TAM][TAM];
        rellenarTablero(tablero);


        barajar(tablero);
        int intentos = 0;

        System.out.println("========= JUEGO DE PAREJAS =========");
        while (!todasDescubiertas(descubiertas)) {
            mostrarTablero(tablero, descubiertas);

            System.out.println("Primera carta:");
            int[] c1 = leerCasilla(sc, descubiertas);
            descubiertas[c1[0]][c1[1]] = true;   // se levanta para enseñarla
            mostrarTablero(tablero, descubiertas);

            System.out.println("Segunda carta:");
            int[] c2 = leerCasilla(sc, descubiertas);
            descubiertas[c2[0]][c2[1]] = true;
            mostrarTablero(tablero, descubiertas);
            intentos++;

            if (sonPareja(tablero, c1[0], c1[1], c2[0], c2[1])) {
                System.out.println("¡Pareja!");
            } else {
                System.out.println("No son pareja. Memorízalas y pulsa ENTER...");
                sc.nextLine();
                sc.nextLine();
                System.out.println("\n".repeat(30));   // para que no se vean las cartas
                descubiertas[c1[0]][c1[1]] = false;    // se vuelven a tapar
                descubiertas[c2[0]][c2[1]] = false;
            }
        }
        System.out.println("¡Enhorabuena! Has encontrado todas las parejas en " + intentos + " intentos.");

    }

    /**
     * Pide fila y columna (1-4) hasta que sean una casilla válida y la
     * devuelve en base 0 como {fila, columna}.
     */
    static int[] leerCasilla(Scanner sc, boolean[][] descubiertas) {
        while (true) {
            try {
                System.out.print("  Fila (1-" + TAM + "): ");
                int f = sc.nextInt() - 1;
                System.out.print("  Columna (1-" + TAM + "): ");
                int c = sc.nextInt() - 1;
                if (casillaValida(descubiertas, f, c)) {
                    return new int[] {f, c};
                }
                System.out.println("  Esa casilla no existe o ya está descubierta.");
            } catch (InputMismatchException e) {
                System.out.println("  Tienes que escribir un número.");
                sc.nextLine();
            }
        }
    }

    // ===================== MÉTODOS QUE TIENES QUE COMPLETAR =====================

    public static int generarAleatorio(int min, int max) {
        return (int) (RANDOM.nextDouble() * (max - min + 1) + min);
    }

    /**
     * A.1 - Rellena el tablero, fila a fila, con las letras de la A a la H,
     * cada una dos veces seguidas:
     *   A A B B
     *   C C D D
     *   E E F F
     *   G G H H
     */
    static void rellenarTablero(char[][] tablero) {
        char letra = 'A';
        for(int i=0; i < TAM; i++) {
            tablero[i][0] = letra;
            tablero[i][1] = letra;
            letra++;
            tablero[i][2] = letra;
            tablero[i][3] = letra;
            letra++;
        }
    }

    /**
     * A.2 - Baraja el tablero: recorre todas las casillas e intercambia cada una
     * con otra casilla elegida al azar.
     */
    static void barajar(char[][] tablero) {
        int posFila=0, posCol=0;
        char temp; //auxiliar para intercambiar

        for(int i=0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {

                //Genero aleatoriamente una i,j donde voy a intercambiar la carta
                posFila = generarAleatorio(0,3);
                posCol = generarAleatorio(0,3);

                //Intercambiar valores
                temp = tablero[i][j];
                tablero[i][j] = tablero[posFila][posCol];
                tablero[posFila][posCol] = temp;
            }
        }
    }

    /**
     * A.3 - Muestra el tablero con los números de fila y columna (del 1 al 4).
     * Las cartas descubiertas muestran su letra y las demás, OCULTA ('?'):
     *
     *      1 2 3 4
     *   1  ? A ? ?
     *   2  ? ? ? A
     *   3  ? ? ? ?
     *   4  ? ? ? ?
     */
    static void mostrarTablero(char[][] tablero, boolean[][] descubiertas) {
        //PRIMERA FILA
        IO.print("  ");
        for(int i=0; i < TAM; i++) {
            IO.print( (i+1) + " ");
        }
        IO.println();

        for(int i=0; i < TAM; i++) {
            IO.print((i+1) + " ");
            for(int j=0; j < TAM; j++) {
                if (descubiertas[i][j]) {
                    IO.print(tablero[i][j] + " ");
                } else {
                    IO.print("? ");
                }
            }
            IO.println();
        }
    }

    /**
     * A.4 - Indica si (f, c) es una casilla que se puede levantar: está dentro
     * del tablero (0 a TAM-1) y todavía no está descubierta.
     */
    static boolean casillaValida(boolean[][] descubiertas, int f, int c) {
        boolean valida = true;

        //Comprobar que f y c no están fuera de rango, si lo están salimos con false
        if (f < 0 || f > TAM-1 || c < 0 || c > TAM-1){
            return false;
        }

        //Comprobar que la casilla que queremos descubrir ya está descubierta, si lo está
        //salimos con false, no es válida pues ya está descubierta
        if (descubiertas[f][c]) {
            return false;
        }

        return valida;
    }

    /**
     * A.5 - Indica si las cartas (f1, c1) y (f2, c2) son pareja: tienen la misma
     * letra y son casillas distintas.
     */
    static boolean sonPareja(char[][] tablero, int f1, int c1, int f2, int c2) {
        boolean sonPareja = true;

        //No son distintas casillas
        if (f1 == f2 && c1 == c2)
            return false;

        //No son pareja
        if (tablero[f1][c1] != tablero[f2][c2])
            return false;

        return sonPareja;
    }

    /**
     * A.6 - Indica si todas las cartas están descubiertas.
     */
    static boolean todasDescubiertas(boolean[][] descubiertas) {
        boolean todas = true;

        for(int i=0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (! descubiertas[i][j])
                    return false;
            }
        }

        return todas;
    }

    // =============================== PRUEBAS ===============================
    // (ya hecho) Pon MODO_PRUEBAS = true y ejecuta para comprobar tus métodos.

    static void pruebas() {
        String[] apartados = {"A.1", "A.2", "A.3", "A.4", "A.5", "A.6"};
        for (String apartado : apartados) {
            System.out.println("--- " + apartado + " ---");
            try {
                switch (apartado) {
                    case "A.1" -> pruebasRellenar();
                    case "A.2" -> pruebasBarajar();
                    case "A.3" -> pruebasMostrar();
                    case "A.4" -> pruebasCasillaValida();
                    case "A.5" -> pruebasSonPareja();
                    default -> pruebasTodasDescubiertas();
                }
            } catch (UnsupportedOperationException e) {
                System.out.println("  SIN HACER: " + e.getMessage());
            }
        }
    }

    /** Tablero ordenado, sin barajar. */
    static char[][] tableroOrdenado() {
        return new char[][] {
            {'A', 'A', 'B', 'B'},
            {'C', 'C', 'D', 'D'},
            {'E', 'E', 'F', 'F'},
            {'G', 'G', 'H', 'H'}
        };
    }

    static void pruebasRellenar() {
        char[][] t = new char[TAM][TAM];
        rellenarTablero(t);
        comprobar("tablero relleno en orden", comoTexto(t), comoTexto(tableroOrdenado()));
    }

    static void pruebasBarajar() {
        char[][] t = tableroOrdenado();
        barajar(t);
        comprobar("sigue habiendo dos cartas de cada letra", dosDeCada(t), true);
        boolean cambia = false;
        for (int i = 0; i < 5 && !cambia; i++) {   // 5 intentos por si sale el mismo orden
            char[][] otro = tableroOrdenado();
            barajar(otro);
            cambia = !comoTexto(otro).equals(comoTexto(tableroOrdenado()));
        }
        comprobar("cambia el orden de las cartas", cambia, true);
    }

    static void pruebasMostrar() {
        boolean[][] d = new boolean[TAM][TAM];
        comprobar("todas boca abajo", salidaDeMostrar(tableroOrdenado(), d),
                "1234" + "1????" + "2????" + "3????" + "4????");
        d[0][1] = true;
        d[3][3] = true;
        comprobar("con (0,1) y (3,3) descubiertas", salidaDeMostrar(tableroOrdenado(), d),
                "1234" + "1?A??" + "2????" + "3????" + "4???H");
    }

    static void pruebasCasillaValida() {
        boolean[][] d = new boolean[TAM][TAM];
        d[1][2] = true;
        comprobar("(0,0) boca abajo", casillaValida(d, 0, 0), true);
        comprobar("(3,3) boca abajo (esquina)", casillaValida(d, 3, 3), true);
        comprobar("(1,2) ya descubierta", casillaValida(d, 1, 2), false);
        comprobar("fila -1", casillaValida(d, -1, 0), false);
        comprobar("columna 4", casillaValida(d, 0, 4), false);
    }

    static void pruebasSonPareja() {
        char[][] t = tableroOrdenado();
        comprobar("(0,0) y (0,1): A y A", sonPareja(t, 0, 0, 0, 1), true);
        comprobar("(3,2) y (3,3): H y H", sonPareja(t, 3, 2, 3, 3), true);
        comprobar("(0,0) y (1,0): A y C", sonPareja(t, 0, 0, 1, 0), false);
        comprobar("(2,1) y (2,1): la misma carta", sonPareja(t, 2, 1, 2, 1), false);
    }

    static void pruebasTodasDescubiertas() {
        boolean[][] d = new boolean[TAM][TAM];
        comprobar("ninguna descubierta", todasDescubiertas(d), false);
        for (boolean[] fila : d) {
            java.util.Arrays.fill(fila, true);
        }
        comprobar("todas descubiertas", todasDescubiertas(d), true);
        d[3][3] = false;
        comprobar("todas menos la última", todasDescubiertas(d), false);
    }

    /** ¿Aparece cada letra de la A a la H exactamente dos veces? */
    static boolean dosDeCada(char[][] t) {
        int[] veces = new int[8];
        for (char[] fila : t) {
            for (char letra : fila) {
                if (letra < 'A' || letra > 'H') {
                    return false;
                }
                veces[letra - 'A']++;
            }
        }
        for (int v : veces) {
            if (v != 2) {
                return false;
            }
        }
        return true;
    }

    /** Devuelve el tablero como texto, una fila tras otra. */
    static String comoTexto(char[][] t) {
        StringBuilder sb = new StringBuilder();
        for (char[] fila : t) {
            sb.append(fila).append(' ');
        }
        return sb.toString().replace('\0', '?');
    }

    /** Captura lo que escribe mostrarTablero, sin espacios ni saltos de línea. */
    static String salidaDeMostrar(char[][] t, boolean[][] d) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        try {
            mostrarTablero(t, d);
        } finally {
            System.setOut(original);
        }
        return buffer.toString().replaceAll("\\s", "");
    }

    /** Muestra OK o FALLO comparando el valor obtenido con el esperado. */
    static void comprobar(String descripcion, Object obtenido, Object esperado) {
        boolean ok = obtenido.equals(esperado);
        System.out.printf("  %-5s %s", ok ? "OK" : "FALLO", descripcion);
        if (!ok) {
            System.out.print("  -> obtenido: " + obtenido + ", esperado: " + esperado);
        }
        System.out.println();
    }
}
