# 📋 Exemplos de Uso da API

## Produtos Disponíveis no Banco

Aqui estão os 10 produtos carregados inicialmente:

| ID | Nome | Categoria | Preço | Rating |
|--|--|--|--|--|
| 1 | iPhone 15 Pro | Smartphones | R$ 3.999,00 | 4.8 ⭐ |
| 2 | Samsung Galaxy S24 Ultra | Smartphones | R$ 3.999,00 | 4.7 ⭐ |
| 3 | Google Pixel 8 Pro | Smartphones | R$ 2.999,00 | 4.6 ⭐ |
| 4 | MacBook Pro 16" | Notebooks | R$ 6.999,00 | 4.9 ⭐ |
| 5 | Samsung Galaxy Tab S9 | Tablets | R$ 1.899,00 | 4.5 ⭐ |
| 6 | iPad Pro 12.9" | Tablets | R$ 2.199,00 | 4.8 ⭐ |
| 7 | Sony WH-1000XM5 | Áudio | R$ 399,00 | 4.7 ⭐ |
| 8 | Apple AirPods Pro 2 | Áudio | R$ 249,00 | 4.6 ⭐ |
| 9 | Samsung 65" QN90D OLED | TVs | R$ 2.499,00 | 4.8 ⭐ |
| 10 | LG C4 OLED 55" | TVs | R$ 2.199,00 | 4.7 ⭐ |

## 🔍 Exemplos de Requisições

### Exemplo 1: Comparar dois Smartphones Premium

**Request:**
```bash
curl -X GET "http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=2" \
  -H "Content-Type: application/json"
```

**Response (200 OK):**
```json
{
  "product_1": {
    "id": 1,
    "name": "iPhone 15 Pro",
    "description": "Smartphone topo de linha com processador A17 Pro, câmera avançada e design premium",
    "price": 3999.0,
    "imageUrl": "https://images.apple.com/iphone-15-pro/",
    "rating": 4.8,
    "ratingCount": 2543,
    "category": "Smartphones",
    "inStock": true
  },
  "product_2": {
    "id": 2,
    "name": "Samsung Galaxy S24 Ultra",
    "description": "Smartphone flagship com tela AMOLED 6.8\", câmera 200MP e bateria 5000mAh",
    "price": 3999.0,
    "imageUrl": "https://images.samsung.com/s24-ultra/",
    "rating": 4.7,
    "ratingCount": 1892,
    "category": "Smartphones",
    "inStock": true
  },
  "price_difference": 0.0,
  "rating_difference": 0.1,
  "cheaper_product": {
    "id": 1,
    "name": "iPhone 15 Pro",
    "description": "Smartphone topo de linha com processador A17 Pro, câmera avançada e design premium",
    "price": 3999.0,
    "imageUrl": "https://images.apple.com/iphone-15-pro/",
    "rating": 4.8,
    "ratingCount": 2543,
    "category": "Smartphones",
    "inStock": true
  },
  "higher_rated_product": {
    "id": 1,
    "name": "iPhone 15 Pro",
    "description": "Smartphone topo de linha com processador A17 Pro, câmera avançada e design premium",
    "price": 3999.0,
    "imageUrl": "https://images.apple.com/iphone-15-pro/",
    "rating": 4.8,
    "ratingCount": 2543,
    "category": "Smartphones",
    "inStock": true
  }
}
```

**Análise:**
- ✅ Ambos têm o mesmo preço (R$ 3.999,00)
- ✅ iPhone tem rating 0.1 ponto maior
- ✅ iPhone é a melhor opção geral

---

### Exemplo 2: Comparar Tablets (Preços e Ratings Diferentes)

**Request:**
```bash
curl -X GET "http://localhost:8080/api/v1/products/compare?product1Id=5&product2Id=6"
```

**Response (200 OK):**
```json
{
  "product_1": {
    "id": 5,
    "name": "Samsung Galaxy Tab S9",
    "description": "Tablet premium com tela AMOLED 14.6\", processador Snapdragon 8 Gen 2",
    "price": 1899.0,
    "rating": 4.5,
    "ratingCount": 734
  },
  "product_2": {
    "id": 6,
    "name": "iPad Pro 12.9\"",
    "description": "Tablet com M2, tela Liquid Retina XDR e Apple Pencil suportado",
    "price": 2199.0,
    "rating": 4.8,
    "ratingCount": 1205
  },
  "price_difference": 300.0,
  "rating_difference": 0.3,
  "cheaper_product": {
    "id": 5,
    "name": "Samsung Galaxy Tab S9",
    "price": 1899.0,
    "rating": 4.5
  },
  "higher_rated_product": {
    "id": 6,
    "name": "iPad Pro 12.9\"",
    "price": 2199.0,
    "rating": 4.8
  }
}
```

**Análise:**
- 💰 Samsung é R$ 300,00 mais barato
- ⭐ iPad tem rating 0.3 pontos maior
- 🏆 Trade-off: Preço vs Qualidade

