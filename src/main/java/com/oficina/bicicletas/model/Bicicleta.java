package com.oficina.bicicletas.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Bicicleta: pertence a um cliente e pode ter varias ordens de servico.
 */
@Entity
@Table(name = "bicicleta")
public class Bicicleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String marca;

    @Column(nullable = false)
    private String modelo;

    private String cor;

    private Integer aro;

    @Column(name = "numero_serie")
    private String numeroSerie;

    // LADO "N" do relacionamento 1 -> N com Cliente.
    // @ManyToOne cria a coluna "cliente_id" nesta tabela (a chave estrangeira).
    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    // RELACIONAMENTO 1 -> N: uma bicicleta tem varias ordens de servico (historico).
    @OneToMany(mappedBy = "bicicleta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrdemServico> ordensServico = new ArrayList<>();

    public Bicicleta() {
    }

    public Bicicleta(String marca, String modelo, String cor, Integer aro, String numeroSerie, Cliente cliente) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.aro = aro;
        this.numeroSerie = numeroSerie;
        this.cliente = cliente;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }

    public Integer getAro() { return aro; }
    public void setAro(Integer aro) { this.aro = aro; }

    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public List<OrdemServico> getOrdensServico() { return ordensServico; }
    public void setOrdensServico(List<OrdemServico> ordensServico) { this.ordensServico = ordensServico; }
}
