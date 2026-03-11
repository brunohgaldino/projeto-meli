# Guia de Testes (Essencial)

Pré-requisitos:
- Java 21+
- Maven

Iniciar aplicação:

```powershell
mvn spring-boot:run
```

Testes essenciais (manual)
- Health: GET /api/v1/products/ → 200 JSON {message, version, status}
- Comparação válida: GET /api/v1/products/compare?id1=1&id2=2 → 200 com product1, product2 e comparação
- Produto inexistente: GET /api/v1/products/compare?id1=1&id2=999 → 404
- IDs inválidos (negativo/igual) → 400
- Rate limit: >100 requests/min → 429

Executar testes automatizados:

```powershell
mvn test
```

H2 console:
`http://localhost:8080/h2-console` (JDBC `jdbc:h2:mem:testdb`, user `sa`)

Observação: para inspeção dos logs e comportamento do DataLoader, ver `DataLoaderConfig`.
