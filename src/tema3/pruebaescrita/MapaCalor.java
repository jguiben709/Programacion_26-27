package tema3.pruebaescrita;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Random;

/**
 * Ejercicio 3, opción B (Matrices) - Mapa de calor del invernadero.
 * Prueba escrita 1.ª evaluación 2026-2027 - Programación (CFGS DAW).
 *
 * El invernadero tiene una cuadrícula de 10x10 sensores de temperatura. La matriz
 * double[10][10] guarda la lectura de cada uno (ºC). Las filas y columnas van de 0 a 9.
 *
 * Alumno/a: ______________________________
 */
public class MapaCalor {

    // ======================== CONSTANTES (no modificar) ========================
    static final int N = 10;
    static final double TEMP_MIN = 22.0;      // rango de las lecturas normales
    static final double TEMP_MAX = 30.0;
    static final int NUM_FOCOS = 3;           // focos de calor
    static final double FOCO_MIN = 36.0;      // rango de los focos de calor
    static final double FOCO_MAX = 40.0;
    static final double MARGEN = 5.0;         // diferencia para que un punto sea crítico
    static final Random RANDOM = new Random();

    /** Pon true para ejecutar las pruebas automáticas en lugar del programa. */
    static final boolean MODO_PRUEBAS = true;

    // ============================ PROGRAMA PRINCIPAL ============================
    // (ya hecho, no hace falta modificarlo)

    public static void main(String[] args) {
        if (MODO_PRUEBAS) {
            pruebas();
            return;
        }
        try {   // el catch es por si algún método aún está sin hacer
            double[][] mapa = new double[N][N];
            rellenarAleatorio(mapa);
            mostrarMapa(mapa);

            double total = mediaTotal(mapa);
            double perimetro = mediaPerimetro(mapa);
            System.out.printf("Media de todo el invernadero: %.2f ºC%n", total);
            System.out.printf("Media del perímetro:          %.2f ºC%n", perimetro);

            System.out.println("\nPuntos críticos (a más de " + MARGEN + " ºC de la media del perímetro):");
            mostrarCriticos(mapa, perimetro);

            System.out.println("\nFila más caliente: " + filaMasCaliente(mapa));
        } catch (UnsupportedOperationException e) {
            System.out.println("Método sin hacer: " + e.getMessage());
        }
    }

    /** Muestra el mapa con los números de fila y columna (de 0 a 9). */
    static void mostrarMapa(double[][] mapa) {
        System.out.print("     ");
        for (int c = 0; c < N; c++) {
            System.out.printf("%6d", c);
        }
        System.out.println();
        for (int f = 0; f < N; f++) {
            System.out.printf("%3d  ", f);
            for (int c = 0; c < N; c++) {
                System.out.printf("%6.1f", mapa[f][c]);
            }
            System.out.println();
        }
        System.out.println();
    }

    // ===================== MÉTODOS QUE TIENES QUE COMPLETAR =====================

    /**
     * B.1 - Rellena el mapa con lecturas aleatorias entre TEMP_MIN y TEMP_MAX,
     * redondeadas a un decimal. Después coloca NUM_FOCOS focos de calor en
     * posiciones aleatorias DISTINTAS, con un valor entre FOCO_MIN y FOCO_MAX
     * (también con un decimal).
     */
    static void rellenarAleatorio(double[][] mapa) {
        int fila=0, col=0;
        for(int i=0; i < N; i++) {
            for(int j=0; j < N; j++) {
                mapa[i][j] = Math.round(RANDOM.nextDouble(TEMP_MIN, TEMP_MAX) * 10.0) / 10.0;
            }
        }

        //Valores fuera de rango, solo 3
        for(int i=0; i < NUM_FOCOS; i++) {
            fila = RANDOM.nextInt(0, N-1);
            col =  RANDOM.nextInt(0, N-1);
            mapa[fila][col] = Math.round(RANDOM.nextDouble(FOCO_MIN, FOCO_MAX) * 10.0) / 10.0;
        }
    }

    /**
     * B.2 - Devuelve la media de los 100 sensores.
     */
    static double mediaTotal(double[][] mapa) {
        double media=0.0;
        for(int i=0; i < N; i++) {
            for(int j=0; j < N; j++) {
                media += mapa[i][j];
            }
        }
        return (media / (N * N));
    }

