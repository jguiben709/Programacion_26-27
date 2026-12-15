package tema4.ejemplo2;

public class Coche {

    private String marca;
    private String color;
    private int kilometros;

    public Coche(String marca, String color, int kilometros) {
        this.marca = marca;
        this.color = color;
        this.kilometros = kilometros;
    }

    public Coche(String marca, String color) {
        this.marca = marca;
        this.color = color;
        this.kilometros = 0;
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

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Coche{");
        sb.append("marca='").append(marca).append('\'');
        sb.append(", color='").append(color).append('\'');
        sb.append(", kilometros=").append(kilometros);
        sb.append('}');
        return sb.toString();
    }

    public void recorrer(int km) {
        kilometros += km;
    }

}
