package tema3.cadenas;

public class Ejercicio2 {

    /**
     * Comprueba que email y password son válidos
     * @param em
     * @param pa
     * @return
     */
    static boolean sonValidos(String em, String pa) {
        boolean valido = true;

        //EMAIL -------------------------------------------
        //@
        if (!em.contains("@")) {
            IO.println("Email no válido (@)");
            valido = false;
        }
        //Dominios
        if (!em.contains(".com") && !em.contains(".es")) {
            IO.println("Email con dominio no válido");
            valido = false;
        }

        //PASSWORD ----------------------------------------
        //Longitud
        if (pa.length() <= 10) {
            IO.println("Password demasiado corto");
            valido = false;
        }
        //Mayúsuculas
        int contador=0;
        for(int i=0; i < pa.length(); i++) {
            if (Character.isUpperCase(pa.charAt(i))) {
                contador++;
            }
        }
        if (contador < 3) {
            IO.println("No hay suficientes mayúsculas en la contraseña");
            valido = false;
        }
        //Símbolos
        if (!pa.contains("#") && !pa.contains("?") && !pa.contains("@") &&
                !pa.contains("$") && !pa.contains("%") && !pa.contains("&") ) {
            IO.println("Password no contiene ningún símbolo (#, ?, @, $, %, &)");
            valido = false;
        }

        return valido;
    }

    static void sonValidosExc(String em, String pa) throws Exception {
        //EMAIL -------------------------------------------
        //@
        if (!em.contains("@")) {
            throw new Exception("No contiene @");
        }
        //Dominios
        if (!em.contains(".com") && !em.contains(".es")) {
            throw new Exception("Email con dominio no válido");
        }

        //PASSWORD ----------------------------------------
        //Longitud
        if (pa.length() <= 10) {
            throw new Exception("Password demasiado corto");
        }
        //Mayúsuculas
        int contador=0;
        for(int i=0; i < pa.length(); i++) {
            if (Character.isUpperCase(pa.charAt(i))) {
                contador++;
            }
        }
        if (contador < 3) {
            throw new Exception("No hay suficientes mayúsculas en la contraseña");
        }
        //Símbolos
        if (!pa.contains("#") && !pa.contains("?") && !pa.contains("@") &&
                !pa.contains("$") && !pa.contains("%") && !pa.contains("&") ) {
            throw new Exception("Password no contiene ningún símbolo (#, ?, @, $, %, &)");
        }
    }

    static void main() {
        /*
        Haz un metodo 'boolean sonValidos(String em, String pa)'
        que compruebe que:
            - El email contiene la @
            - El email contiene .com o .es
            - El password tiene que tener una longitud de más de 10 caracteres
            - El password debe tener al menos 3 mayúsculas
            - El password debe tener al menos un símbolo de estos (#, ?, @, $, %, &)

            Si no cumple alguna que pinte el mensaje: email o password no válido
        */

        String email = "javierprofegmail.co";
        String password = "JRp1234";

        if (sonValidos(email, password)) {
            IO.println("Credenciales válidas");
        } else {
            IO.println("Credenciales no válidas");
        }

        try {
            sonValidosExc(email, password);
        } catch (Exception ex) {
            IO.println(ex.getMessage());
        }


    }
}
