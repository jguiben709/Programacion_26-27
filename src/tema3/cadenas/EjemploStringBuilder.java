package tema3.cadenas;

public class EjemploStringBuilder {
    static void main() {

        StringBuilder cadenaGrande = new StringBuilder("Cadena: ");

        for(int i=0; i < 100; i++) {
            cadenaGrande.append("|" + i);
        }

        IO.println(cadenaGrande);

        StringBuilder sb = new StringBuilder();
        sb.append("Hola ").append("Mundo ").append("Cruel "); //Puedes encadenar append
        //Hola Mundo Cruel
        sb.insert(5,"Maldito "); //Desplaza el resto del String
        IO.println(sb);

        sb.delete(5,13);
        IO.println(sb);

        IO.println(sb.reverse());

    }
}
