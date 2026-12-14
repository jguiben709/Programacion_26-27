package tema4.ejemplo1;

import java.util.Random;

public class Personaje {

    //ATRIBUTOS
    private String nombre;
    private String clase;
    private int vida;
    private int resistencia;

    //CONSTRUCTOR -> cómo crear un objeto nuevo de la clase Personaje
    Personaje(String unNombre, String unaClase, int unaVida, int unaResistencia) {
        this.nombre = unNombre;
        this.clase = unaClase;
        this.vida = unaVida;
        this.resistencia = unaResistencia;
    }

    Personaje(String unNombre, String unaClase, int unaVida) {
        this.nombre = unNombre;
        this.clase = unaClase;
        this.vida = unaVida;
        this.resistencia = 10;
    }

    //GETTER Y SETTER
    public String getNombre() {
        return nombre;
    }

    public String getClase() {
        return clase;
    }

    public int getVida() {
        return vida;
    }

    public int getResistencia() {
        return resistencia;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public void setResistencia(int resistencia) {
        this.resistencia = resistencia;
    }

    //MÉTODOS COMPORTAMIENTO
    public void recibirDanio(int puntosGolpe) {
        this.vida = this.vida - puntosGolpe;
    }

    public void golpear(Personaje personaje) {
        Random r = new Random();
        personaje.recibirDanio(r.nextInt(1,20));
    }


}
