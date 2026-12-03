package tema3.repaso;

public class Mastermind {

    /*
        El ordenador genera aleatoriamente un número de 4 cifras
        Tenéis 10 intentos para adivinarlo
        En cada intento el ordenador te responde con:
        - Números de muertos: de tús números cuántos coinciden en la misma posición
        - Números de heridos: de tús números cuáles están, pero no en la misma posición

    */

    public static int generarAleatorio(int min, int max) {
        return (int) (Math.random() * (max - min + 1) + min);
    }

    public static void pintarNumero(int[] array) {
        for(int i=0; i < array.length; i++)
            IO.print(array[i]);
        IO.println();
    }

    /**
     * Pide un número de cuatro cifras al usuario, y lo valida
     * @return
     */
    public static int pedirNumero() {
        do {
            String numeroStr = IO.readln("Dime qué número estoy pensando, debe ser de cuatro cifras: ");
            try {
                int numero = Integer.parseInt(numeroStr);
                if (numeroStr.length() == 4 && numero >= 1000 && numero <= 9999) {
                    return numero;
                }
            } catch (NumberFormatException ex) {
                IO.println("No has escrito un número válido");
                continue;
            }
            IO.println("Debe ser un número de cuatro cifras");
        } while (true);
    }

    /**
     * Comprueba si el número que ha introducido el usuario es igual al que hay que adivinar
     * @param numAdivinar
     * @param numUsuario
     * @return
     */
    public static boolean iguales(int[] numAdivinar, int numUsuario) {
        return numAdivinar[0] * 1000 + numAdivinar[1] * 100
                + numAdivinar[2] * 10 + numAdivinar[3] == numUsuario;
    }

    /**
     * Convierte un número de cuatro cifras en un array de cuatro posiciones
     * @param numero
     * @return
     */
    public static int[] convertirNumero(int numero) {
        int[] cifras = new int[4];
        for (int i = cifras.length - 1; i >= 0; i--) {
            cifras[i] = numero % 10;
            numero /= 10;
        }
        return cifras;
    }

    /**
     * Cuenta el número de muertos en un intento
     * @param numeroUsuario
     * @param numeroAdivinar
     * @return
     */
    public static int contarMuertos(int[] numeroUsuario, int[] numeroAdivinar) {
        int muertos = 0;
        for (int i = 0; i < numeroAdivinar.length; i++) {
            if (numeroUsuario[i] == numeroAdivinar[i]) {
                muertos++;
            }
        }
        return muertos;
    }

    /**
     * Cuenta el número de heridos en un intento
     * @param numeroUsuario
     * @param numeroAdivinar
     * @return
     */
    public static int contarHeridos(int[] numeroUsuario, int[] numeroAdivinar) {
        int[] cifrasUsuario = new int[10];
        int[] cifrasAdivinar = new int[10];

        for (int i = 0; i < numeroAdivinar.length; i++) {
            if (numeroUsuario[i] != numeroAdivinar[i]) {
                cifrasUsuario[numeroUsuario[i]]++;
                cifrasAdivinar[numeroAdivinar[i]]++;
            }
        }

        int heridos = 0;
        for (int cifra = 0; cifra < cifrasUsuario.length; cifra++) {
            heridos += Math.min(cifrasUsuario[cifra], cifrasAdivinar[cifra]);
        }
        return heridos;
    }

    /**
     * Pinta el resultado de un intento
     * @param numUsuario
     * @param numeroAdivinar
     */
    public static void pintarIntento(int numUsuario, int[] numeroAdivinar) {
        int[] cifrasUsuario = convertirNumero(numUsuario);
        int muertos = contarMuertos(cifrasUsuario, numeroAdivinar);
        int heridos = contarHeridos(cifrasUsuario, numeroAdivinar);
        IO.println("Muertos: " + muertos + " | Heridos: " + heridos);
    }


    static void main() {

        int[] numeroAdivinar = new int[4];
        int numUsuario=0;
        int numIntentos=10;

        for(int i=0; i < numeroAdivinar.length; i++) {
            numeroAdivinar[i] = generarAleatorio(1,9);
        }
        pintarNumero(numeroAdivinar); //Esto luego se quita
        IO.println("ADIVINA EL NÚMERO DE 4 CIFRAS QUE ESTOY PENSANDO");

        //Mientras queden intentos.
        while (numIntentos > 0) {
            numUsuario = pedirNumero();
            if (iguales(numeroAdivinar, numUsuario)) {
                IO.println("HAS GANADO");
                break;
            }

            numIntentos--;

            //PINTA MUERTOS Y HERIDOS
            pintarIntento(numUsuario, numeroAdivinar);
            if (numIntentos > 0) {
                IO.println("Te quedan " + numIntentos + " intentos.");
            }
        }

        //Si te has quedado sin intentos, muestra el número que había que adivinar
        if (numIntentos == 0) {
            IO.println("HAS PERDIDO. El número era:");
            pintarNumero(numeroAdivinar);
        }
    }
}
