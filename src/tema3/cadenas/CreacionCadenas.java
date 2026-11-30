package tema3.cadenas;

public class CreacionCadenas {
    static void main() {
        //1. Un String es un objeto
        //2. Internamente es como un array de caracteres
        //3. Es inmutable. Cada vez que concatenamos se crea un objeto nuevo

        String mensaje = "HOLA";
        //String mensaje2 = new String("HOLA");

        char[] cadena = { 'H', 'O', 'L', 'A' };

        for(int i=0; i < cadena.length; i++) {
            IO.print(cadena[i]);
        }

        for(int i=0; i < mensaje.length(); i++) {
            IO.print(mensaje.charAt(i));
        }

        mensaje = null; //Se vacía y se libera
        mensaje = "";   //Lo mismo, cadena vacía, no apunta a nada y se libera







    }
}
