# 📦 API de Comparação de Produtos - Sumário Executivo

## 🎯 Visão Geral

Uma **API REST robusta e escalável** para comparação de produtos, desenvolvida com **Spring Boot**, **Kotlin** e **Arquitetura Hexagonal**.

---

## 🏗️ Arquitetura em 30 Segundos

```
┌─────────────────────────────────────────────────────┐
│          HTTP Request (GET /api/v1/products/compare) │
└──────────────────────────┬──────────────────────────┘
                           ↓
        ┌─────────────────────────────────────┐
        │  ProductComparisonController        │ ← REST Adapter
        │  (Expõe a API HTTP)                 │
        └──────────────────┬──────────────────┘
                           ↓
        ┌─────────────────────────────────────┐
        │  CompareProductsUseCase             │ ← Business Logic
        │  (Lógica de Negócio)                │
        └──────────┬──────────────┬───────────┘
                   ↓              ↓
    ┌──────────────────────┐  ┌────────────────┐
    │ ProductPersistence   │  │ Comparison     │ ← Ports (Interfaces)
    │ Port                 │  │ Port           │
    └──────────────────────┘  └────────────────┘
               ↓                      ↓
    ┌──────────────────────┐  ┌────────────────┐
    │ Persistence Adapter  │  │ Comparison     │ ← Adapters (Implementações)
    │ (JPA + H2)           │  │ Adapter        │
    └──────────────────────┘  └────────────────┘
               ↓
        ┌──────────────────┐
        │  H2 Database     │ ← Data Source
        │  (10 Produtos)   │
        └──────────────────┘
```

---

## 📊 Funcionalidades Principais

### ✅ Comparação de Produtos
```
GET /api/v1/products/compare?product1Id=1&product2Id=2
```

**Retorna:**
- Informações completas de ambos produtos
- Diferença de preço (em reais)
- Diferença de rating (em pontos)
- Produto mais barato
- Produto com melhor rating

### ✅ 10 Produtos Pré-Carregados

| Categoria | Produtos |
|-----------|----------|
| 📱 Smartphones | iPhone 15 Pro, Samsung Galaxy S24, Google Pixel 8 |
| 💻 Notebooks | MacBook Pro 16" |
| 📱 Tablets | iPad Pro 12.9", Samsung Galaxy Tab S9 |
| 🎧 Áudio | Sony WH-1000XM5, Apple AirPods Pro 2 |
| 📺 TVs | Samsung 65" QN90D, LG C4 OLED 55" |

### ✅ Tratamento Robusto de Erros

| Status | Situação | Resposta |
|--------|----------|----------|
| **200** | ✅ Sucesso | Comparação completa em JSON |
| **400** | ⚠️ Entrada inválida | Erro estruturado (INVALID_ARGUMENT) |
| **404** | ❌ Produto não encontrado | Erro estruturado (PRODUCT_NOT_FOUND) |
| **500** | 🔴 Erro interno | Erro estruturado (INTERNAL_ERROR) |

### ✅ Headers de Segurança REST

```
X-Content-Type-Options: nosniff
X-Frame-Options: DENY
X-XSS-Protection: 1; mode=block
Cache-Control: no-cache, no-store, must-revalidate
Pragma: no-cache
Expires: 0
```

---

## 🚀 Quick Start

### 1. Pré-requisitos
```bash
✅ Java 21+
✅ Maven 3.6+
```

### 2. Compilar
```bash
mvn clean compile
```

### 3. Executar
```bash
mvn spring-boot:run
```

### 4. Testar
```bash
curl "http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=2"
```

---

## 📈 Exemplo de Resposta

```json
{
  "product_1": {
    "id": 1,
    "name": "iPhone 15 Pro",
    "description": "Smartphone topo de linha com processador A17 Pro...",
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
    "description": "Smartphone flagship com tela AMOLED 6.8\"...",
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
    "price": 3999.0,
    "rating": 4.8
  },
  "higher_rated_product": {
    "id": 1,
    "name": "iPhone 15 Pro",
    "rating": 4.8
  }
}
```

---

## 📁 Estrutura do Projeto

```
src/
├── main/
│   ├── kotlin/com/hackerrank/sample/
│   │   ├── domain/           ← Lógica de negócio pura
│   │   │   ├── model/        (Entidades)
│   │   │   ├── port/         (Interfaces/Contratos)
│   │   │   └── exception/    (Exceções domínio)
│   │   ├── application/      ← Casos de uso
│   │   │   ├── usecase/      (CompareProductsUseCase)
│   │   │   └── exception/    (Exceções aplicação)
│   │   └── infrastructure/   ← Implementações
│   │       ├── adapter/      (HTTP, Persistência)
│   │       ├── config/       (Injeção de deps)
│   │       ├── persistence/  (JPA Adapter)
│   │       └── service/      (Serviços)
│   └── resources/
│       └── application.yml   (Configurações)
├── test/
│   └── kotlin/com/hackerrank/sample/
│       ├── application/      (Testes unitários)
│       └── infrastructure/   (Testes integração)
└── pom.xml                   (Configuração Maven)
```

---

