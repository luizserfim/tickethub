package br.com.luizdavi.tickethub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;
import java.time.LocalTime;
import java.math.BigDecimal;

@Entity
public class Evento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String descricao;
    private LocalDate data;
    private LocalTime horario;
    private String local;
    private String cidade;
    private BigDecimal preco;
    private int capacidade;
    private int ingressosDisponiveis;

    public Evento(){

    }
    public Evento(String nome, String descricao, LocalDate data,
                  LocalTime horario, String local, String cidade,
                  BigDecimal preco, int capacidade){

        this.nome = nome;
        this.descricao = descricao;
        this.data = data;
        this.horario = horario;
        this.local = local;
        this.cidade = cidade;
        this.preco = preco;
        this.capacidade = capacidade;
        this.ingressosDisponiveis = capacidade;

    }

}
