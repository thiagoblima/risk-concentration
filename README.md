# Risk Concentration - Sistema de Controle de Risco de Concentração

Sistema de empréstimos com controle de risco de concentração geográfica, desenvolvido com arquitetura hexagonal (Ports & Adapters).

## Tecnologias

- **Java 21**
- **Quarkus 3.32.1** (Supersonic Subatomic Java Framework)
- **Hibernate Reactive with Panache**
- **PostgreSQL** (Reactive Driver)
- **Flyway** (Database Migrations)
- **MapStruct** (Object Mapping)
- **Lombok** (Boilerplate Reduction)
- **OpenTelemetry** (Observability)
- **Docker Compose** (Postgres + Kafka + Jaeger)

## Arquitetura

### Hexagonal (Ports & Adapters)

```
com.company.risk/
├── domain/                          # Núcleo - Modelo de Domínio + Ports + Regras
│   ├── model/                       # Entidades e Value Objects
│   │   ├── Loan.java                # Entidade de domínio
│   │   ├── LoanEntity.java          # Entidade JPA (Hibernate Reactive)
│   │   ├── Uf.java                  # Enum estados brasileiros
│   │   ├── Money.java               # Value Object para valores monetários
│   │   └── PortfolioSnapshot.java   # Snapshot da carteira
│   ├── policy/                      # Políticas de negócio
│   │   ├── ConcentrationPolicy.java # Interface
│   │   └── DefaultConcentrationPolicy.java # Implementação (10% geral, 20% SP)
│   └── port/                        # Portas (Interfaces)
│       ├── inbound/                 # Portas de entrada (use cases)
│       │   ├── CreateLoanUseCase.java
│       │   └── exception/           # Exceções de negócio
│       │       └── ConcentrationLimitExceededException.java
│       └── outbound/                # Portas de saída (repositórios, queries)
│           ├── LoanRepository.java
│           └── PortfolioQuery.java
│
├── application/                     # Lógica de Negócio (Implementações)
│   ├── model/                       # Modelos de aplicação (DTOs)
│   │   ├── CreateLoanCommand.java
│   │   └── LoanResult.java
│   ├── mapper/                      # Mapeadores Application ↔ Domain
│   │   └── LoanApplicationMapper.java # MapStruct
│   └── service/                     # Services (implementação dos use cases)
│       ├── CreateLoanService.java   # Implementa CreateLoanUseCase
│       └── ConcentrationValidator.java # Validador de regras
│
└── infrastructure/                  # Adapters (Implementações)
    └── adapters/
        ├── inbound/                 # Adapters de entrada
        │   ├── rest/
        │   │   ├── LoanResource.java # REST API
        │   │   ├── ConcentrationExceptionMapper.java
        │   │   ├── dto/             # DTOs REST
        │   │   │   ├── CreateLoanRequest.java
        │   │   │   ├── LoanResponse.java
        │   │   │   └── ErrorResponse.java
        │   │   └── mapper/          # Mapeadores REST ↔ Application
        │   │       └── LoanMapper.java # MapStruct
        │   └── exception/           # Exception Handlers
        │       ├── GlobalExceptionHandler.java
        │       └── RestExceptionHandler.java
        └── outbound/                # Adapters de saída
            └── persistence/
                ├── LoanRepositoryAdapter.java # Implementa LoanRepository
                ├── PortfolioQueryAdapter.java # Implementa PortfolioQuery
                └── mapper/          # Mapeadores Domain ↔ Entity
                    └── LoanEntityMapper.java # MapStruct
```

## Regras de Negócio

### Concentração Geográfica

- **Limite padrão**: 10% do valor total emprestado por estado (UF)
- **Exceção São Paulo (SP)**: até 20% do valor total
- **Bootstrap**: Primeiro empréstimo sempre permitido (carteira vazia)

### Validação

Antes de criar um empréstimo, o sistema:
1. Obtém snapshot da carteira atual (total geral + total por UF)
2. Calcula o novo total após o empréstimo
3. Calcula a concentração da UF: `(ufTotal + novoValor) / (totalGeral + novoValor)`
4. Compara com o limite da política
5. Rejeita se exceder o limite

## API REST

### Criar Empréstimo

**POST** `/loans`

**Request:**
```json
{
  "amount": 1500.00,
  "uf": "SP"
}
```

