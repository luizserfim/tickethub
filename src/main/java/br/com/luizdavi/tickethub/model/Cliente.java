package br.com.luizdavi.tickethub.model;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cpf;
    private String nome;
    private String telefone;
    private String email;

    @OneToMany(mappedBy = "cliente")
    private List<Ingresso> ingressos = new ArrayList<>();

    public Cliente(){

    }

    public Cliente(String cpf, String nome, String telefone, String email){

        this.cpf = cpf;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;

    }
}
