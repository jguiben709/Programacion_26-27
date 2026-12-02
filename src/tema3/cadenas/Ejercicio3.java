package tema3.cadenas;

public class Ejercicio3 {
    static void main() {

        /*
         Escribe un metodo static en Java que tome una cadena de texto con palabras separadas por comas, elimine los espacios sobrantes alrededor de cada palabra, convierta la palabra a mayúsculas y vuelva a unirlas en una sola frase separadas por un guion (-). Y devuelva la cadena resultado.

            • Entrada al metodo: "  java,  python, javascript,   c++  "
            • Salida del metodo: "JAVA - PYTHON - JAVASCRIPT - C++"
         */

        String cadena = "  java,  python, javascript,   c++  ";
        String resultado;

        String[] trozos = cadena.split(",");
        for(int i=0; i < trozos.length; i++) {
            trozos[i] = trozos[i].strip().toUpperCase();
            IO.println("|" + trozos[i] + "|");
        }

        resultado = String.join(" - ", trozos);
        IO.println("Cadena reconstruida: " + resultado);


    }
}
