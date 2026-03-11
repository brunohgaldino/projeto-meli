# 🎬 Quick Reference - Guia Rápido

## ⚡ Em 30 Segundos

```
1. cd para o diretório do projeto
2. mvn spring-boot:run
3. Abra navegador: http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=2
4. Pronto! Você verá a comparação em JSON
```

---

# Quick Start

1. Instale Java 21+ e Maven
2. No diretório do projeto:

```powershell
mvn clean package
mvn spring-boot:run
```

3. Teste o endpoint de comparação:

```
GET http://localhost:8080/api/v1/products/compare?id1=1&id2=2
```

4. H2 console:

```
http://localhost:8080/h2-console
JDBC: jdbc:h2:mem:testdb
User: sa
```

Testes:

```powershell
mvn test
```

Observação: parâmetros do endpoint devem ser positivos e diferentes (IDs).

---

## 📞 Principais Arquivos

### Para Começar
- **START.md** - Leia primeiro (2 min)

### Para Entender
- **EXEMPLOS.md** - Veja exemplos (15 min)

### Para Aprender
- **ARQUITETURA.md** - Estude o design (30 min)

### Para Referência
- **README.md** - Consulte sempre (20 min)

---

## 🔗 URLs Úteis

```
API:        http://localhost:8080/api/v1/products/compare
Console H2: http://localhost:8080/h2-console
```

---

## 🛡️ Proteções de API (NOVO!)

A API agora tem proteções contra abuso:

| Proteção | Limite | Resposta |
|----------|--------|----------|
| **Rate Limiting** | 100 req/min por IP | HTTP 429 |
| **Request Timeout** | 30 segundos | HTTP 408 |
| **Request Size** | 1MB máximo | HTTP 413 |
| **Simultaneous** | 200 threads | HTTP 503 |
| **Cache** | 5 minutos | Mais rápido! |

**Exemplo 429 (Rate Limit):**
```bash
# Fazer 101+ requisições rapidamente
for i in {1..105}; do
  curl "http://localhost:8080/api/v1/products/compare?id1=1&id2=2"
done

# Resposta na 101ª requisição:
{
  "status": 429,
  "error": "Too Many Requests",
  "message": "Rate limit exceeded. Maximum 100 requests per minute allowed",
  "errorType": "RATE_LIMIT_EXCEEDED",
  "retryAfter": 60
}
```

---

## 📊 Performance com Cache

```
Sem Cache:  1ª req = 500ms, 2ª req = 500ms (Total: 1000ms)
Com Cache:  1ª req = 500ms, 2ª req = 10ms (Total: 510ms) ← 50x melhor!
```

---

## ⚠️ Validações de Input

```
❌ ID negativo:        HTTP 400 Bad Request
❌ ID zero:            HTTP 400 Bad Request
❌ Mesma ID 2x:        HTTP 400 Bad Request (Cannot compare with itself)
❌ Produto não existe: HTTP 404 Not Found
✅ IDs válidos:        HTTP 200 OK
```

---

## 📋 Produtos para Testar

| ID | Nome | Para Comparar Com |
|----|------|---|
| 1 | iPhone | Samsung (ID=2) |
| 2 | Samsung | iPhone (ID=1) |
| 5 | Samsung Tablet | iPad (ID=6) |
| 6 | iPad | Samsung Tablet (ID=5) |
| 7 | Sony Fone | AirPods (ID=8) |

---

## 🧪 Testes

```bash
# Rodar todos os testes
mvn test

# Rodar teste específico
mvn test -Dtest=CompareProductsUseCaseTest
```

---

## 🔧 Comandos Maven

```bash
# Compilar
mvn clean compile

# Rodar
mvn spring-boot:run

# Testar
mvn test

# Build JAR
mvn package
```

---

## 📁 Estrutura Essencial

```
Domain     - Lógica pura
   ↓
Application - Use cases
   ↓
Infrastructure - HTTP, DB, etc
```

---

## ✅ Checklist Rápido

- [ ] Leia START.md (2 min)
- [ ] Instale Java 21 e Maven
- [ ] Execute mvn spring-boot:run
- [ ] Teste um endpoint
- [ ] Leia EXEMPLOS.md (15 min)
- [ ] Explore o código
- [ ] Leia ARQUITETURA.md (30 min)

---

**Tempo Total: ~60 minutos para estar proficiente com o projeto**

