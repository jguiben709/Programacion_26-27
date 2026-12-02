package tema3.cadenas;

public class Ejercicio4 {

    static void sustituirPalabra(StringBuilder sb, String pal1, String pal2) {
        //Buscar pal1 y sustituirla por pal2
        int start = sb.indexOf(pal1);
        int end = pal1.length() + start;
        sb.replace(start, end, pal2);
    }

    /**
     * Encripta un mensaje
     * @param mensaje
     * @return
     */
    static String encriptar(String mensaje) {
        StringBuilder sb = new StringBuilder(mensaje);

        sustituirPalabra(sb, "Donald", "Vladimir");
        sustituirPalabra(sb, "Trump", "Putin");

        for(int i=0; i < sb.length(); i++) {
            switch(sb.charAt(i)) {
                case 'a' -> sb.setCharAt(i, '1');
                case 'e' -> sb.setCharAt(i, '2');
                case 'i' -> sb.setCharAt(i, '3');
                case 'o' -> sb.setCharAt(i, '4');
                case 'u' -> sb.setCharAt(i, '5');
                default -> {}
            }
        }

        sb.reverse();
        return sb.toString();
    }

    static String desencriptar(String mensaje) {
        StringBuilder sb = new StringBuilder(mensaje);
        sb.reverse();
        for(int i=0; i < sb.length(); i++) {
            switch(sb.charAt(i)) {
                case '1' -> sb.setCharAt(i, 'a');
                case '2' -> sb.setCharAt(i, 'e');
                case '3' -> sb.setCharAt(i, 'i');
                case '4' -> sb.setCharAt(i, 'o');
                case '5' -> sb.setCharAt(i, 'u');
                default -> {}
            }
        }

        sustituirPalabra(sb, "Vladimir", "Donald");
        sustituirPalabra(sb, "Putin", "Trump");

        return sb.toString();
    }

    static void main() {
        /*
            Encripta una cadena dada, modifica las vocales por:
            a -> 1
            e -> 2
            i -> 3
            o -> 4
            u -> 5
            Sustituye las palabras:
            - Donald -> Vladimir
            - Trump -> Putin
            Luego dale la vuelta
            Pista: charAt, setCharAt
         */

        String mensaje = "Soy Donald Trump, voy a invadir Cuevas esta noche";
        IO.println(encriptar(mensaje));
        IO.println(desencriptar(encriptar(mensaje)));



    }
}
