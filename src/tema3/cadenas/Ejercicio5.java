package tema3.cadenas;

public class Ejercicio5 {

    static void sustituirPalabra(StringBuilder sb, String pal1, String pal2) {
        //Buscar pal1 y sustituirla por pal2
        int start = sb.indexOf(pal1);
        int end = pal1.length() + start;
        sb.replace(start, end, pal2);
    }

    static final String[] spanish = { "Hola", "Adiós", "la", "el", "Java", "Programación", "mola", "poco", "mucho" };

    static void main() {

        String mensaje = "Hola, la programación Java mola mucho";
    }
}