---

### Exemplo 3: Comparar Fones de Ouvido (Diferentes Categorias de Preço)

**Request:**
```bash
curl -X GET "http://localhost:8080/api/v1/products/compare?product1Id=7&product2Id=8"
```

**Response (200 OK):**
```json
{
  "product_1": {
    "id": 7,
    "name": "Sony WH-1000XM5",
    "price": 399.0,
    "rating": 4.7,
    "ratingCount": 3421
  },
  "product_2": {
    "id": 8,
    "name": "Apple AirPods Pro 2",
    "price": 249.0,
    "rating": 4.6,
    "ratingCount": 2876
  },
  "price_difference": 150.0,
  "rating_difference": 0.1,
  "cheaper_product": {
    "id": 8,
    "name": "Apple AirPods Pro 2",
    "price": 249.0,
    "rating": 4.6
  },
  "higher_rated_product": {
    "id": 7,
    "name": "Sony WH-1000XM5",
    "price": 399.0,
    "rating": 4.7
  }
}
```

---

### Exemplo 4: Erro - Produto Não Encontrado

**Request:**
```bash
curl -X GET "http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=999"
```

**Response (404 Not Found):**
```json
{
  "timestamp": "2024-01-15T14:30:45.789123",
  "status": 404,
  "error": "Not Found",
  "message": "Product with ID 999 not found",
  "error_type": "PRODUCT_NOT_FOUND",
  "path": "/api/v1/products/compare"
}
```

---

### Exemplo 5: Erro - Comparar Produto com Ele Mesmo

**Request:**
```bash
curl -X GET "http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=1"
```

**Response (400 Bad Request):**
```json
{
  "timestamp": "2024-01-15T14:30:45.789123",
  "status": 400,
  "error": "Bad Request",
  "message": "Cannot compare a product with itself",
  "error_type": "INVALID_ARGUMENT",
  "path": "/api/v1/products/compare"
}
```

---

### Exemplo 6: Erro - Parâmetros Faltando

**Request:**
```bash
curl -X GET "http://localhost:8080/api/v1/products/compare"
```

**Response (400 Bad Request):**
```json
{
  "timestamp": "2024-01-15T14:30:45.789123",
  "status": 400,
  "error": "Bad Request",
  "message": "Required request parameter 'product1Id' for method parameter type Long is not present",
  "error_type": "INVALID_ARGUMENT",
  "path": "/api/v1/products/compare"
}
```

---

## 🧪 Testando com Postman

### 1. Criar uma requisição GET

1. Abra Postman
2. Clique em "New" → "Request"
3. Configure como:

**Method:** GET

**URL:**
```
http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=2
```

**Headers:**
```
Content-Type: application/json
Accept: application/json
```

4. Clique em "Send"

---

## 🌐 Testando com JavaScript Fetch

```javascript
// Função para comparar produtos
async function compareProducts(product1Id, product2Id) {
  try {
    const response = await fetch(
      `http://localhost:8080/api/v1/products/compare?product1Id=${product1Id}&product2Id=${product2Id}`,
      {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json',
          'Accept': 'application/json'
        }
      }
    );

    if (!response.ok) {
      const error = await response.json();
      console.error('Erro:', error);
      return null;
    }

    const data = await response.json();
    console.log('Comparação:', data);
    return data;
  } catch (error) {
    console.error('Erro na requisição:', error);
  }
}

// Exemplos de uso
compareProducts(1, 2);     // iPhone vs Samsung
compareProducts(5, 6);     // Tablets
compareProducts(7, 8);     // Fones
compareProducts(1, 999);   // Erro: Produto não encontrado
```

---

## 🐚 Testando com cURL

### Script Bash para testar todos os cenários

```bash
#!/bin/bash

echo "=== Teste 1: Comparação Bem-sucedida ==="
curl -X GET "http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=2" \
  -H "Content-Type: application/json" | jq '.'

echo -e "\n=== Teste 2: Produto Não Encontrado ==="
curl -X GET "http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=999" \
  -H "Content-Type: application/json" | jq '.'

echo -e "\n=== Teste 3: Comparação Inválida ==="
curl -X GET "http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=1" \
  -H "Content-Type: application/json" | jq '.'

echo -e "\n=== Teste 4: Tablets ==="
curl -X GET "http://localhost:8080/api/v1/products/compare?product1Id=5&product2Id=6" \
  -H "Content-Type: application/json" | jq '.'
