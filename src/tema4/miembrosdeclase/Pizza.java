package tema4.miembrosdeclase;

public class Pizza {
    private static int contadorPizzas = 0; //Atributo de clase -> común a todos los objetos
    public static final int IVA = 21; //Constante de clase -> común y no cambia

    private final String numPizza; //Una vez asignada no puede cambiar
    private String nombre;
    private SizePizza tamano;
    private double precio;

    public Pizza(String nombre, SizePizza tamano, double precio) {
        this.nombre = nombre;
        this.tamano = tamano;
        this.precio = precio;
        Pizza.contadorPizzas++; //Cada vez que se crea una Pizza se incrementa
        this.numPizza = "PZ-" + Pizza.contadorPizzas; //Generamos un código para cada pizza
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public SizePizza getTamano() {
        return tamano;
    }

    public void setTamano(SizePizza tamano) {
        this.tamano = tamano;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public static int getContadorPizzas() {
        return Pizza.contadorPizzas;
    }

    public String getNumPizza() {
        return numPizza;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Pizza{");
        sb.append("numPizza='").append(numPizza).append('\'');
        sb.append(", nombre='").append(nombre).append('\'');
        sb.append(", tamano=").append(tamano);
        sb.append(", precio=").append(precio);
        sb.append('}');
        return sb.toString();
    }
}
