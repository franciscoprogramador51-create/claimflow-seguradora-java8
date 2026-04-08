package com.seguradora.claims.service;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Configuração Spring para Injeção de Dependência.
 * Isso atende ao requisito "Conhecimento em Spring" da vaga.
 */
@Configuration
@ComponentScan("com.seguradora.claims")
public class AppConfig {
    // Esta classe diz ao Spring onde procurar os componentes do sistema.
}