package tema4.ejemplo1;

public class Prueba {

    static void main() {

        Personaje gandalf = new Personaje("Gandalf", "Mago", 100, 20);

        Personaje frodo = new Personaje("Frodo Bolsom", "Hobbit", 50);

        IO.println(gandalf.getVida());
        IO.println(frodo.getVida());

        //IO.println(frodo);

        frodo.recibirDanio(22);

        IO.println(frodo.getVida());

        gandalf.golpear(frodo);

        IO.println(frodo.getVida());


    }
}
