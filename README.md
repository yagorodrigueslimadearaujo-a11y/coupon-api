# Coupon API

API para gerenciamento de cupons desenvolvida como desafio técnico utilizando Spring Boot.

O foco da implementação foi atender rigorosamente o contrato da API, aplicar corretamente as regras de negócio e garantir qualidade através de testes automatizados.

---

## Tecnologias
- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- H2 Database
- JUnit 5
- Mockito
- Swagger (SpringDoc OpenAPI)

---

## Como rodar o projeto

### Utilizando Maven Wrapper

No Windows (PowerShell):
```powershell
.\mvnw spring-boot:run
Linux / Mac:

bash
Copiar código
./mvnw spring-boot:run
A aplicação estará disponível em:

arduino
Copiar código
http://localhost:8080
Documentação da API (Swagger)
O projeto possui dependência do SpringDoc OpenAPI para geração automática da documentação.

⚠️ Observação importante
Durante a implementação, foi identificado um erro ao acessar o endpoint /v3/api-docs, retornando status 500, causado pela interação entre o SpringDoc e a modelagem da entidade de domínio anotada com @Entity.

Como o Swagger não é um requisito eliminatório do desafio e considerando o prazo de entrega, foi priorizada a estabilidade da aplicação, testes e cumprimento das regras de negócio.

Com mais tempo, a solução adotada seria:

Separar completamente entidades JPA de objetos de domínio

Utilizar DTOs dedicados para exposição na documentação

Ajustar a configuração do SpringDoc para evitar o scan de classes de domínio

Banco de Dados
Banco em memória H2

Console disponível em:

bash
Copiar código
http://localhost:8080/h2-console
Regras de Negócio Implementadas
Código do cupom possui exatamente 6 caracteres alfanuméricos

Caracteres especiais são removidos antes de persistir e retornar a resposta

Valor mínimo de desconto: 0.5

Não é permitido criar cupom com data de expiração no passado

Cupom pode ser criado como publicado

Exclusão lógica (soft delete), preservando histórico

Não é permitido deletar um cupom já deletado

Testes
Testes de domínio cobrindo regras de negócio

Testes de service/use case

Teste de integração passando pela API com contexto real do Spring

Banco H2 utilizado nos testes

Execução dos testes:

bash
Copiar código
.\mvnw clean test
Decisões Técnicas
Arquitetura em camadas inspirada em Clean Architecture

Regras de negócio encapsuladas no domínio

Services responsáveis apenas por orquestração

Persistência isolada na camada de infraestrutura

Soft delete para evitar perda de dados

Testes priorizados em vez de complexidade desnecessária

O que faria diferente com mais tempo
Docker e Docker Compose
Criaria um Dockerfile para empacotar a aplicação

Utilizaria Docker Compose para orquestrar:

aplicação

banco de dados (ex: PostgreSQL)

Facilitaria execução do projeto sem dependências locais

Testes
Aumentaria a cobertura de testes

Criaria mais cenários de erro e borda

Mediria cobertura com JaCoCo

Documentação e Observabilidade
Ajustaria a configuração do Swagger para geração completa da documentação

Adicionaria logs estruturados

Implementaria métricas e health checks com Spring Actuator

Considerações Finais
O projeto prioriza:

Cumprimento do contrato da API

Código limpo e organizado

Testes automatizados

Clareza nas decisões técnicas

A escolha de não adicionar complexidade extra foi intencional, visando entregar uma solução estável, testada e alinhada ao escopo proposto.