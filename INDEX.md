# 📚 Índice de Documentação

Bem-vindo ao projeto de **API de Comparação de Produtos**! 

Utilize este índice para navegar pela documentação.

---

## 🚀 Começar Aqui

### 1️⃣ **[SUMARIO.md](./SUMARIO.md)** - Visão Geral (Recomendado!)
   - Descrição visual do projeto
   - Stack de tecnologias
   - Quick start em 5 minutos
   - Exemplo de resposta da API

### 2️⃣ **[INSTALL.md](./INSTALL.md)** - Instalação Passo-a-Passo
   - Como instalar Java 21
   - Como instalar Maven
   - Como configurar variáveis de ambiente
   - Resolução de problemas comuns

### 3️⃣ **[EXEMPLOS.md](./EXEMPLOS.md)** - Exemplos de Uso
   - 10+ exemplos de requisições
   - Exemplos com cURL, Postman, JavaScript
   - Casos de teste recomendados
   - Lista de 10 produtos disponíveis

---

## 📖 Documentação Detalhada

### 🏗️ **[ARQUITETURA.md](./ARQUITETURA.md)** - Arquitetura Técnica
   - Explicação da arquitetura hexagonal
   - Diagrama de dependências
   - Fluxo completo de requisição
   - Como estender o projeto
   - Testabilidade

### 📚 **[README.md](./README.md)** - Documentação Técnica
   - Pré-requisitos e setup
   - Documentação de endpoints
   - Tratamento de erros
   - Exemplos de resposta
   - Dependências principais
   - Headers de segurança

---

## 🔍 Por Tópico

### Se você quer...

#### ➡️ **Instalar o projeto**
   → Leia [INSTALL.md](./INSTALL.md)

#### ➡️ **Entender a arquitetura**
   → Leia [ARQUITETURA.md](./ARQUITETURA.md)

#### ➡️ **Usar a API**
   → Leia [EXEMPLOS.md](./EXEMPLOS.md)

#### ➡️ **Visão geral rápida**
   → Leia [SUMARIO.md](./SUMARIO.md)

#### ➡️ **Detalhes técnicos**
   → Leia [README.md](./README.md)

#### ➡️ **Verificar requisitos**
   → Consulte [README.md](./README.md)

---

## 📋 Estrutura do Projeto

```
📦 Projeto
│
├── 📖 SUMARIO.md          ← COMECE AQUI!
├── 🔧 INSTALL.md          ← Como instalar
├── 📚 README.md           ← Documentação técnica
├── 🏗️ ARQUITETURA.md      ← Explicação da arquitetura
├── 📋 EXEMPLOS.md         ← Exemplos de uso
│
├── 📝 pom.xml             ← Configuração Maven
│
└── 📂 src/
    ├── main/
    │   ├── kotlin/        ← Código Kotlin
    │   └── resources/     ← Configurações
    └── test/
        └── kotlin/        ← Testes
```

---

## 🎯 Guia de Leitura Recomendado

### Para Iniciantes
1. [SUMARIO.md](./SUMARIO.md) - Entender o que é o projeto
2. [INSTALL.md](./INSTALL.md) - Instalar as ferramentas
3. [EXEMPLOS.md](./EXEMPLOS.md) - Ver exemplos de uso

### Para Desenvolvedores
1. [README.md](./README.md) - Detalhes técnicos
2. [ARQUITETURA.md](./ARQUITETURA.md) - Entender o design
3. Código-fonte em `src/main/kotlin/`

### Para Arquitetos
1. [ARQUITETURA.md](./ARQUITETURA.md) - Entender o design
2. [README.md](./README.md) - Funcionalidades
3. Código-fonte em `src/`

---

## ⏱️ Tempo de Leitura Estimado

| Documento | Tempo | Dificuldade |
|-----------|-------|------------|
| SUMARIO.md | 5 min | ⭐ Fácil |
| INSTALL.md | 10 min | ⭐ Fácil |
| EXEMPLOS.md | 15 min | ⭐⭐ Médio |
| README.md | 20 min | ⭐⭐ Médio |
| ARQUITETURA.md | 30 min | ⭐⭐⭐ Difícil |

