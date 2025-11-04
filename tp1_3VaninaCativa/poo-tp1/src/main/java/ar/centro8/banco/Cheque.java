package ar.centro8.banco;


import java.time.LocalDate;

import lombok.Data;


@Data
public class Cheque {
    private String bancoEmisor;
    private LocalDate fecha;
    private double montoCheque;
    public Cheque(String bancoEmisor,LocalDate fecha, double montoCheque) {
        this.bancoEmisor = bancoEmisor;
        this.fecha = fecha;
        this.montoCheque = montoCheque;
    }
   
}
