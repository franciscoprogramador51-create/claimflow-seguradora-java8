package com.seguradora.claims.service;

import com.seguradora.claims.service.strategy.CalculoDescontoStrategy;
import java.math.BigDecimal;

public class CalculadoraDescontoService {
    
    // Aqui está o segredo do Design Pattern: 
    // O método recebe a INTERFACE, não a classe concreta.
    public BigDecimal calcularDescontoFinal(BigDecimal valor, CalculoDescontoStrategy strategy) {
        return strategy.calcular(valor);
    }
}