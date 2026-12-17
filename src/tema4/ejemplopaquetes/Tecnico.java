package tema4.ejemplopaquetes;

import tema4.ejercicio1.Incidencia;

import java.util.ArrayList;
import java.util.Objects;

public class Tecnico {

    private String nombre;
    private String email;
    private String telefono;
    private ArrayList<Incidencia> incidencias = new ArrayList<>();

    public Tecnico(String nombre, String email, String telefono) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Tecnico{");
        sb.append("nombre='").append(nombre).append('\'');
        sb.append(", email='").append(email).append('\'');
        sb.append(", telefono='").append(telefono).append('\'');
        sb.append('}');
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Tecnico tecnico = (Tecnico) o;
        return Objects.equals(email, tecnico.email);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(email);
    }

    public void addIncidencia(Incidencia inc) {
        incidencias.add(inc);
    }
}
