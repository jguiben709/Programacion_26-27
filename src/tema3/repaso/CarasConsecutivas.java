package tema3.repaso;

import java.util.Arrays;

public class CarasConsecutivas {


    /**
     * Genera número aleatorio entre min y max
     * @param min
     * @param max
     * @return
     */
    public static int generarAleatorio(int min, int max) {
        return (int) (Math.random() * (max - min + 1) + min);
    }

    /**
     * Calcula la media aritmética de los valores enteros de un array
     * @param array
     * @return
     */
    public static double mediaAritmetica(int[] array) {
        double acumulador = 0;
        for(int i=0; i < array.length; i++) {
            acumulador += array[i];
        }
        return acumulador / array.length;
    }

    /**
     * Calcula cuántas tiradas consecutivas se producen
     * @param array
     * @return
     */
    public static double porcentajeParejasConsecutivas(int[] array) {
        int contador=0;

        for(int i=0; i < array.length-1; i++) {
            if (array[i] == array[i+1]) {
                contador++;
            }
        }

        return (((double) contador) / array.length) * 100.0;
    }

    /**
     * Me devuelve un array con las caras que no han salido
     * @param array
     * @return
     */
    public static int[] carasNoSalidas(int[] array) {
        int[] noSalidas = new int[array.length];
        //Recibe el array de contadores
        for(int i=0; i < array.length; i++) {
            if (array[i] == 0) {
                //La cara i+1 no ha salido
                noSalidas[i] = 1;
            }
        }
        return noSalidas;
    }

    // --------------- MAIN ------------------------------------------
    static void main() {
        final int NUM_VECES = 10;
        final int NUM_CARAS = 8;

        int[] tiradas = new int[NUM_VECES];
        int[] contadores = new int[NUM_CARAS]; //En lugar de hacer 8 variables

        int tirada=0;

        for(int i=0; i < NUM_VECES; i++) {
            //Tirada del dado
            tirada = generarAleatorio(1, NUM_CARAS);
            //Guardamos en el array de tiradas
            tiradas[i] = tirada;
            //Incremento el contador de lo que haya salido en el dado - 1 (arrays empiezan en 0)
            contadores[ tirada-1 ]++;
        }

        IO.println(Arrays.toString(tiradas));
        IO.println(Arrays.toString(contadores));

        for(int i=0; i < NUM_CARAS; i++) {
            IO.println("El número " + (i+1) + " sale " + contadores[i] + " veces");
        }

        //Sacar las caras que más salen --> METODO
        int maximo = Integer.MIN_VALUE; //contadores[0]
        for(int i=0; i < contadores.length; i++) {
            if (contadores[i] > maximo) {
                maximo = contadores[i];
            }
        }
        for(int i=0; i < contadores.length; i++) {
            if (contadores[i] == maximo) {
                IO.println("La cara con el " + (i+1) + " sale " + maximo + " veces");
            }
        }

        //Media aritmética de los resultados
        IO.println("La media de las tiradas es " + mediaAritmetica(tiradas));

        //Porcentaje de repetidos
        IO.println("El porcentaje de repetidos es: " + porcentajeParejasConsecutivas(tiradas));

        //Pintar no salidas
        int[] noSalidas = carasNoSalidas(contadores);
        for(int i=0; i < noSalidas.length; i++) {
            if (noSalidas[i] == 1) {
                IO.println("La cara " + (i+1) + " no ha salido");
            }
        }


    }
}
