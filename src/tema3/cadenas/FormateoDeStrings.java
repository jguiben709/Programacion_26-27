package tema3.cadenas;

public class FormateoDeStrings {

    static final int NUM_FILAS=4;
    static final int NUM_COLUMNAS=4;

    static double generarDouble(int min, int max) {
        return (Math.random() * (max - min + 1)) + min;
    }

    static void pintar(double[][] m) {
        for(int i=0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                IO.print( String.format("%7.2f ", m[i][j]) );
            }
            IO.println();
        }
    }

    static void main() {

        double[][] puntuaciones = new double[NUM_FILAS][NUM_COLUMNAS];

        //Rellenar la matriz con valores entre 1 y 10
        for(int i=0; i < puntuaciones.length; i++) {
            for(int j=0; j < puntuaciones[i].length; j++) {
                puntuaciones[i][j] = generarDouble(1,200);
            }
        }

        pintar(puntuaciones);






    }
}
