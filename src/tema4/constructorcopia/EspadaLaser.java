package tema4.constructorcopia;

public class EspadaLaser {

    private String material;
    private String color;
    private int potencia;

    //CONSTRUCTORES
    public EspadaLaser(String material, String color, int potencia) {
        this.material = material;
        this.color = color;
        this.potencia = potencia;
    }

    //Constructor copia
    //Copiar los valores de los atributos de otro objeto en los atributos de este
    public EspadaLaser(EspadaLaser otraEspada) {
        this.material = otraEspada.material;
        this.color = otraEspada.color;
        this.potencia = otraEspada.potencia;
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

    /**
     * Devuelve el daño de la espada que equivale a su potencia
     * @return
     */
    public int sablear() {
        return this.potencia;
    }

    /**
     * Devuelve el daño de la espada que según el tipo de espadazo equivale a:
     * - 1 : potencia
     * - 2 : potencia * 2
     * - 3 : potencia * 3
     * - otro caso: 0
     * @param tipoEspadazo
     * @return
     */
    public int sablear(int tipoEspadazo) {
        switch (tipoEspadazo) {
            case 1 -> {
                return potencia;
            }
            case 2 -> {
                return potencia * 2;
            }
            case 3 -> {
                return potencia * 3;
            }
            default -> {
                return 0;
            }
        }
    }
}
