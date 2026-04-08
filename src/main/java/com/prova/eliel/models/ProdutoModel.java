package com.prova.eliel.models;

import com.prova.eliel.models.enums.ProdutoEnum;
import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "tb_produtos")
public class ProdutoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String descricao;
    private Double preco;

    private ProdutoEnum produtoEnum;

    public ProdutoModel() {
    }

    public ProdutoModel(Long id, String nome, String descricao, Double preco, ProdutoEnum produtoEnum) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.produtoEnum = produtoEnum;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public ProdutoEnum getProdutoEnum() {
        return produtoEnum;
    }

    public void setProdutoEnum(ProdutoEnum produtoEnum) {
        this.produtoEnum = produtoEnum;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ProdutoModel that = (ProdutoModel) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
