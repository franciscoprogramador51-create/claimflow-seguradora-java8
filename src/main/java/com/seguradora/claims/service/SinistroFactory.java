package com.seguradora.claims.service;

import com.seguradora.claims.model.Sinistro;
import com.seguradora.claims.model.SinistroAuto; // ADICIONADO
import com.seguradora.claims.model.SinistroVida; // ADICIONADO

/**
 * Padrão Factory: Centraliza a criação de diferentes tipos de Sinistro.
 * Isso atende ao requisito de "Padrões de Projeto" da vaga.
 */
public class SinistroFactory {
    public static Sinistro criarSinistro(String tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo não pode ser nulo");
        }
        
        if (tipo.equalsIgnoreCase("AUTO")) {
            return new SinistroAuto();
        } else if (tipo.equalsIgnoreCase("VIDA")) {
            return new SinistroVida();
        }
        
        throw new IllegalArgumentException("Tipo de sinistro desconhecido: " + tipo);
    }
}