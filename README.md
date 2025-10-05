# 💰 Payment API - Sistema de Transferências

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)

Sistema de transferências financeiras desenvolvido com **Spring Boot**, implementando **Clean Architecture** e **Domain-Driven Design (DDD)**. Oferece uma API REST robusta para realizar transferências entre usuários comuns e comerciantes, com proteção contra condições de corrida e integração com serviços externos de autorização e notificação.

---

## 📋 Índice

- [Visão Geral](#-visão-geral)
- [Tecnologias](#-tecnologias)
- [Arquitetura](#-arquitetura)
- [Funcionalidades](#-funcionalidades)
- [Pré-requisitos](#-pré-requisitos)
- [Instalação](#-instalação)
- [Como Executar](#-como-executar)
- [Documentação da API](#-documentação-da-api)
- [Testes](#-testes)
- [Segurança](#-segurança)
- [Estrutura do Projeto](#-estrutura-do-projeto)
- [Decisões de Design](#-decisões-de-design)
- [Roadmap](#-roadmap)
- [Contribuindo](#-contribuindo)
- [Licença](#-licença)
- [Contato](#-contato)

---

## 🎯 Visão Geral

A **Payment API** é um sistema de pagamentos simplificado que permite:

✅ **Transferências entre usuários** (COMMON → COMMON ou COMMON → MERCHANT)  
✅ **Validação de saldo** antes de cada operação  
✅ **Proteção contra condições de corrida** com locks pessimistas  
✅ **Autorização externa** via serviço mock  
✅ **Notificações assíncronas** pós-transferência  
✅ **Histórico completo de transações** (COMPLETED e FAILED)  
✅ **API documentada com Swagger/OpenAPI**

### Regras de Negócio

- 🔒 **Comerciantes (MERCHANT)** só podem **receber** dinheiro, não podem transferir
- 💵 Transferências devem ter **valor positivo** (mínimo: R$ 0,01)
- 🚫 **Usuários não podem transferir para si mesmos**
- 🔐 **Saldo insuficiente** impede a transferência
- 📝 **Todas as tentativas** (sucesso ou falha) são registradas no banco

---

## 🚀 Tecnologias

### Backend
- **Java 17**
- **Spring Boot 3.5.6**
- **Spring Data JPA**
- **Hibernate** - ORM
- **PostgreSQL 16**

### Integrações
- **Spring Cloud OpenFeign** - Cliente HTTP para APIs externas

### Documentação
- **SpringDoc OpenAPI 3** - Documentação interativa
- **Swagger UI** - Interface visual da API

### DevOps
- **Docker Compose** - Orquestração de containers
- **Gradle 8** - Build e gerenciamento de dependências

### Qualidade & Testes
- **JUnit 5** - Testes unitários
- **WireMock** - Mock de APIs externas

---

## 🏛️ Arquitetura

O projeto segue os princípios de **Clean Architecture** (Arquitetura Hexagonal) com três camadas bem definidas:

```
┌─────────────────────────────────────────────────────┐
│                   APPLICATION                       │
│  (Controllers, DTOs, Config, Exception Handlers)    │
└──────────────────┬──────────────────────────────────┘
                   │
┌──────────────────▼──────────────────────────────────┐
│                    DOMAIN                           │
│  (Entities, Services, Repositories Ports, ValueOb.) │
└──────────────────┬──────────────────────────────────┘
                   │
┌──────────────────▼──────────────────────────────────┐
│                INFRASTRUCTURE                       │
│  (JPA Entities, Repository Impl, Gateways, Feign)   │
└─────────────────────────────────────────────────────┘
```

### Camadas

#### 1️⃣ **Application Layer** (`com.payment.application`)
- **Controllers**: Exposição de endpoints REST
- **DTOs**: Modelos de requisição/resposta
- **Config**: Configurações do Spring (CORS, OpenAPI, Security Headers)
- **Exception Handlers**: Tratamento centralizado de erros

#### 2️⃣ **Domain Layer** (`com.payment.domain`)
- **Entities**: Modelos de domínio (User, Wallet, Transaction)
- **Services**: Lógica de negócio pura
- **Repository Ports**: Interfaces de persistência
- **Gateway Ports**: Interfaces para serviços externos
- **Value Objects**: Email, DocumentNumber, Money
- **Exceptions**: Exceções de domínio

#### 3️⃣ **Infrastructure Layer** (`com.payment.infrastructure`)
- **JPA Entities**: Mapeamento ORM
- **Repository Implementations**: Implementação dos ports
- **Gateways**: Implementação de integrações externas
- **Feign Clients**: Clientes HTTP para APIs externas

---

## ✨ Funcionalidades

### ✅ Transferências
- [x] Transferência entre usuários COMMON
- [x] Transferência de COMMON para MERCHANT
- [x] Validação de saldo em tempo real
- [x] Proteção contra race conditions (locks pessimistas)
- [x] Rollback automático em caso de erro

### ✅ Validações
- [x] Validação de entrada (Bean Validation)
- [x] Verificação de usuário existente
- [x] Verificação de carteira existente
- [x] Validação de tipo de usuário
- [x] Validação de saldo suficiente

### ✅ Integrações Externas
- [x] Autorização de transferências (mock)
- [x] Notificações assíncronas (mock)
- [x] Timeout e retry configuráveis

### ✅ Observabilidade
- [x] Logs estruturados
- [x] Documentação Swagger
- [x] Histórico completo de transações

---

## 📦 Pré-requisitos

Antes de começar, certifique-se de ter instalado:

- **Java 17+**
- **Docker** e **Docker Compose**
- **Git**
- (Opcional) **Gradle 8+** (ou use o wrapper `./gradlew`)

### Verificar instalação:

```bash
java -version
docker --version
docker-compose --version
git --version
```

---

## 🔧 Instalação

### 1. Clonar o repositório

```bash
git clone https://github.com/italosantiagooc/payment-api.git
cd payment-api
```

### 2. Configurar variáveis de ambiente (opcional)

```env
# Database
DB_HOST=localhost
DB_PORT=5432
DB_NAME=payment
DB_USER=postgres
DB_PASSWORD=postgres

# Application
SERVER_PORT=8080
```

### 3. Iniciar banco de dados

O Docker Compose já cria o banco e popula com dados de teste:

```bash
docker-compose up -d
```

Isso irá:
- ✅ Criar container PostgreSQL na porta **5432**
- ✅ Criar database `payment`
- ✅ Executar `schema.sql` (criar tabelas)
- ✅ Executar `data.sql` (popular dados fictícios)

**Verificar status:**

```bash
docker-compose ps
```

---

## ▶️ Como Executar

### Via Gradle Wrapper

```bash
# Linux/Mac
./gradlew bootRun
```

## 📖 Documentação da API

### Swagger UI (Interface Interativa)

Após iniciar a aplicação, acesse:

**🔗 http://localhost:8080/swagger-ui.html**

### Endpoints Disponíveis

#### POST `/transfer`

Realiza transferência entre usuários.

**Request:**

```json
{
  "value": 100.00,
  "payer": 1,
  "payee": 6
}
```

**Responses:**

| Status | Descrição |
|--------|-----------|
| `204 No Content` | Transferência bem-sucedida |
| `400 Bad Request` | Erro de validação |
| `403 Forbidden` | Não autorizado |
| `404 Not Found` | Usuário/Carteira não encontrado |
| `422 Unprocessable Entity` | Regra de negócio violada |
| `502 Bad Gateway` | Erro de integração |

**Exemplo com cURL:**

```bash
curl -X POST http://localhost:8080/transfer \
  -H "Content-Type: application/json" \
  -d '{
    "value": 50.00,
    "payer": 1,
    "payee": 6
  }'
```

### Dados de Teste

O banco é populado com usuários fictícios:

**Usuários COMMON (podem transferir):**
- ID: 1 - João Silva (R$ 1.000,00)
- ID: 2 - Maria Santos (R$ 500,50)
- ID: 3 - Pedro Oliveira (R$ 2.500,75)

**Usuários MERCHANT (só podem receber):**
- ID: 6 - Supermercado ABC (R$ 5.000,00)
- ID: 7 - Loja Tech XYZ (R$ 3.200,50)

---

## 🧪 Testes

### Executar todos os testes

```bash
./gradlew test
```

---

## 🔒 Segurança

### ✅ Implementado

- ✅ **CORS** configurado (dev: localhost:3000)
- ✅ **Bean Validation** para entradas
- ✅ **Locks Pessimistas** contra race conditions
- ✅ **Exception Handling** seguro (sem stack traces)
- ✅ **Prepared Statements** (proteção contra SQL Injection)

---

## 📁 Estrutura do Projeto

```
payment/
├── src/
│   ├── main/
│   │   ├── java/com/payment/
│   │   │   ├── application/           # Camada de Aplicação
│   │   │   │   ├── config/            # Configurações Spring
│   │   │   │   └── controller/        # Controllers REST
│   │   │   ├── domain/                # Camada de Domínio
│   │   │   │   ├── data/model/        # Entidades de domínio
│   │   │   │   ├── exception/         # Exceções customizadas
│   │   │   │   ├── gateway/           # Ports para gateways
│   │   │   │   ├── repository/        # Ports para repositórios
│   │   │   │   ├── service/           # Lógica de negócio
│   │   │   │   └── valueobject/       # Value Objects (Email, Money)
│   │   │   ├── infrastructure/        # Camada de Infraestrutura
│   │   │   │   ├── data/model/        # Entidades JPA
│   │   │   │   ├── gateway/           # Implementação dos gateways
│   │   │   │   ├── integration/       # Feign Clients
│   │   │   │   ├── persistence/       # JPA Repositories
│   │   │   │   └── repository/        # Implementação dos ports
│   │   │   └── PaymentApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── db/
│   │           ├── schema.sql         # DDL
│   │           └── data.sql           # Dados iniciais
│   └── test/                          # Testes
├── build.gradle                       # Dependências
├── docker-compose.yml                 # Orquestração Docker
├── .gitignore
└── README.md                          # Este arquivo
```

---

## 🧠 Decisões de Design

### Por que Clean Architecture?

- ✅ **Testabilidade**: Camada de domínio isolada, fácil de testar
- ✅ **Manutenibilidade**: Mudanças na infraestrutura não afetam o domínio
- ✅ **Escalabilidade**: Fácil adicionar novos casos de uso
- ✅ **Independência de frameworks**: Domínio não depende do Spring

### Por que Locks Pessimistas?

Cenário de **race condition**:

```
T1: Ler saldo (R$ 100)      T2: Ler saldo (R$ 100)
T1: Validar transferência    T2: Validar transferência
T1: Subtrair R$ 80           T2: Subtrair R$ 60
T1: Salvar saldo (R$ 20)     T2: Salvar saldo (R$ 40) ❌ ERRO!
```

**Solução**: Lock pessimista garante acesso exclusivo:

```java
@Lock(LockModeType.PESSIMISTIC_WRITE)
Wallet findByUserIdForUpdate(Long userId);
```

### Por que PostgreSQL?

- ✅ ACID completo
- ✅ Locks robustos
- ✅ Performance em transações concorrentes
- ✅ Open source e maduro

---

## 📧 Contato

**Italo Santiago**

- LinkedIn: [italosantiago](https://linkedin.com/in/italo-santiago)
- Email: italosantiagoo22@gmail.com

---
