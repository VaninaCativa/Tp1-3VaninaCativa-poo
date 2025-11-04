package ar.centro8.banco;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

public class CajaDeAhorro extends Cuenta {

    public String setCobrarInteres;

    public CajaDeAhorro(int numeroCuenta, double saldo, Cliente clienteAsociado) {
        super(numeroCuenta, saldo, clienteAsociado);

    }

    public double getCobrarInteres() {
       
     return (saldo*0.07*1);
}

}