package tema3.cadenas;

public class ConversionCadenas {

    static int leerTecladoInt(String mensaje) {
        int numero=0;
        do {
            try {
                numero = Integer.parseInt(IO.readln(mensaje));
            } catch (NumberFormatException ex) {
                IO.println("Escribe un número válido");
            }
        } while (numero <=0 );
        return numero;
    }

    static double leerTecladoDouble(String mensaje) {
        double numero=0.0;
        do {
            try {
                numero = Double.parseDouble(IO.readln(mensaje));
            } catch (NumberFormatException ex) {
                IO.println("Escribe un número válido");
            }
        } while (numero <=0 );
        return numero;
    }

    static void main() {

        int edad=0;
        double precio=0.0;

        //Integer.parseInt -> intenta convertir un String a un int
        edad = leerTecladoInt("Dime tu edad: ");
        IO.println("Tu edad es: " + edad);

        //Double.parseDouble intenta convertir un String a double
        precio = leerTecladoDouble("Dime el precio: ");
        IO.println("El precio es: " + precio);

        //Pasar de int a String
        String edadStr = String.valueOf(edad);

        //Pasar de double a String
        String precioStr = String.valueOf(precio);

        IO.println(edadStr + " - " + precioStr);

    }
}