**Total: ~90 minutos para leitura completa**

---

## 🔗 Principais Conceitos

### Arquitetura Hexagonal
- Isolamento de regra de negócio
- Ports & Adapters
- Testabilidade
- Flexibilidade

[Saiba mais em ARQUITETURA.md](./ARQUITETURA.md)

### Comparação de Produtos
- Recebe 2 IDs de produtos
- Retorna comparação estruturada
- Calcula diferenças
- Identifica vencedores

[Veja exemplos em EXEMPLOS.md](./EXEMPLOS.md)

### Tratamento de Erros
- Diferencia erros de negócio
- Diferencia erros de aplicação
- Respostas estruturadas
- HTTP status codes corretos

[Detalhes em README.md](./README.md)

---

## 💻 Quick Commands

```bash
# Compilar
mvn clean compile

# Executar
mvn spring-boot:run

# Testar
mvn test

# Testar endpoint
curl "http://localhost:8080/api/v1/products/compare?product1Id=1&product2Id=2"

# Acessar console H2
# http://localhost:8080/h2-console
```

---

## 🆘 Precisa de Ajuda?

### ❌ Erro de compilação?
   → Consulte [INSTALL.md - Resolução de Problemas](./INSTALL.md#resolução-de-problemas)

### ❓ Como usar a API?
   → Consulte [EXEMPLOS.md](./EXEMPLOS.md)

### 🤔 Por que a arquitetura assim?
   → Consulte [ARQUITETURA.md](./ARQUITETURA.md)

### 📊 O que foi implementado?
   → Consulte [README.md](./README.md)

### 🔍 Detalhes técnicos?
   → Consulte [README.md](./README.md)

---

## 📌 Pontos Importantes

✅ **Java 21+** obrigatório
✅ **Maven 3.6+** obrigatório
✅ **Banco H2 in-memory** - reset ao reiniciar
✅ **10 produtos** pré-carregados
✅ **CORS habilitado** para desenvolvimento
✅ **Testes inclusos** - unitários e integração
✅ **100% documentado** - 6 arquivos de docs
✅ **Pronto para produção** - headers de segurança

---

## 🎓 Aprenda

Este projeto é um **excelente exemplo educacional** de:

- ✅ Arquitetura Hexagonal em Spring Boot
- ✅ Kotlin para backend
- ✅ RESTful API design
- ✅ Exception handling robusto
- ✅ Testes unitários e integração
- ✅ Domain-Driven Design

---

## 🚀 Próximas Etapas

1. Leia [SUMARIO.md](./SUMARIO.md) - 5 minutos
2. Siga [INSTALL.md](./INSTALL.md) - 10 minutos
3. Teste com [EXEMPLOS.md](./EXEMPLOS.md) - 15 minutos
4. Explore o código em `src/`
5. Leia [ARQUITETURA.md](./ARQUITETURA.md) - 30 minutos
6. Estude os testes em `src/test/`

---

## 📞 Informações do Projeto

- **Linguagem**: Kotlin
- **Framework**: Spring Boot 3.2.5
- **Banco**: H2 (in-memory)
- **Padrão**: Arquitetura Hexagonal
- **Java**: 21+
- **Maven**: 3.6+
- **Status**: ✅ 100% Completo

---

## 📝 Última Atualização

Este índice foi criado para facilitar a navegação pela documentação do projeto.

**Cada documento foi cuidadosamente elaborado com exemplos, explicações e casos de uso.**

---

## 🎯 Objetivo

Fornecer uma **API REST robusta e bem arquitetada** que demonstre:
- ✅ Boas práticas de engenharia
- ✅ Arquitetura limpa e escalável
- ✅ Código testável e manutenível
- ✅ Segurança e robustez
- ✅ Documentação excelente

---

**Comece por [SUMARIO.md](./SUMARIO.md)! 👉**