    /**
     * B.3 - Devuelve la media de los sensores del perímetro: la primera y la
     * última fila y la primera y la última columna. Son 36 sensores: cada
     * esquina se cuenta UNA sola vez.
     */
    static double mediaPerimetro(double[][] mapa) {
        double media=0.0;

        for(int j=0; j < N; j++) {
            media += mapa[0][j];    //Primera fila
            media += mapa[N-1][j];  //Última fila
        }

        //OJO!!! quitamos las esquinas, ya están sumadas arriba
        for(int i=1; i < N-1; i++) {
            media += mapa[i][0];   //Primera columna
            media += mapa[i][N-1]; //Última columna
        }

        return media / ((N * 4) - 4);
    }

    /**
     * B.4 - Muestra los puntos críticos: los sensores cuya lectura se aleja más
     * de MARGEN grados (por encima o por debajo) de la media que se recibe.
     * Una línea por punto, empezando por sus coordenadas entre paréntesis:
     *
     *   (4, 5)  38,0 ºC  (+13,3)
     *   (7, 2)  18,0 ºC  (-6,7)
     *
     * Si no hay ninguno, muestra "No hay puntos críticos".
     */
    static void mostrarCriticos(double[][] mapa, double media) {
        int contador=0;

        for(int i=0; i < N; i++) {
            for(int j=0; j < N; j++) {
                if (Math.abs(mapa[i][j] - media) > MARGEN) {
                    contador++;
                    System.out.printf("(%d, %d)  ", i, j);
                    System.out.printf("%4.1f ºC  ", mapa[i][j]);
                    System.out.printf("(%4.1f) \n", Math.abs(mapa[i][j] - media));
                }
            }
        }
        if (contador == 0)
            IO.println("No hay puntos críticos");
    }

    /**
     * B.5 - Devuelve el número de la fila con mayor temperatura media.
     * Si hay empate, la primera.
     */
    static int filaMasCaliente(double[][] mapa) {
        double maximo = 0.0;
        double[] sumas = new double[N];

        //Calculamos las sumas de cada fila
        for(int i=0; i < N; i++) {
            for(int j=0; j < N; j++) {
                sumas[i] += mapa[i][j];
            }
        }

        //Calculamos el máximo de las filas
        for(int i=0; i < sumas.length; i++) {
            if (sumas[i] > maximo) {
                maximo = sumas[i];
            }
        }

        //Vemos la primera fila que iguala ese máximo
        for(int i=0; i < sumas.length; i++) {
            if (sumas[i] == maximo) {
                return i;
            }
        }

        return 0;
    }

    // =============================== PRUEBAS ===============================
    // (ya hecho) Pon MODO_PRUEBAS = true y ejecuta para comprobar tus métodos.

    static void pruebas() {
        String[] apartados = {"B.1", "B.2", "B.3", "B.4", "B.5"};
        for (String apartado : apartados) {
            System.out.println("--- " + apartado + " ---");
            try {
                switch (apartado) {
                    case "B.1" -> pruebasRellenar();
                    case "B.2" -> pruebasMediaTotal();
                    case "B.3" -> pruebasPerimetro();
                    case "B.4" -> pruebasCriticos();
                    default -> pruebasFilaMasCaliente();
                }
            } catch (UnsupportedOperationException e) {
                System.out.println("  SIN HACER: " + e.getMessage());
            }
        }
    }

    /** Mapa con todos los sensores a la misma temperatura. */
    static double[][] mapaUniforme(double valor) {
        double[][] m = new double[N][N];
        for (double[] fila : m) {
            java.util.Arrays.fill(fila, valor);
        }
        return m;
    }

    /**
     * Mapa de prueba: interior a 25,0, borde a 24,0, esquinas a 30,0 y cuatro
     * sensores especiales: (2,8) = 30,0, (4,5) = 38,0, (5,5) = 29,0 y (7,2) = 18,0.
     * Media del perímetro: 24,67. Media total: 25,03.
     */
    static double[][] mapaPrueba() {
        double[][] m = mapaUniforme(25.0);
        for (int k = 0; k < N; k++) {
            m[0][k] = 24.0;
            m[N - 1][k] = 24.0;
            m[k][0] = 24.0;
            m[k][N - 1] = 24.0;
        }
        m[0][0] = 30.0;
        m[0][N - 1] = 30.0;
        m[N - 1][0] = 30.0;
        m[N - 1][N - 1] = 30.0;
        m[2][8] = 30.0;
        m[4][5] = 38.0;
        m[5][5] = 29.0;
        m[7][2] = 18.0;
        return m;
    }

