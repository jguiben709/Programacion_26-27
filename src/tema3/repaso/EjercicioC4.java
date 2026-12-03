package tema3.repaso;

public class EjercicioC4 {

    static void main() {

        // "Ana García Pérez
        String cadena = "García Pérez, Ana";

        String[] trozos = cadena.split(" ");

        //Opcional - se puede hacer de otras formas
        /*
        for(int i=0; i < trozos.length; i++) {
            StringBuilder sb = new StringBuilder(trozos[i]);
            int start = sb.indexOf(",");
            if (start >= 0) {
                sb.replace(start, start+1, "");
                trozos[i] = sb.toString();
            }
        }
        */

        //Otra forma con <string>.replace(str, str2)
        for(int i=0; i < trozos.length; i++) {
            trozos[i] = trozos[i].replace(",", "");
        }

        StringBuilder sb2 = new StringBuilder();
        sb2.append(trozos[2]).append(" ").append(trozos[0]).append(" ").append(trozos[1]);



        IO.println(sb2);






    }
}