## 🧪 Testes Inclusos

### Unitários ✅
- Comparação bem-sucedida
- Produto 1 não encontrado
- Produto 2 não encontrado
- Comparação com mesmo produto

### Integração ✅
- Endpoint retorna 200 OK
- Retorna 404 para produto inexistente
- Retorna 400 para comparação inválida
- Headers de segurança presentes

---

## 📚 Documentação Fornecida

| Arquivo | Descrição |
|---------|-----------|
| 📖 **README.md** | Overview, endpoints, exemplos |
| 🔧 **INSTALL.md** | Guia passo-a-passo instalação |
| 📋 **EXEMPLOS.md** | Exemplos detalhados de uso |
| 🏗️ **ARQUITETURA.md** | Documentação técnica da arquitetura |
| 💾 **pom.xml** | Dependências e configuração Maven |

---

## 🎯 Tecnologias Stack

```
┌─────────────────────────────────────────────┐
│         Spring Boot 3.2.5                   │
│  (Web, Data JPA, Test, Security)            │
├─────────────────────────────────────────────┤
│         Kotlin 1.9.23                       │
│  (Linguagem principal + stdlib)             │
├─────────────────────────────────────────────┤
│         H2 Database                         │
│  (Banco in-memory com 10 produtos)          │
├─────────────────────────────────────────────┤
│         Hibernate + JPA                     │
│  (ORM para persistência)                    │
├─────────────────────────────────────────────┤
│         Jackson                             │
│  (Serialização JSON)                        │
├─────────────────────────────────────────────┤
│         JUnit 5 + Mockito                   │
│  (Testes unitários e mocking)               │
├─────────────────────────────────────────────┤
│         Java 21                             │
│  (Latest LTS version)                       │
└─────────────────────────────────────────────┘
```

---

## 🔐 Segurança & Qualidade

✅ **Headers de Segurança**
- Protege contra XSS, clickjacking, MIME sniffing
- Cache control apropriado

✅ **Exception Handling**
- Exceções diferenciadas (domínio vs aplicação)
- Respostas estruturadas
- Sem stack traces em produção

✅ **Validação de Entrada**
- Parâmetros query obrigatórios
- Validação de IDs
- Regras de negócio enforçadas

✅ **Persistência**
- JPA com Hibernate
- Queries otimizadas
- Console H2 para debug

---

## 💡 Conceitos Implementados

- ✅ **Arquitetura Hexagonal** (Ports & Adapters)
- ✅ **Domain-Driven Design** (DDD)
- ✅ **Repository Pattern**
- ✅ **Dependency Injection**
- ✅ **Data Transfer Objects** (DTO)
- ✅ **Global Exception Handling**
- ✅ **RESTful API Design**
- ✅ **Unit & Integration Testing**
- ✅ **Separation of Concerns**
- ✅ **Kotlin Best Practices**

---

## 🚦 Como Usar

### Comparar Dois Smartphones
```bash
curl "http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=2"
```

### Comparar Tablets
```bash
curl "http://localhost:8080/api/v1/products/compare?product1Id=5&product2Id=6"
```

### Produto Não Encontrado (Teste de Erro)
```bash
curl "http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=999"
```

### Acessar Console H2
```
http://localhost:8080/h2-console
```

---

## 📊 Métricas do Projeto

```
┌────────────────────────────────────────┐
│  Linhas de Código (Kotlin)    | ~2.500 │
│  Arquivos Fonte               | ~15    │
│  Arquivos de Teste            | 2      │
│  Casos de Teste               | 8+     │
│  Documentação (Markdown)      | 5 docs │
│  Camadas Arquiteturais        | 3      │
│  Portas (Interfaces)          | 2      │
│  Adaptadores                  | 4      │
│  Produtos de Teste            | 10     │
└────────────────────────────────────────┘
```

---

## ✨ Destaques

🎯 **Arquitetura Limpa** - Fácil de testar, manter e estender

🚀 **Pronto para Produção** - Headers de segurança, error handling robusto

📖 **Bem Documentado** - 5 documentos + comentários no código

🧪 **Testado** - Testes unitários e integração inclusos

💡 **Educacional** - Implementação clara de padrões e best practices

---

## 📞 Próximas Etapas

1. ✅ Instalar Maven (se necessário)
2. ✅ Clonar/Abrir o projeto
3. ✅ Executar `mvn clean compile`
4. ✅ Rodar `mvn spring-boot:run`
5. ✅ Testar endpoints
6. ✅ Consultar EXEMPLOS.md para mais casos

---

## 📝 Notas

- **Java 21+** é obrigatório
- **Maven 3.6+** é obrigatório
- Banco H2 é **in-memory** (reset ao reiniciar)
- Dados são **carregados automaticamente** na startup
- Todos os endpoints retornam **JSON formatado**
- **CORS habilitado** para desenvolvimento

---

## 🎓 Aprenda Mais

Consulte os arquivos de documentação para entender:
- Como a arquitetura funciona (ARQUITETURA.md)
- Como instalar e rodar (INSTALL.md)
- Exemplos de uso (EXEMPLOS.md)
- Detalhes técnicos (README.md)

