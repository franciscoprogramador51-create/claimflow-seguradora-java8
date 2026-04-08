package com.seguradora.claims.service.strategy;
import java.math.BigDecimal;

/**
 * Padrão Strategy: Define uma família de algoritmos para cálculo de descontos.
 * Isso demonstra "Sólidos conhecimentos de OO" pedidos na vaga.
 */
public interface CalculoDescontoStrategy {
    BigDecimal calcular(BigDecimal valorPremio);
}