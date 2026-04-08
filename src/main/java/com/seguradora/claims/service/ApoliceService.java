package com.seguradora.claims.service;

import com.seguradora.claims.model.Apolice;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Collections;

/**
 * Serviço responsável pelas regras de negócio de Apólices.
 * Demonstra domínio de Java 8 (Stream API e Optional).
 */
public class ApoliceService {

    /**
     * Filtra apólices ativas que possuem uma cobertura específica.
     * Uso de Lambdas e Method Reference conforme pedido na vaga.
     */
    public List<Apolice> filtrarApolicesComCobertura(List<Apolice> lista, String cobertura) {
        if (lista == null || cobertura == null) {
            return Collections.emptyList();
        }

        return lista.stream()
            .filter(Apolice::estaAtiva) // Verifica se a vigência está OK
            .filter(a -> a.getCoberturas() != null && a.getCoberturas().contains(cobertura))
            .collect(Collectors.toList());
    }
}