package br.com.luizdavi.tickethub.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Ingresso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codigo;
    private BigDecimal valorPago;
    private LocalDateTime dataCompra;

    @ManyToOne
    private Cliente cliente;

    @ManyToOne
    private Evento evento;

    public Ingresso(){

    }

    public Ingresso(String codigo, BigDecimal valorPago,
                    LocalDateTime dataCompra,
                    Cliente cliente, Evento evento){

        this.codigo = codigo;
        this.valorPago = valorPago;
        this.dataCompra = dataCompra;
        this.cliente = cliente;
        this.evento = evento;

    }
}
