package tema4.ejemplorecord;

public class Prueba {
    static void main() {

        LecturaSensor l1 = new LecturaSensor(25.89, "grados");
        LecturaSensor l2 = new LecturaSensor(25.89, "grados");
        LecturaSensor l3 = new LecturaSensor(25.89, "grados");

        IO.println(l1);
        IO.println(l2.valor());


    }
}
