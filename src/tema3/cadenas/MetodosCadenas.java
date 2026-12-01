package tema3.cadenas;

import java.util.Locale;

public class MetodosCadenas {
    static void main() {

        String s = "El lenguaje Java";

        IO.println(s.length());
        IO.println(s.charAt(5));
        IO.println(s.indexOf("Java"));
        IO.println(s.indexOf("Javas")); //-1 No encontrado
        IO.println(s.indexOf("e")); // 4
        IO.println(s.toLowerCase().indexOf("e")); // 4
        IO.println(s.lastIndexOf("e")); // 10
        IO.println(s.indexOf("e", 11)); // -1

    }
}