**Response 201 (Sucesso):**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "amount": 1500.00,
  "uf": "SP",
  "createdAt": "2024-03-02T10:30:00"
}
```

**Response 422 (Regra Violada):**
```json
{
  "error": "CONCENTRATION_LIMIT_EXCEEDED",
  "message": "State RJ would exceed concentration limit of 10%. Current ratio would be 15.50%"
}
```

**Response 400 (Validação):**
- Amount negativo ou zero
- UF inválida ou ausente

## Setup e Execução

### 1. Subir Infraestrutura (Docker)

```bash
docker-compose up -d
```

Isso iniciará:
- **PostgreSQL** na porta 5432
- **Kafka** na porta 9092
- **Kafka UI** na porta 8090 (http://localhost:8090)
- **Jaeger** na porta 16686 (http://localhost:16686)

### 2. Configurar Variáveis de Ambiente

Edite o arquivo `.env` se necessário:

```properties
POSTGRES_DB=risk_db
POSTGRES_USER=risk_user
POSTGRES_PASSWORD=risk_pass
POSTGRES_HOST=localhost
POSTGRES_PORT=5432
```

### 3. Executar Aplicação

**Usando o script (recomendado):**
```bash
./run-init.sh
```

O script irá:
- Carregar variáveis do `.env`
- Verificar e subir containers Docker se necessário
- Iniciar a aplicação em modo dev

**Modo Dev (manual):****
```bash
./mvnw quarkus:dev
```

A aplicação estará disponível em: http://localhost:8082

**Dev UI:** http://localhost:8082/q/dev/

### 4. Testar API

```bash
# Criar primeiro empréstimo (SP - 10000)
curl -X POST http://localhost:8082/loans \
  -H "Content-Type: application/json" \
  -d '{"amount": 10000.00, "uf": "SP"}'

# Criar segundo empréstimo (RJ - 1000) - OK (10%)
curl -X POST http://localhost:8082/loans \
  -H "Content-Type: application/json" \
  -d '{"amount": 1000.00, "uf": "RJ"}'

# Tentar criar empréstimo que viola (RJ - 5000) - ERRO
curl -X POST http://localhost:8082/loans \
  -H "Content-Type: application/json" \
  -d '{"amount": 5000.00, "uf": "RJ"}'
```

## Decisões Técnicas

### 1. Arquitetura Hexagonal

**Por quê?**
- Separação clara entre domínio (regras) e infraestrutura
- Facilita testes unitários do domínio sem dependências externas
- Permite trocar adapters (ex: mudar de Postgres para outro DB) sem afetar o núcleo
- Evolução das regras de negócio isolada

### 2. Hibernate Reactive + Panache

**Por quê?**
- Performance: I/O não-bloqueante para operações de banco
- Escalabilidade: melhor uso de threads
- Simplicidade: Panache reduz boilerplate
- Quarkus native: otimizado para reactive

### 3. PostgreSQL

**Por quê?**
- Confiabilidade e maturidade
- Suporte a transações ACID
- Queries agregadas eficientes (SUM, GROUP BY)
- Preparado para produção

### 4. Flyway Migrations

**Por quê?**
- Versionamento de schema do banco
- Controle de mudanças estruturais
- Rastreabilidade e auditoria
- Facilita deploy em múltiplos ambientes
- Seed data para testes

**Convenção de nomenclatura:**
- `V1__create_loans_table.sql` - Criação de tabelas
- `V2__seed_initial_loans.sql` - Dados iniciais
- `V3__add_column_name.sql` - Alterações estruturais

**IMPORTANTE:** Requer `quarkus-config-yaml` para reconhecer `application.yml`

### 5. MapStruct + Lombok

**Por quê?**
- MapStruct: Mapeamento type-safe em compile-time
- Lombok: Reduz boilerplate (@Data, @Builder, etc)
- Performance: Sem reflexão em runtime
- Manutenção: Erros detectados na compilação

### 6. Política de Bootstrap

**Premissa adotada:** Primeiro empréstimo sempre permitido (carteira vazia).

**Justificativa:**
- Sem essa regra, seria impossível iniciar a operação
- Alternativa seria definir um threshold mínimo (ex: primeiros 10 empréstimos)
- Decisão pragmática e fácil de evoluir

## Trade-offs e Limitações

### 1. Concorrência

**Problema:** Dois empréstimos simultâneos podem passar na validação lendo o mesmo snapshot e, após persistirem, ultrapassar o limite.

**Soluções possíveis:**
- **Transação serializável** (custo de performance)
- **Lock pessimista por UF** (mais granular)
- **Tabela de agregados** com update atômico
- **Compensação eventual** (rejeitar depois - não recomendado para crédito)

**Decisão atual:** Aceito para MVP. Em produção, implementaria lock por UF.

### 2. Performance de Queries

**Atual:** Query agregada em tempo real (`SUM(amount) GROUP BY uf`)

**Evolução:**
- Tabela materializada de agregados
- Cache Redis do snapshot
- Event sourcing com projeções

### 3. Auditoria

**Fora do escopo atual**, mas essencial para produção:
- Log de todas tentativas (aceitas e rejeitadas)
- Histórico de mudanças de política
- Rastreabilidade completa

## Evolução Futura (Extra)

### Regras Dinâmicas

**Cenário:** Limites mudam ao longo do tempo, por produto, por região.

**Solução proposta:**

1. **Versionamento de Políticas**
```java
interface ConcentrationPolicy {
    BigDecimal getLimitFor(Uf uf, LocalDate date, ProductType product);
}
```

2. **Configuração Externalizada**
- Políticas em banco de dados
- Versionamento temporal
- Aplicação da política vigente na data

3. **Dimensões Múltiplas**
```java
record PolicyDimension(
    DimensionType type,  // UF, REGION, PRODUCT
    String value,
    BigDecimal limit
)
```

4. **Rule Engine**
- Lista de regras aplicadas em cadeia
- Priorização de regras
- Composição de validações

### Exemplo de Implementação

```java
@ApplicationScoped
public class DynamicConcentrationPolicy implements ConcentrationPolicy {
    