```

---

## 📊 Cenários de Teste Recomendados

| Cenário | IDs | Esperado | Objetivo |
|---------|-----|----------|----------|
| Mesma categoria | 1, 2 | 200 OK | Validar comparação |
| Categorias diferentes | 1, 4 | 200 OK | Validar flexibilidade |
| Produto inexistente | 1, 999 | 404 | Testar erro |
| Mesmo produto | 1, 1 | 400 | Validar regra |
| Preço similar | 1, 2 | 200 OK | Análise de diferença |
| Preço muito diferente | 8, 4 | 200 OK | Grande diferença |
| Rating similar | 1, 6 | 200 OK | Ratings próximos |
| Fora de estoque | 1, 9 | 200 OK | Produto indisponível |

---

## 💡 Dicas

1. **Use `jq` para formatar** (se tiver instalado):
   ```bash
   curl ... | jq '.'
   ```

2. **Verifique o status HTTP**:
   ```bash
   curl -i http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=2
   ```

3. **Use pretty-print**:
   ```bash
   curl -s http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=2 | python -m json.tool
   ```

4. **Consulte os headers de segurança**:
   ```bash
   curl -i http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=2 | grep -E '^X-|^Cache'
   ```

---

## 🛡️ Exemplos de Validações (Respostas de Erro)

### Exemplo: ID Negativo (400 Bad Request)

**Request:**
```bash
curl -i "http://localhost:8080/api/v1/products/compare?id1=-5&id2=2"
```

**Response (400 Bad Request):**
```
HTTP/1.1 400 Bad Request
Content-Type: application/json

{
  "status": 400,
  "error": "Bad Request",
  "message": "Product ID 1 must be positive",
  "errorType": "INVALID_ARGUMENT",
  "path": "/api/v1/products/compare"
}
```

---

### Exemplo: Rate Limit Excedido (429 Too Many Requests)

**Request (101ª requisição em 1 minuto):**
```bash
for i in {1..105}; do
  curl "http://localhost:8080/api/v1/products/compare?id1=1&id2=2"
done
```

**Response (429 Too Many Requests):**
```
HTTP/1.1 429 Too Many Requests
Content-Type: application/json

{
  "status": 429,
  "error": "Too Many Requests",
  "message": "Rate limit exceeded. Maximum 100 requests per minute allowed",
  "errorType": "RATE_LIMIT_EXCEEDED",
  "retryAfter": 60,
  "path": "/api/v1/products/compare"
}
```

---

### Exemplo: Request Timeout (408 Request Timeout)

**Request (requisição que leva > 30 segundos):**
```bash
curl --max-time 35 "http://localhost:8080/api/v1/products/compare?id1=1&id2=999999"
```

**Response (408 Request Timeout):**
```
HTTP/1.1 408 Request Timeout
Connection: close

[Connection timeout após 30 segundos]
```

---

### Exemplo: Request Size Limit (413 Payload Too Large)

**Request (body > 1MB):**
```bash
curl -X POST \
  -H "Content-Type: application/json" \
  -d @large-file-over-1mb.json \
  "http://localhost:8080/api/v1/products/"
```

**Response (413 Payload Too Large):**
```
HTTP/1.1 413 Payload Too Large
Content-Type: application/json

{
  "status": 413,
  "error": "Payload Too Large",
  "message": "Request body size exceeds maximum of 1MB",
  "errorType": "PAYLOAD_TOO_LARGE",
  "path": "/api/v1/products/"
}
```

---

### Exemplo: Comparar Produto Consigo Mesmo (400 Bad Request)

**Request:**
```bash
curl "http://localhost:8080/api/v1/products/compare?id1=1&id2=1"
```

**Response (400 Bad Request):**
```
HTTP/1.1 400 Bad Request
Content-Type: application/json

{
  "status": 400,
  "error": "Bad Request",
  "message": "Cannot compare a product with itself",
  "errorType": "INVALID_ARGUMENT",
  "path": "/api/v1/products/compare"
}
```

---

### Exemplo: Produto Não Encontrado (404 Not Found)

**Request:**
```bash
curl "http://localhost:8080/api/v1/products/compare?id1=1&id2=999"
```

**Response (404 Not Found):**
```
HTTP/1.1 404 Not Found
Content-Type: application/json

{
  "status": 404,
  "error": "Not Found",
  "message": "Product with ID 999 not found",
  "errorType": "PRODUCT_NOT_FOUND",
  "path": "/api/v1/products/compare"
}
```

---

## 📊 Headers de Rate Limit

Quando você faz uma requisição bem-sucedida, a API inclui headers para informar seu limite:

```bash
curl -i "http://localhost:8080/api/v1/products/compare?id1=1&id2=2"

# Headers da resposta:
X-Rate-Limit-Remaining: 99  # Requisições restantes neste minuto
```

---

## ⚡ Performance com Cache

**1ª Requisição (sem cache):**
```bash
time curl "http://localhost:8080/api/v1/products/compare?id1=1&id2=2"
# real    0m0.500s
# user    0m0.100s
# sys     0m0.050s
```

**2ª Requisição (com cache - 5 minutos):**
```bash
time curl "http://localhost:8080/api/v1/products/compare?id1=1&id2=2"
# real    0m0.010s
# user    0m0.005s
# sys     0m0.005s
```

**Melhoria: 50x mais rápido!** 🚀

