package com.seguradora.claims.service.strategy;

import java.math.BigDecimal;

/**
 * Implementação do padrão Strategy para seguros de Automóvel.
 * Aplica 10% de desconto no valor do prêmio.
 */
public class DescontoAutoStrategy implements CalculoDescontoStrategy {

    @Override
    public BigDecimal calcular(BigDecimal valorPremio) {
        if (valorPremio == null) {
            return BigDecimal.ZERO;
        }
        // Aplica 10% (0.10) de desconto
        return valorPremio.multiply(new BigDecimal("0.10"));
    }
}