    static void pruebasRellenar() {
        boolean rangosBien = true, decimalesBien = true, focosBien = true;
        for (int vez = 0; vez < 200; vez++) {   // se prueba muchas veces porque es aleatorio
            double[][] m = new double[N][N];
            rellenarAleatorio(m);
            int focos = 0;
            for (double[] fila : m) {
                for (double v : fila) {
                    boolean normal = v >= TEMP_MIN && v <= TEMP_MAX;
                    boolean foco = v >= FOCO_MIN && v <= FOCO_MAX;
                    if (!normal && !foco) {
                        rangosBien = false;
                    }
                    if (foco) {
                        focos++;
                    }
                    if (Math.abs(v * 10 - Math.round(v * 10)) > 1e-9) {
                        decimalesBien = false;
                    }
                }
            }
            if (focos != NUM_FOCOS) {
                focosBien = false;
            }
        }
        comprobar("todas las lecturas están en su rango", rangosBien, true);
        comprobar("todas tienen un solo decimal", decimalesBien, true);
        comprobar("siempre hay exactamente 3 focos", focosBien, true);
    }

    static void pruebasMediaTotal() {
        comprobar("mapa uniforme a 25,0", redondear(mediaTotal(mapaUniforme(25.0))), 25.0);
        comprobar("mapa de prueba", redondear(mediaTotal(mapaPrueba())), 25.03);
    }

    static void pruebasPerimetro() {
        comprobar("mapa uniforme a 25,0", redondear(mediaPerimetro(mapaUniforme(25.0))), 25.0);
        comprobar("mapa de prueba (esquinas una sola vez)", redondear(mediaPerimetro(mapaPrueba())), 24.67);
    }

    static void pruebasCriticos() {
        double[][] m = mapaPrueba();
        String salida = salidaDeCriticos(m, 24.666666666666668);
        comprobar("coordenadas de los críticos del mapa de prueba", coordenadas(salida),
                "(0,0) (0,9) (2,8) (4,5) (7,2) (9,0) (9,9) ");
        comprobar("(5,5) no es crítico: se aleja menos de 5", salida.contains("(5, 5)") || salida.contains("(5,5)"), false);
        salida = salidaDeCriticos(mapaUniforme(25.0), 25.0);
        comprobar("mapa uniforme: avisa de que no hay ninguno", salida.contains("No hay puntos críticos"), true);
    }

    static void pruebasFilaMasCaliente() {
        comprobar("mapa de prueba", filaMasCaliente(mapaPrueba()), 4);
        comprobar("mapa uniforme (empate: la primera)", filaMasCaliente(mapaUniforme(25.0)), 0);
        double[][] m = mapaUniforme(25.0);
        m[9][3] = 31.0;
        comprobar("solo cambia la última fila", filaMasCaliente(m), 9);
    }

    /** Redondea a dos decimales para poder comparar medias. */
    static double redondear(double x) {
        return Math.round(x * 100) / 100.0;
    }

    /** Captura lo que escribe mostrarCriticos. */
    static String salidaDeCriticos(double[][] m, double media) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        try {
            mostrarCriticos(m, media);
        } finally {
            System.setOut(original);
        }
        return buffer.toString();
    }

    /**
     * Extrae las coordenadas de un texto, sin espacios: "(4,5) (7,2) ". De cada
     * línea se toma solo el primer paréntesis, que es donde van las coordenadas.
     */
    static String coordenadas(String texto) {
        StringBuilder sb = new StringBuilder();
        for (String linea : texto.split("\\R")) {
            int ini = linea.indexOf('(');
            int fin = linea.indexOf(')');
            if (ini != -1 && fin > ini) {
                String dentro = linea.substring(ini + 1, fin).replace(" ", "");
                sb.append('(').append(dentro).append(") ");
            }
        }
        return sb.toString();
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
