# 🎯 INÍCIO RÁPIDO - API de Comparação de Produtos

## ⚡ Em 2 Minutos

### 1. Pré-requisitos
```bash
✅ Java 21+
✅ Maven 3.6+
```

### 2. Rodar o Projeto
```bash
# No terminal, no diretório do projeto:
mvn spring-boot:run
```

### 3. Testar a API
```bash
# Abra o navegador ou use curl:
http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=2
```

### 4. Resultado
Você receberá um JSON com a comparação de 2 produtos!

---

## 📍 Estrutura Básica

```
┌──────────────────────────────┐
│   HTTP GET /api/v1/...       │  ← Sua requisição
└────────────┬─────────────────┘
             ↓
┌──────────────────────────────┐
│  ProductComparison           │  ← Controller REST
│  (internet input)            │
└────────────┬─────────────────┘
             ↓
┌──────────────────────────────┐
│  CompareProductsUseCase      │  ← Lógica de Negócio
│  (compara 2 produtos)        │
└────────────┬─────────────────┘
             ↓
┌──────────────────────────────┐
│  ProductPersistencePort      │  ← Busca produtos
│  (interface)                 │
└────────────┬─────────────────┘
             ↓
┌──────────────────────────────┐
│  Adapter de Persistência     │  ← Acessa banco
│  (JPA + H2)                  │
└────────────┬─────────────────┘
             ↓
┌──────────────────────────────┐
│  H2 Database                 │  ← 10 produtos
│  (em memória)                │
└──────────────────────────────┘
```

---

## 🔍 Produtos Disponíveis

| ID | Nome | Categoria | Preço |
|----|------|-----------|-------|
| 1 | iPhone 15 Pro | Smartphones | R$ 3.999 |
| 2 | Samsung Galaxy S24 | Smartphones | R$ 3.999 |
| 3 | Google Pixel 8 | Smartphones | R$ 2.999 |
| 4 | MacBook Pro 16" | Notebooks | R$ 6.999 |
| 5 | Samsung Galaxy Tab S9 | Tablets | R$ 1.899 |
| 6 | iPad Pro 12.9" | Tablets | R$ 2.199 |
| 7 | Sony WH-1000XM5 | Áudio | R$ 399 |
| 8 | Apple AirPods Pro 2 | Áudio | R$ 249 |
| 9 | Samsung 65" OLED | TVs | R$ 2.499 |
| 10 | LG C4 OLED | TVs | R$ 2.199 |

---

## 💡 Exemplos de Uso

### Comparar iPhone (ID=1) com Samsung (ID=2)
```
http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=2
```

### Comparar Tablets (ID=5 e 6)
```
http://localhost:8080/api/v1/products/compare?product1Id=5&product2Id=6
```

### Comparar Fones (ID=7 e 8)
```
http://localhost:8080/api/v1/products/compare?product1Id=7&product2Id=8
```

### Produto Inexistente (Teste de Erro - retorna 404)
```
http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=999
```

---

## 📊 Exemplo de Resposta

Exemplo simplificado de resposta (campos principais):

```json
{
  "product1": { "id": 1, "name": "iPhone 15 Pro", "price": 3999.0, "rating": 4.8 },
  "product2": { "id": 2, "name": "Samsung Galaxy S24", "price": 3999.0, "rating": 4.7 },
  "comparison": { "priceDifference": 0.0, "ratingDifference": 0.1, "priceWinner": "Tie", "ratingWinner": "Tie" }
}
```

---

## 🆘 Problemas Comuns

### ❌ "mvn não é reconhecido"
**Solução**: Instale Maven https://maven.apache.org/

### ❌ "Java version not found"
**Solução**: Instale Java 21 https://www.oracle.com/java/

### ❌ "Porta 8080 já está em uso"
**Solução**: Abra `src/main/resources/application.yml` e mude:
```yaml
server:
  port: 8081
```

### ❌ "Erro de compilação"
**Solução**: Execute `mvn clean` e tente novamente

---

## 📚 Documentação Completa

| Documento | Assunto |
|-----------|---------|
| [INDEX.md](./INDEX.md) | Índice completo |
| [SUMARIO.md](./SUMARIO.md) | Visão geral |
| [INSTALL.md](./INSTALL.md) | Como instalar |
| [EXEMPLOS.md](./EXEMPLOS.md) | Exemplos detalhados |
| [README.md](./README.md) | Documentação técnica |
| [ARQUITETURA.md](./ARQUITETURA.md) | Explicação da arquitetura |

---

## ✅ Status do Projeto

- ✅ API funcionando
- ✅ 10 produtos carregados
- ✅ Tratamento de erros robusto
- ✅ Testes inclusos
- ✅ Documentação completa
- ✅ Pronto para produção

---

## 🚀 Próximas Ações

1. **Agora**: Execute `mvn spring-boot:run`
2. **Depois**: Teste no navegador
3. **Em seguida**: Leia os exemplos em EXEMPLOS.md
4. **Finalmente**: Explore a arquitetura em ARQUITETURA.md

---

## 📞 Dúvidas?

- 🔧 Como instalar? → Leia [INSTALL.md](./INSTALL.md)
- 📋 Quero exemplos? → Leia [EXEMPLOS.md](./EXEMPLOS.md)
- 🏗️ Como funciona? → Leia [ARQUITETURA.md](./ARQUITETURA.md)
- 📚 Tudo junto? → Leia [INDEX.md](./INDEX.md)

---

**Aproveite! 🎉**
