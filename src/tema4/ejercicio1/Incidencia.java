package tema4.ejercicio1;

import java.util.Objects;

public class Incidencia {
    private static int contadorIncidencias = 0;
    private static int incidenciasAbiertas = 0;

    private static final Prioridad PRIORIDAD_POR_DEFECTO = Prioridad.MEDIA;

    private int id;
    private String descripcion;
    private Prioridad prioridad;
    private boolean abierta;

    public Incidencia(String descripcion) {
        //Incrementar el contador de incidencias
        Incidencia.contadorIncidencias++;

        this.id = Incidencia.contadorIncidencias;
        this.descripcion = descripcion;
        this.prioridad = PRIORIDAD_POR_DEFECTO;
        this.abierta = true;

        //Incrementar el contador de incidencias abiertas
        Incidencia.incidenciasAbiertas++;
    }
    public Incidencia(String descripcion, Prioridad prioridad) {
        //Incrementar el contador de incidencias
        Incidencia.contadorIncidencias++;

        this.id = Incidencia.contadorIncidencias;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.abierta = true;

        //Incrementar el contador de incidencias abiertas
        Incidencia.incidenciasAbiertas++;
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public boolean isAbierta() {
        return abierta;
    }

    public static int getIncidenciasAbiertas() {
        return incidenciasAbiertas;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPrioridad(Prioridad prioridad) {
        this.prioridad = prioridad;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Incidencia{");
        sb.append("id=").append(id);
        sb.append(", descripcion='").append(descripcion).append('\'');
        sb.append(", prioridad=").append(prioridad);
        sb.append(", abierta=").append(abierta);
        sb.append('}');
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Incidencia that = (Incidencia) o;
        return abierta == that.abierta && Objects.equals(descripcion, that.descripcion) && prioridad == that.prioridad;
    }

    @Override
    public int hashCode() {
        return Objects.hash(descripcion, prioridad, abierta);
    }

    public void cerrar() {
        if (this.abierta) {
            this.abierta = false;
            Incidencia.incidenciasAbiertas--;
        }
    }
}
