package tema3.cadenas;

public class Ejercicio1 {
    static void main() {

        String cadena = "En un lugar de la mancha de cuyo nombre no quiero de acordarme";

        //Busca todas las veces que aparece la subcadena "de" en el texto
        //indicando la posición donde aparece
        int contador = 0;
        int indice = 0;
        do {
            indice = cadena.indexOf("de", indice);
            if (indice != -1) {
                IO.println("Encontrado 'de' en " + indice);
                indice += 2;
                contador++;
            }
        } while (indice != -1);

        IO.println("La cadena 'de' aparece " + contador + " veces");

    }
}
