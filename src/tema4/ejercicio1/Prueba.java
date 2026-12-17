package tema4.ejercicio1;

public class Prueba {

    static void main() {

        Incidencia inc1 = new Incidencia("No funciona aire acondicionado aula 1");
        Incidencia inc2 = new Incidencia("El ordenador del alcalde no arranca");
        Incidencia inc3 = new Incidencia("Hay porno en el pc del conserje");
        Incidencia inc4 = new Incidencia("Virus en el PC del concejal de deportes");
        Incidencia inc5 = new Incidencia("Se ha roto la SAI de urbanismo");
        Incidencia inc6 = new Incidencia("No funciona el baño de la guardería", Prioridad.ALTA);

        inc2.cerrar();
        inc4.cerrar();
        inc5.cerrar();

        IO.println(inc1);
        IO.println(inc2);
        IO.println(inc3);
        IO.println(inc4);
        IO.println(inc5);
        IO.println(inc6);

        IO.println("Incidencias pendientes: " + Incidencia.getIncidenciasAbiertas());





    }
}
