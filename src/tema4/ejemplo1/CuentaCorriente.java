package tema4.ejemplo1;

import java.util.Objects;
import java.util.UUID;

public class CuentaCorriente {

    private String numero;
    private String titular;
    private double saldo;

    public CuentaCorriente(String titular, double saldo) {
        this.numero = UUID.randomUUID().toString();
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("CuentaCorriente{");
        sb.append("numero='").append(numero).append('\'');
        sb.append(", titular='").append(titular).append('\'');
        sb.append(", saldo=").append(saldo);
        sb.append('}');
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CuentaCorriente that = (CuentaCorriente) o;
        return Objects.equals(numero, that.numero);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numero);
    }


    // METODOS -------------------------------------------------

    /**
     * Incrementamos el saldo en la cantidad indicada
     * @param saldo
     * @throws IllegalArgumentException si el saldo es 0 o negativo
     */
    public void ingresar(double saldo) throws IllegalArgumentException {
        if (saldo > 0) {
            this.saldo += saldo;
        } else {
            throw new IllegalArgumentException("El saldo no puede ser negativo");
        }
    }

    /**
     * Retira una cantidad de la cuenta, siempre que haya saldo suficiente
     * @param cantidad
     * @throws IllegalArgumentException si no hay saldo suficiente
     */
    public void cargar(double cantidad) throws IllegalArgumentException{
        if (cantidad > 0) {
            if (this.saldo - cantidad >= 0) {
                this.saldo -= cantidad;
            } else {
                throw new IllegalArgumentException("No hay suficiente dinero en la cuenta");
            }
        }
    }

    /**
     * Quita dinero de esta cuenta y lo suma a la otra
     * @param destino
     * @param cantidad
     */
    public void transferir(CuentaCorriente destino, double cantidad) {
        try {
            this.cargar(cantidad);
            destino.ingresar(cantidad);
        } catch (Exception ex) {
            IO.println(ex.getMessage());
        }
    }

}
