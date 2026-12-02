package tema3.cadenas;

public class Ejercicio5 {

    static void sustituirPalabra(StringBuilder sb, String pal1, String pal2) {
        //Buscar pal1 y sustituirla por pal2
        int start = sb.indexOf(pal1);
        int end = pal1.length() + start;
        if (start >= 0)
            sb.replace(start, end, pal2);
    }

    static final String[] spanish = { "Hola", "Adiós", "la", "el", "Java", "programación", "mola", "poco", "mucho" };
    static final String[] english = { "Hello", "Bye", "the", "the", "Java", "programming", "cool", "a bit", "a lot" };


    static void main() {

        String mensaje = "Hola, la programación Java mola mucho";

        StringBuilder sb = new StringBuilder(mensaje);
        for(int i=0; i < spanish.length; i++) {
            sustituirPalabra(sb, spanish[i], english[i]);
        }
        IO.println(sb);
    }
}
