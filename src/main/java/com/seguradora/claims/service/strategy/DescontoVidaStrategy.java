package com.seguradora.claims.service.strategy;
import java.math.BigDecimal;

public class DescontoVidaStrategy implements CalculoDescontoStrategy {
    @Override
    public BigDecimal calcular(BigDecimal valorPremio) {
        return valorPremio.multiply(new BigDecimal("0.05")); // 5% de desconto
    }
}