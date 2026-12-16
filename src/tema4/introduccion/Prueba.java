package tema4.introduccion;

public class Prueba {

    static void main() {

        Personaje gandalf = new Personaje("Gandalf", "Mago", 100, 20);

        Personaje gandalfElBlanco = new Personaje("Gandalf", "Mago", 100, 20, new Armadura("Capa blanca", 30));

        Personaje frodo = new Personaje("Frodo Bolsom", "Hobbit", 50);

        IO.println(gandalf.getVida());
        IO.println(frodo);

        //IO.println(frodo);

        frodo.recibirDanio(22);

        IO.println(frodo.getVida());

        gandalf.golpear(frodo);

        IO.println(frodo.getVida());

        frodo.setArmadura(new Armadura("Capa verde de Galadriel", 10));

        IO.println(frodo);


    }
}
