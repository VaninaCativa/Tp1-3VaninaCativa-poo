package ar.centro8.banco;

import lombok.ToString;

@ToString(callSuper = true)
/*
 * indica a lombok que debe incluir los campos de la llame al ToString
 * de la clase padre y permite la representacion en cadena, incluya tambien
 * los campos heredados
 */
public class ClienteIndividual extends Cliente {
  private String nombre;
  private String apellido;
  private String dni;

  public ClienteIndividual(int numeroCliente, String nombre, String apellido, String dni) {
    super(numeroCliente);
    // constructor de la clase padre
    this.nombre = nombre;
    this.apellido = apellido;
    this.dni = dni;

  }
}
