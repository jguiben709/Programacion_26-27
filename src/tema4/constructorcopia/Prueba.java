package tema4.constructorcopia;

public class Prueba {

    static void main() {

        EspadaLaser el1 = new EspadaLaser("Titanio", "Verde", 100);
        EspadaLaser el2 = new EspadaLaser("Adamantium", "Rojo", 150);
        //EspadaLaser el3 = el1; //No funciona
        EspadaLaser el3 = new EspadaLaser(el1); //Nuevo objeto con valores copiados
        el3.setPotencia(99);

        IO.println(el1);
        IO.println(el2);
        IO.println(el3);

        IO.println(el3.sablear());
        IO.println(el3.sablear(2));



    }
}
