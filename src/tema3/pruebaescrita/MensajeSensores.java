package tema3.pruebaescrita;

public class MensajeSensores {

    /**
     * Devuelve el valor asociado a la clave, o null si el mensaje no la tiene
     * @param mensaje
     * @param clave
     * @return
     */
    public static String obtenerValor(String mensaje, String clave) {
        String resultado = null;
        int posicion=0;

        String[] trozos = mensaje.split(";");
        //Buscamos la clave en los trozos a partir del 1
        for(int i=1; i < trozos.length; i++) {
            //Buscar la clave con el igual en el trozo
            posicion = trozos[i].indexOf(clave + "=");
            //Encontramos la clave
            if (posicion >= 0) {
                //Le sumamos 2 o 7 para quedarnos con el valor, según la clave
                switch (clave) {
                    case "T", "H" -> resultado = trozos[i].substring(posicion + 2);
                    case "ALARMA" -> resultado = trozos[i].substring(posicion + 7);
                }
            }
        }

        return resultado;
    }

    /**
     * Un mensaje es válido si:
     * 1. Al partirlo por ; salen al menos 2 trozos (el identificador y algún dato).
     * 2. El primer trozo tiene 5 caracteres, empieza por "INV" y sus dos últimos caracteres son dígitos.
     * @param mensaje
     * @return
     */
    public static boolean mensajeValido(String mensaje) {
        boolean resultado = false;

        String[] trozos = mensaje.split(";");

        //Es válido si no es null, tiene dos trozos, y el primer trozo 5 carc, con INV
        if (mensaje != null) {
            if (trozos.length >= 2) {
                if (trozos[0].length() == 5) {
                    if ( (trozos[0].charAt(0) == 'I') &&
                            (trozos[0].charAt(1) == 'N') &&
                            (trozos[0].charAt(2) == 'V') &&
                            Character.isDigit(trozos[0].charAt(3)) &&
                            Character.isDigit(trozos[0].charAt(4)) ) {
                        return true;
                    }
                }
            }
        }

        return resultado;
    }


    /**
     * Devuelve la temperatura del mensaje como número
     * @param mensaje
     * @return
     * IllegalArgumentException con un mensaje claro si el mensaje no es válido o
     * si no tiene la clave T o si su valor no es un número
     */
    public static double temperatura(String mensaje) throws IllegalArgumentException{

        String temperaturaStr = null;
        double temperatura = 0.0;

        //Comprobamos que el mensaje es válido
        if (!mensajeValido(mensaje))
            throw new IllegalArgumentException("Mensaje no válido");

        temperaturaStr = obtenerValor(mensaje, "T");
        //Comprobamos si no tiene la clave
        if (temperaturaStr == null) {
            throw new IllegalArgumentException("Mensaje sin clave T");
        }

        //Probamos a convertir el valor de la clave T, a double
        try {
            temperatura = Double.parseDouble(temperaturaStr);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Mensaje con valor de T no numérico");
        }

        //Si ha ido bien devuelve la temperatura
        return temperatura;
    }

    /**
     * Construye el mensaje a partir de sus datos. El número de invernadero se escribe
     * siempre con dos cifras: usa String.format("INV%02d", invernadero)
     * Si el invernadero no está entre 0 y 99, lanza una IllegalArgumentException
     * @param invernadero
     * @param temperatura
     * @param humedad
     * @param alarma
     * @return
     */
    public static String crearMensaje(int invernadero, double temperatura, int humedad,     boolean alarma) throws IllegalArgumentException {
        StringBuilder mensaje = new StringBuilder();

        if (invernadero < 0 || invernadero > 99)
            throw new IllegalArgumentException("Valor incorrecto de invernadero");

        mensaje.append(String.format("INV%02d", invernadero));
        mensaje.append(";T=");
        mensaje.append(temperatura);
        mensaje.append(";H=");
        mensaje.append(humedad);
        if (alarma) {
            mensaje.append(";ALARMA=SI");
        } else {
            mensaje.append(";ALARMA=NO");
        }

        return mensaje.toString();
    }


    static void main() {

        String[] mensajes = {
                "INV03;T=24.5;H=67;ALARMA=NO",
                "INV07;T=31.2;H=40;ALARMA=SI",
                "INV3;T=22.0;H=70",
                "INV12;H=55;ALARMA=NO",
                "INVAB;T=20.1",
                "INV05",
                "INV10;T=28.9;H=62;ALARMA=SI"
        };

        /*
        IO.println(obtenerValor("INV03;T=24.5;H=67;ALARMA=NO", "H"));
        IO.println(obtenerValor("INV03;T=24.5;H=67;ALARMA=NO", "ALARMA"));
        IO.println(obtenerValor("INV03;T=24.5;H=67;ALARMA=NO", "CO2"));
        IO.println(obtenerValor("INV03;TEMP=20;T=19.5", "T"));
        IO.println(mensajeValido("INV03;T=24.5;H=67;ALARMA=NO"));
        IO.println(mensajeValido("INV3;T=24.5"));
        IO.println(mensajeValido("INVAB;T=24.5"));
        IO.println(mensajeValido("INV03"));

        try {
            IO.println(temperatura("INV03;T=24.5;H=67;ALARMA=NO"));
        } catch (IllegalArgumentException e) {
            IO.println(e.getMessage());
        }

        try {
            IO.println(temperatura("INV12;H=55"));
        } catch (IllegalArgumentException e) {
            IO.println(e.getMessage());
        }

        try {
            IO.println(temperatura("INV03;T=abc"));
        } catch (IllegalArgumentException e) {
            IO.println(e.getMessage());
        }

        IO.println(crearMensaje(3, 24.5, 67, false));
        IO.println(crearMensaje(150, 20.0, 50, false));
        */

        for(int i=0; i < mensajes.length; i++) {
            if (!mensajeValido(mensajes[i])) {
                IO.println("  - Descartado: " + mensajes[i]);
            } else {
                String[] trozos = mensajes[i].split(";");
                IO.print(trozos[0] + "  ");
                if ( obtenerValor(mensajes[i], "T") == null) {
                    IO.print("(Sin temperatura)  ");
                } else {
                    IO.print("T = ");
                    IO.print(obtenerValor(mensajes[i], "T"));
                    IO.print(" ªC  ");
                }
                if (obtenerValor(mensajes[i], "H") == null) {
                    IO.print("(Sin humedad)  ");
                } else {
                    IO.print("H = ");
                    IO.print(obtenerValor(mensajes[i], "H"));
                    IO.print(" %  ");
                }

                if (Boolean.parseBoolean(obtenerValor(mensajes[i], "ALARMA"))) {
                    IO.print("  !ALARMA¡");
                }
                IO.println();
            }
        }



    }

}
