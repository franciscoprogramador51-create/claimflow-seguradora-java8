package com.seguradora.claims.model;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Segurado {
    @Id
    private Long id;
    private String nome;

    // Getters e Setters (Padrão Java)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
}