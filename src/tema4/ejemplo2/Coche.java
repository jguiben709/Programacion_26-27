package tema4.ejemplo2;

public class Coche {

    private String marca;
    private String color;
    private int kilometros;
    private boolean reparando;

    public Coche(String marca, String color, int kilometros) {
        this.marca = marca;
        this.color = color;
        this.kilometros = kilometros;
        this.reparando = false;
    }

    public Coche(String marca, String color) {
        this.marca = marca;
        this.color = color;
        this.kilometros = 0;
        this.reparando = false;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getKilometros() {
        return kilometros;
    }

    public void setKilometros(int kilometros) {
        this.kilometros = kilometros;
    }

    public boolean isReparando() {
        return reparando;
    }

    public void setReparando(boolean reparando) {
        this.reparando = reparando;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Coche{");
        sb.append("marca='").append(marca).append('\'');
        sb.append(", color='").append(color).append('\'');
        sb.append(", kilometros=").append(kilometros);
        sb.append(", reparando=").append(reparando);
        sb.append('}');
        return sb.toString();
    }

    /**
     * Incrementa los kilómetros recorridos
     * @param km
     * @throws IllegalArgumentException cuando el kilometraje es cero o negativo
     */
    public void recorrer(int km) throws IllegalArgumentException{
        if (km > 0) {
            kilometros += km;
        } else {
          throw new IllegalArgumentException("El valor del kilometraje debe ser mayor que cero");
        }
    }

}
