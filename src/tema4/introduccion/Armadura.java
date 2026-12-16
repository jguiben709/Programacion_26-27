package tema4.introduccion;

public class Armadura {

    private String nombre;
    private int defensa;

    Armadura(String nombre, int defensa) {
        this.nombre = nombre;
        this.defensa = defensa;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDefensa() {
        return defensa;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Armadura{");
        sb.append("nombre='").append(nombre).append('\'');
        sb.append(", defensa=").append(defensa);
        sb.append('}');
        return sb.toString();
    }
}
