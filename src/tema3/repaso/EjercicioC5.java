package tema3.repaso;

public class EjercicioC5 {
    static void main() {

        //Genera una cadena con los números del 1 al 1000 separados por comas, usando      StringBuilder

        StringBuilder sb = new StringBuilder();
        for(int i=1; i <= 1000; i++) {
            sb.append(String.valueOf(i)).append(", ");
        }

        IO.println(sb);

    }
}
