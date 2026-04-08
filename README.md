# 🛡️ ClaimFlow - Sistema de Gestão de Sinistros (Insurtech)

Este projeto simula o "coração" de uma seguradora: o processamento de sinistros e cálculos de franquia. Desenvolvido para demonstrar competências avançadas em **Java 8**, **Spring Ecosystem** e **Design Patterns**.

## 🌐 Simulador Online (Frontend)
Para uma visualização rápida da lógica de negócio e do fluxo de estados, acesse:
👉 **(https://seguradora-java8-projeto.netlify.app/)]**

---

## 🏗️ Arquitetura e Padrões de Projeto (Backend)
O projeto foi estruturado utilizando padrões que garantem escalabilidade e facilidade de manutenção, requisitos essenciais no setor de seguros:

*   **Strategy Pattern:** Utilizado para o cálculo dinâmico de franquias. Novas regras (ex: Seguro Residencial) podem ser adicionadas criando apenas uma nova classe, sem alterar o código existente (**Princípio Aberto/Fechado**).
*   **Factory Pattern:** Centraliza a criação de instâncias de Sinistros (Auto/Vida), abstraindo a complexidade da instanciação para o restante do sistema.
*   **Spring Web Flow:** O fluxo de registro foi modelado como um arquivo de transição de estados (`xml`), garantindo que o usuário siga obrigatoriamente o processo: *Abertura -> Evidências -> Revisão*.
*   **Hibernate/JPA:** Implementação de relacionamentos `@OneToMany` (Apólice -> Segurados) e persistência de dados.

## 🛠️ Tecnologias Utilizadas
- **Linguagem:** Java 8 (Uso de Stream API e Lambdas para processamento de coleções).
- **Build & Dependency Manager:** Maven.
- **Framework:** Spring Framework (Context & Web Flow).
- **Testes:** 
  - **JUnit 4:** Testes unitários das regras de cálculo.
  - **Selenium Webdriver:** Estrutura para testes de interface E2E.

## 🧪 Como Executar os Testes
Para validar as regras de negócio via terminal, utilize:
```bash
mvn test