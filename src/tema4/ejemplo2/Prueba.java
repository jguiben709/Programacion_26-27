package tema4.ejemplo2;

import tema4.ejemplo1.Armadura;

public class Prueba {

    static void main() {

        Coche c1 = new Coche("Seat", "rojo");
        Coche c2 = new Coche("Kia", "azul");

        Coche c3 = c1; //APUNTAN AL MISMO OBJETO
                       //UN MISMO OBJETO CON DOS NOMBRES c1 y c3

        c1.recorrer(120);
        c1.recorrer(80);
        c2.recorrer(5);

        c3.recorrer(100);

        IO.println(c1);
        IO.println(c2);
        IO.println(c3);


        c2 = null; //NO APUNTA A NINGÚN SITIO
        //c2.recorrer(10); //No se puede hacer, no apunta a ningún sitio

        c2 = new Coche("Ferrari", "Rojo");
        IO.println(c2);

        try {
            c2.recorrer(-100);
        } catch (Exception ex) {
            IO.println("Tonto, no metas kilómetros negativos");
        }
        IO.println(c2);

        c2.recorrer(10).recorrer(20).recorrer(20);
        IO.println(c2);

        Coche vacio = new Coche();
    }

}
