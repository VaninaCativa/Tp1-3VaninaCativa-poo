package ar.centro8.banco;

public class CuentaConvertibilidad extends CuentaCorriente {
  private float tasaConversion = 1420;
  private double saldoDolar;
  private float montoDolar;
  public CuentaConvertibilidad(int numeroCuenta, double saldo, ClienteEmpresa clienteEmpresa,double montoDescubierto,double saldoDolar,float montoDolar) {
    super(numeroCuenta,saldo,clienteEmpresa,montoDescubierto);
    this.saldoDolar = saldoDolar;
    this.montoDolar =montoDolar;
    this. tasaConversion=tasaConversion;
    //super llama a los atributos de la clase padre evita reescribir los atributos
  }

  public void setCliente(ClienteEmpresa clienteEmpresa) {
    if (clienteEmpresa instanceof ClienteEmpresa) {
      super.setCliente(clienteEmpresa);
    } else {
      System.out.println("Error, solo los cliente empresa pueden acceder");
    }
  }

  //instanceof es una instancia permite comparar y verificar objetos del mismo tipo o no
  public void depositarDolar(float montoDolar) {
    this.saldoDolar += montoDolar;
  }
//this. se refiere al objeto que se crea

  public void extraerDolar(float montoDolar) {
    if (this.saldoDolar-montoDolar<0) {
      System.out.println("usted no puede retirar mas dolares no dispone de saldo");
    } else{
      saldoDolar -= montoDolar;
    }
      
  }

  public void getConvertirPesoAdolar(double montoPeso) {
    if (montoPeso<=saldo) {
     saldoDolar -= montoPeso / tasaConversion;
    setSaldo(getSaldo() - montoDolar / tasaConversion); 
    }else{
      System.out.println("su saldo en dolares con la extraccion es:");
    }
    

  }



  public void getConvertirDolaraPeso(double montoDolar) {
    if(montoDolar<=saldoDolar)
    saldoDolar -= montoDolar;
    setSaldo(getSaldo() + montoDolar * tasaConversion);
  }

  
}
