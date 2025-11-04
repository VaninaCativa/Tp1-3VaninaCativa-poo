package ar.centro8.test;

import java.time.LocalDate;

import ar.centro8.banco.CajaDeAhorro;
import ar.centro8.banco.Cheque;
import ar.centro8.banco.ClienteEmpresa;
import ar.centro8.banco.ClienteIndividual;
import ar.centro8.banco.CuentaConvertibilidad;
import ar.centro8.banco.CuentaCorriente;

public class TestSistemaBancario {
    public static void main(String[] args) {
        System.out.println("Test sistema bancario");

        System.out.println("Cliente Individual");

        ClienteIndividual clienteIndividual1 = new ClienteIndividual(1, "Tilo", "Wolf", "2300000");
        System.out.println(clienteIndividual1);
        System.out.println("***********");

        System.out.println("****cliente empresa****");

        ClienteEmpresa clienteEmpresa1 = new ClienteEmpresa(5, "Lacrimosa", "309999955");
        System.out.println(clienteEmpresa1);

        CajaDeAhorro cajaDeAhorro1 = new CajaDeAhorro(9, 70000, clienteEmpresa1);
        System.out.println(cajaDeAhorro1);

        cajaDeAhorro1.depositarEfectivo(10000);
        System.out.println(cajaDeAhorro1.getSaldo());

        cajaDeAhorro1.extraerEfectivo(1000);
        System.out.println(cajaDeAhorro1.getSaldo());

        cajaDeAhorro1.getCobrarInteres();
        System.out.println(" usted cobrarara con interes ganados" + cajaDeAhorro1.getCobrarInteres());
        System.out.println("***********");

        System.out.println("****cuenta corriente***");
        CuentaCorriente cuentaCorriente1 = new CuentaCorriente(1, 1000, clienteEmpresa1, 40000);
        System.out.println(cuentaCorriente1);

        cuentaCorriente1.depositarEfectivo(10000);
        System.out.println(cuentaCorriente1.getSaldo());

        cuentaCorriente1.extraerEfectivo(10000);
        System.out.println("su saldo con la extraccion es " + cuentaCorriente1.getSaldo());

        Cheque cheque1 = new Cheque("Banco santander",LocalDate.now(), 100000);
        //localDate. now () es un objeto que agrega la fecha de hora
        cuentaCorriente1.depositarCheque(cheque1);

        System.out.println("su saldo con el cheque depositado es " + cuentaCorriente1.getSaldo());
        System.out.println("***********");

        System.out.println("** Cuenta convertibilidad **");
        CuentaConvertibilidad cuentaConvertibilidad1 = new CuentaConvertibilidad(100, 100000, clienteEmpresa1, 0, 100,
                500);
        System.out.println(cuentaConvertibilidad1);

        cuentaConvertibilidad1.depositarDolar(1000);
        System.out.println("usted deposito " + cuentaConvertibilidad1.getSaldo());

        cuentaConvertibilidad1.getConvertirDolaraPeso(1000);
        System.out.println("sus dolares equivalen a " + cuentaConvertibilidad1.getSaldo());

        cuentaConvertibilidad1.extraerDolar(5000);
        System.out.println(cuentaConvertibilidad1.getSaldo());
    }

}
