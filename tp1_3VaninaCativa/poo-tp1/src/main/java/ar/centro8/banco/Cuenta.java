package ar.centro8.banco;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
// genera el constructor completo
@ToString
public abstract class Cuenta {
    private int numeroCuenta;
    public double saldo;
    private Cliente cliente;

    public Cuenta(int  numero, Cliente cliente, float saldo) {

    }

    public void depositarEfectivo(double monto) {
        this.saldo += monto;
    }

    public void extraerEfectivo(float monto) {
        if (this.saldo - monto < 0)
            System.out.println("No puede extraer esa cantidad de plata usted no dispone de saldo");
        else
            this.saldo -= monto;
    }

}
