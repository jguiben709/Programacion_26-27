package tema3.pruebaescrita;

import java.util.Arrays;

public class EncuestaHotel {

    /**
     * Cuenta cuántos clientes han dado cada puntuación
     * @param valoraciones
     * @return
     *     IllegalArgument Si alguna valoración no está entre 1 y 5
     */
    public static int[] contarPorPuntuacion(int[] valoraciones) {
        int[] puntuaciones = new int[6]; //Variables contador para cada nota
        //puntuaciones[1] --> cuántos 1 hay

        for(int i=0; i < valoraciones.length; i++) {
            if (valoraciones[i] >= 1 && valoraciones[i] <= 5) {
                puntuaciones[ valoraciones[i] ]++;
            } else {
                throw new IllegalArgumentException("Puntuación no válida");
            }
        }

        return puntuaciones;
    }

    /**
     * La media de las valoraciones. Si el array está vacío, devuelve 0.
     * @param valoraciones
     * @return
     */
    public static double media(int[] valoraciones) {
        double media = 0.0;

        if (valoraciones.length == 0)
            return 0.0;

        for(int i=0; i < valoraciones.length; i++) {
            media += valoraciones[i];
        }
        return media / valoraciones.length;
    }

    /**
     * Recibe el array de contadores y devuelve la puntuación más repetida
     * (de 1 a 5, no el número de veces).
     * Si hay empate, la puntuación más alta.
     * @param conteos
     * @return
     */
    public static int moda(int[] conteos) {
        int maximo = Integer.MIN_VALUE;
        int posicion_max = 0;

        //conteos = { 0, 3, 2, 5, 6, 8 }
        //               1  2  3  4  5
        for(int i=0; i < conteos.length; i++) {
            if (conteos[i] >= maximo) {
                maximo = conteos[i];
                posicion_max = i;
            }
        }

        return posicion_max;
    }

    /**
     * El porcentaje de clientes que han puntuado 4 o 5. Si el array está vacío, devuelve 0.
     * @param valoraciones
     * @return
     */
    public static double porcentajeSatisfechos(int[] valoraciones) {
        double satisfechos = 0.0;
        int total = 0;
        int[] puntuaciones = contarPorPuntuacion(valoraciones);

        for(int i=1; i < puntuaciones.length; i++) {
            total += puntuaciones[i];
        }

        satisfechos += puntuaciones[4];
        satisfechos += puntuaciones[5];

        return satisfechos / total * 100.0;
    }

    /**
     * Metodo privado para pintar tantos asteriscos como indica el número num
     * Además pinto espacios para completar huecos hasta el máximo, la moda
     * @param conteos
     * @param num
     */
    private static void pintarAst(int[] conteos, int num) {
        int moda = moda(conteos);
        int posicion = conteos[moda];

        for(int i=0; i < num; i++) {
            IO.print("*");
        }
        for(int i=num; i < posicion; i++) {
            IO.print(" ");
        }
    }
    /**
     * Muestra una línea por puntuación, de la 5 a la 1, con un * por cada cliente,
     * el número de clientes y el porcentaje sobre el total
     * @param conteos
     */
    public static void histograma(int[] conteos) {
        double total=0;

        //Calculamos el total de puntuaciones para el porcentaje
        for(int i=1; i < conteos.length; i++) {
            total += conteos[i];
        }

        for(int i=5; i > 0; i--) {
            System.out.printf("%d | ",i);
            pintarAst(conteos, conteos[i]);
            System.out.printf("  %2d", conteos[i]);
            System.out.printf("  ( %5.2f %% )" , (conteos[i] / total * 100));
            System.out.print("\n");
        }
    }

    static void main() {
        int[] encuesta = {5, 4, 4, 3, 5, 1, 5, 4, 2, 5, 3, 4, 5, 5, 4, 3, 5, 2, 4, 5};

        IO.println(Arrays.toString(contarPorPuntuacion(encuesta)));
        IO.println(media(encuesta));
        IO.println(moda(contarPorPuntuacion(encuesta)));
        IO.println(porcentajeSatisfechos(encuesta));
        histograma(contarPorPuntuacion(encuesta));

    }
}
