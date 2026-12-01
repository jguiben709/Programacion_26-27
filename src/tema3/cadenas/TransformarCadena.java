package tema3.cadenas;

public class TransformarCadena {

    static void main() {

        String s = " El lenguaje Java mola ";
        String o = " Somos programadores Java y nos gusta Java ";

        IO.println(s);
        IO.println(s.strip());

        IO.println(s.toLowerCase());
        IO.println(s.toUpperCase());

        IO.println(s.replace("Java", "Kotlin"));
        IO.println(o.replace("Java", "Python"));

        IO.println(s.substring(3,8)); // _leng

    }
}
