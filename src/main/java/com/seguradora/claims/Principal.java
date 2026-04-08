package com.seguradora.claims;

import com.seguradora.claims.service.CalculadoraDescontoService;
import com.seguradora.claims.service.strategy.DescontoAutoStrategy;
import com.seguradora.claims.service.strategy.DescontoVidaStrategy;
import java.math.BigDecimal;

public class Principal {
    public static void main(String[] args) {
        System.out.println("=======================================");
        System.out.println("   SISTEMA DE SEGUROS - CLAIMFLOW      ");
        System.out.println("=======================================");
        
        CalculadoraDescontoService calculadora = new CalculadoraDescontoService();
        BigDecimal valorPremio = new BigDecimal("1000.00");
        
        // Testando a regra de Seguro AUTO (10% de desconto)
        BigDecimal descontoAuto = calculadora.calcularDescontoFinal(valorPremio, new DescontoAutoStrategy());
        
        // Testando a regra de Seguro VIDA (5% de desconto)
        BigDecimal descontoVida = calculadora.calcularDescontoFinal(valorPremio, new DescontoVidaStrategy());
        
        System.out.println("VALOR BASE DO SEGURO: R$ " + valorPremio);
        System.out.println("---------------------------------------");
        System.out.println("DESCONTO SEGURO AUTO (10%): R$ " + descontoAuto);
        System.out.println("DESCONTO SEGURO VIDA (5%):  R$ " + descontoVida);
        System.out.println("---------------------------------------");
        System.out.println("SISTEMA PRONTO PARA PRODUCAO");
        System.out.println("=======================================");
    }
}