    @Inject
    PolicyRepository policyRepository;
    
    @Override
    public BigDecimal getLimitFor(Uf uf, LocalDate date) {
        return policyRepository
            .findActivePolicy(date)
            .getLimitFor(uf);
    }
}
```

## Premissas Consideradas

1. **Carteira vazia**: Primeiro empréstimo sempre permitido
2. **Cálculo em tempo real**: Snapshot calculado a cada requisição
3. **Validação síncrona**: Bloqueio até confirmação
4. **Sem autenticação**: Fora do escopo
5. **Sem eventos**: Persistência direta (pode evoluir para event-driven)

## O que Faria Diferente com Mais Tempo

1. **Testes automatizados completos** (unitários + integração + contrato)
2. **Observabilidade**: Métricas (Micrometer), traces (OpenTelemetry), logs estruturados
3. **Resiliência**: Circuit breaker, retry, timeout
4. **Cache distribuído**: Redis para snapshot
5. **Event-driven**: Kafka para eventos de domínio (LoanCreated, ConcentrationLimitViolated)
6. **API assíncrona**: Aceitar requisição e processar async
7. **Documentação OpenAPI**: Swagger/OpenAPI spec
8. **CI/CD**: Pipeline completo
9. **Monitoramento**: Dashboards de concentração em tempo real

## Problemas Resolvidos Durante o Desenvolvimento

### 1. Quarkus não reconhecia application.yml
**Problema:** `Unrecognized configuration file application.yml`

**Solução:** Adicionar dependência `quarkus-config-yaml` no pom.xml

```xml
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-config-yaml</artifactId>
</dependency>
```

### 2. Flyway com Hibernate Reactive
**Problema:** Flyway requer JDBC, Hibernate Reactive usa driver reativo

**Solução:** Manter ambos drivers:
- `quarkus-reactive-pg-client` para Hibernate Reactive
- `quarkus-jdbc-postgresql` para Flyway migrations

### 3. MapStruct com Lombok
**Problema:** Ordem de processamento dos annotation processors

**Solução:** Lombok antes de MapStruct no pom.xml:
```xml
<annotationProcessorPaths>
    <path>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
    </path>
    <path>
        <groupId>org.mapstruct</groupId>
        <artifactId>mapstruct-processor</artifactId>
    </path>
</annotationProcessorPaths>
```

## Comandos Úteisetry), logs estruturados
3. **Resiliência**: Circuit breaker, retry, timeout
4. **Cache distribuído**: Redis para snapshot
5. **Event-driven**: Kafka para eventos de domínio (LoanCreated, ConcentrationLimitViolated)
6. **API assíncrona**: Aceitar requisição e processar async
7. **Documentação OpenAPI**: Swagger/OpenAPI spec
8. **CI/CD**: Pipeline completo
9. **Migrations**: Flyway para versionamento de schema
10. **Monitoramento**: Dashboards de concentração em tempo real

## Comandos Úteis

```bash
# Compilar
./mvnw clean package

# Executar testes
./mvnw test

# Build nativo
./mvnw package -Dnative

# Parar containers
docker-compose down

# Limpar volumes
docker-compose down -v
```

## Contato

Desenvolvido como case técnico para controle de risco de concentração geográfica em empréstimos.
