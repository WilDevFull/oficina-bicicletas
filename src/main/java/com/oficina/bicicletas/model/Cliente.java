package com.oficina.bicicletas.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Cliente: o dono das bicicletas.
 * @Entity diz ao JPA que esta classe vira uma tabela no banco.
 */
@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true, length = 11)
    private String cpf;

    private String telefone;

    private String email;

    // RELACIONAMENTO 1 -> N: um cliente possui varias bicicletas.
    // "mappedBy = cliente" indica que a coluna de ligacao fica na tabela Bicicleta.
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Bicicleta> bicicletas = new ArrayList<>();

    public Cliente() {
    }

    public Cliente(String nome, String cpf, String telefone, String email) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public List<Bicicleta> getBicicletas() { return bicicletas; }
    public void setBicicletas(List<Bicicleta> bicicletas) { this.bicicletas = bicicletas; }
}
