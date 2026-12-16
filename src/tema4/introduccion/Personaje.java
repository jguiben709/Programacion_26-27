package tema4.introduccion;

import java.util.Random;

public class Personaje {

    //ATRIBUTOS
    private String nombre;
    private String clase;
    private int vida;
    private int resistencia;
    private Armadura armadura;

    //-----------------------------------------------------------------------------

    //CONSTRUCTOR -> cómo crear un objeto nuevo de la clase Personaje
    Personaje(String unNombre, String unaClase, int unaVida, int unaResistencia, Armadura armadura) {
        this.nombre = unNombre;
        this.clase = unaClase;
        this.vida = unaVida;
        this.resistencia = unaResistencia;
        this.armadura = armadura;
    }

    Personaje(String unNombre, String unaClase, int unaVida, int unaResistencia) {
        this.nombre = unNombre;
        this.clase = unaClase;
        this.vida = unaVida;
        this.resistencia = unaResistencia;
        this.armadura = new Armadura("Roja vieja",0);
    }

    Personaje(String unNombre, String unaClase, int unaVida) {
        this.nombre = unNombre;
        this.clase = unaClase;
        this.vida = unaVida;
        this.resistencia = 10;
        this.armadura = new Armadura("Roja vieja",0);
    }

    //-----------------------------------------------------------------


    //GETTER Y SETTER

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getResistencia() {
        return resistencia;
    }

    public void setResistencia(int resistencia) {
        this.resistencia = resistencia;
    }

    public Armadura getArmadura() {
        return armadura;
    }

    public void setArmadura(Armadura armadura) {
        this.armadura = armadura;
    }

    //-------------------------------------------------------------------------------
    //MÉTODOS COMPORTAMIENTO
    public void recibirDanio(int puntosGolpe) {
        if (this.vida - puntosGolpe < 0) {
            this.vida = 0;
        } else {
            this.vida = this.vida - puntosGolpe;
        }
    }

    public void golpear(Personaje personaje) {
        Random r = new Random();
        personaje.recibirDanio(r.nextInt(1,20));
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Personaje[");
        sb.append("nombre='").append(nombre).append('\'');
        sb.append(", clase='").append(clase).append('\'');
        sb.append(", vida=").append(vida);
        sb.append(", resistencia=").append(resistencia);
        sb.append(", armadura=").append(armadura);
        sb.append(']');
        return sb.toString();
    }
}


