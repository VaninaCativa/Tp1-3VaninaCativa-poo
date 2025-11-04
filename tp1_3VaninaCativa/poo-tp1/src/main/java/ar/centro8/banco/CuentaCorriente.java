package ar.centro8.banco;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
@Setter
@Getter
@ToString
public class CuentaCorriente extends Cuenta {
 private double montoDescubierto=40000;
        
    public CuentaCorriente(int numeroCuenta, double saldo,Cliente clienteEmpresa,double montoDescubierto) {
            super(numeroCuenta, saldo, clienteEmpresa);
            this.montoDescubierto = montoDescubierto;
        }
    public void extraerEfectivo(float monto){
        if(this.saldo-monto < 0) System.out.println("usted posee un giro en descubierto de :"+"$"+montoDescubierto);
        else this.saldo -= montoDescubierto;
    }
   
    public void depositarCheque(Cheque cheque){
        setSaldo(getSaldo()+cheque.getMontoCheque());
        System.out.println("saldo con el cheque depositado es :" + saldo);
    }
    

}
