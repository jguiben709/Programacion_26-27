package tema4.ejemplo3;

public class EspadaLaser {

    private String material;
    private String color;
    private int potencia;

    public EspadaLaser(String material, String color, int potencia) {
        this.material = material;
        this.color = color;
        this.potencia = potencia;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("EspadaLaser{");
        sb.append("material='").append(material).append('\'');
        sb.append(", color='").append(color).append('\'');
        sb.append(", potencia=").append(potencia);
        sb.append('}');
        return sb.toString();
    }
}
