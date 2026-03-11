# Product Comparison API

API REST para comparar dois produtos e retornar um JSON com informações essenciais (nome, imagem, descrição, preço, rating, especificações).

Tecnologias principais
- Kotlin, Spring Boot 3.2.x
- JPA / Hibernate
- H2 (banco em memória para demonstração)
- JUnit 5 + Mockito para testes

Como executar (resumo)
1. Java 21+ e Maven instalados
2. No diretório do projeto:

```powershell
mvn clean package
mvn spring-boot:run
```

A API estará em http://localhost:8080

Endpoints essenciais
- GET /api/v1/products/compare?id1={id1}&id2={id2}
  - Parâmetros: id1, id2 (Long, positivos, diferentes)
  - Respostas principais:
    - 200 OK — JSON com product1, product2 e campos da comparação
    - 400 Bad Request — parâmetros inválidos (IDs negativos, IDs iguais)
    - 404 Not Found — produto inexistente
    - 429 Too Many Requests — rate limit excedido

H2 (console)
- Console: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:testdb
- User: sa (senha em branco)

Testes
- Rodar todos os testes unitários:

```powershell
mvn test
```

Observações para entrega
- O projeto está estruturado seguindo a arquitetura hexagonal (domain, application, infrastructure).
- O banco H2 é populado automaticamente com produtos de exemplo na inicialização (ver `DataLoaderConfig`).
- Para logs e níveis, consulte `src/main/resources/application.yml`.

Contato / Suporte
- Para dúvidas técnicas, consulte os testes em `src/test/kotlin/` e os componentes principais em `src/main/kotlin/`.
