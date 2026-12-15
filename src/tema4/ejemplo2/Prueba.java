package tema4.ejemplo2;

public class Prueba {

    static void main() {

        Coche c1 = new Coche("Seat", "rojo");
        Coche c2 = new Coche("Kia", "azul");
        c1.recorrer(120);
        c1.recorrer(80);
        c2.recorrer(5);

        IO.println(c1);
        IO.println(c2);
    }

}
