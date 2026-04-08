package com.seguradora.claims;

import com.seguradora.claims.model.Apolice;
import com.seguradora.claims.service.ApoliceService;
import com.seguradora.claims.service.CalculadoraDescontoService; // IMPORTANTE
import com.seguradora.claims.service.strategy.DescontoAutoStrategy; // IMPORTANTE
import com.seguradora.claims.service.strategy.DescontoVidaStrategy; // IMPORTANTE
import org.junit.Assert;
import org.junit.Test;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class ApoliceServiceTest {

    @Test
    public void deveFiltrarSomenteApolicesAtivasEComCoberturaEspecifica() {
        ApoliceService service = new ApoliceService();
        
        Apolice ativa = new Apolice("123", "João Silva", LocalDate.now().minusDays(1), LocalDate.now().plusDays(10), new BigDecimal("1000"));
        ativa.setCoberturas(Arrays.asList("Roubo", "Incêndio"));

        Apolice vencida = new Apolice("456", "Maria Souza", LocalDate.now().minusDays(20), LocalDate.now().minusDays(5), new BigDecimal("500"));
        vencida.setCoberturas(Arrays.asList("Roubo"));

        List<Apolice> listaOriginal = Arrays.asList(ativa, vencida);
        List<Apolice> resultado = service.filtrarApolicesComCobertura(listaOriginal, "Roubo");

        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("123", resultado.get(0).getNumero());
    }

    @Test
    public void deveCalcularDescontoCorretoUsandoStrategy() {
        CalculadoraDescontoService calculadora = new CalculadoraDescontoService();
        BigDecimal valorOriginal = new BigDecimal("1000.00");

        // Testando com estratégia de AUTO (10%)
        BigDecimal descontoAuto = calculadora.calcularDescontoFinal(valorOriginal, new DescontoAutoStrategy());
        
        // Testando com estratégia de VIDA (5%)
        BigDecimal descontoVida = calculadora.calcularDescontoFinal(valorOriginal, new DescontoVidaStrategy());

        // Compara os valores (O JUnit usa .equals para BigDecimal)
        Assert.assertTrue(new BigDecimal("100.00").compareTo(descontoAuto) == 0);
        Assert.assertTrue(new BigDecimal("50.00").compareTo(descontoVida) == 0);
    }
} // Fechando a classe