# API de Cadastro de Veículos

## Descrição

API REST para gerenciamento de cadastro de veículos, permitindo operações completas de CRUD (Create, Read, Update, Delete) com paginação e validação de dados.

## Tecnologias Utilizadas

| Tecnologia | Versão | Descrição |
|------------|--------|-----------|
| Java | 21 | Linguagem de programação |
| Spring Boot | 3.5.14 | Framework principal |
| Spring Data JPA | - | Persistência de dados |
| Hibernate | 6.6.x | ORM |
| H2 Database | 2.3.x | Banco de dados in-memory |
| Flyway | - | Migrações de banco de dados |
| MapStruct | 1.5.5.Final | Mapeamento DTO/Entity |
| SpringDoc OpenAPI | 2.3.0 | Documentação automática |
| Jakarta Bean Validation | - | Validação de dados |

## Arquitetura

A API segue uma arquitetura em camadas com separação de responsabilidades:

```
src/main/java/com/veiculos/
├── web/                    # Camada de presentation
│   ├── controller/         # Controllers REST
│   ├── config/             # Configurações (Swagger, Exceções)
│   └── dto/                # Data Transfer Objects
├── application/            # Camada de aplicação
│   ├── service/            # Lógica de negócio
│   └── mapper/             # Mapeamento DTO/Entity
├── domain/                 # Camada de domínio
│   ├── model/              # Entidades e Enums
│   └── repository/         # Interfaces de repositório
└── infra/                  # Camada de infraestrutura
    └── config/             # Configurações globais
```

## Como Executar o Projeto

### Pré-requisitos

- Java 17 ou superior instalado
- Maven 3.8+ instalado

### Compilação

```bash
# Compilar o projeto
./mvnw clean compile

# Executar os testes
./mvnw test
```

### Execução

```bash
# Iniciar a aplicação
./mvnw spring-boot:run
```

A aplicação akan iniciar na porta **8080**.

## Acessos

| Serviço | URL | Descrição |
|---------|-----|-----------|
| Swagger UI | http://localhost:8080/swagger-ui.html | Interface visual da documentação |
| OpenAPI JSON | http://localhost:8080/api-docs | Especificação OpenAPI 3.0 |
| H2 Console | http://localhost:8080/h2-console | Console de administração do H2 |

### Configurações do H2 Console

- **JDBC URL**: `jdbc:h2:mem:veiculosdb`
- **Username**: `sa`
- **Password**: (vazio)

## Endpoints da API

### 1. Criar Veículo

**Endpoint**: `POST /api/veiculos`

**Descrição**: Cadastra um novo veículo no sistema.

**Requisição**:
```json
{
  "descricao": "Carro novo",
  "marca": "TOYOTA",
  "modelo": "Corolla",
  "opcionais": "Ar condicionado, Vidro elétrico",
  "valor": 120000
}
```

**Resposta (201 Created)**:
```json
{
  "id": 1,
  "descricao": "Carro novo",
  "marca": "TOYOTA",
  "modelo": "Corolla",
  "opcionais": "Ar condicionado, Vidro elétrico",
  "valor": 120000
}
```

---

### 2. Atualizar Veículo

**Endpoint**: `PUT /api/veiculos/{id}`

**Descrição**: Atualiza os dados de um veículo existente.

**Parâmetros**:
- `id` (path): ID do veículo a ser atualizado

**Requisição**:
```json
{
  "descricao": "Carro usado",
  "marca": "HONDA",
  "modelo": "Civic",
  "opcionais": "Vidros elétricos",
  "valor": 80000
}
```

**Resposta (200 OK)**:
```json
{
  "id": 1,
  "descricao": "Carro usado",
  "marca": "HONDA",
  "modelo": "Civic",
  "opcionais": "Vidros elétricos",
  "valor": 80000
}
```

---

### 3. Listar Veículos

**Endpoint**: `GET /api/veiculos`

**Descrição**: Lista todos os veículos com paginação.

**Parâmetros de Query**:
- `page` (opcional): Número da página (padrão: 0)
- `size` (opcional): Tamanho da página (padrão: 20)
- `sort` (opcional): Ordenação (ex: `descricao,asc`)

**Resposta (200 OK)**:
```json
{
  "content": [
    {
      "id": 1,
      "descricao": "Carro novo",
      "marca": "TOYOTA",
      "modelo": "Corolla",
      "opcionais": "Ar condicionado",
      "valor": 120000
    }
  ],
  "page": 0,
  "size": 20,
  "totalElements": 1,
  "totalPages": 1,
  "first": true,
  "last": true
}
```

---

### 4. Buscar Veículo por ID

**Endpoint**: `GET /api/veiculos/{id}`

**Descrição**: Retorna os dados de um veículo específico.

**Parâmetros**:
- `id` (path): ID do veículo

**Resposta (200 OK)**:
```json
{
  "id": 1,
  "descricao": "Carro novo",
  "marca": "TOYOTA",
  "modelo": "Corolla",
  "opcionais": "Ar condicionado",
  "valor": 120000
}
```

**Resposta (404 Not Found)**:
```json
{
  "timestamp": "2026-04-24T14:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Veículo não encontrado com id: 999"
}
```

---

### 5. Excluir Veículo

**Endpoint**: `DELETE /api/veiculos/{id}`

**Descrição**: Remove um veículo do sistema.

**Parâmetros**:
- `id` (path): ID do veículo a ser excluído

**Resposta (204 No Content)**: Sem corpo de resposta.

---

## Modelos de Dados

### VeiculoRequestDTO

Objeto utilizado para criar ou atualizar um veículo.

| Campo | Tipo | Obrigatório | Descrição |
|-------|------|-------------|-----------|
| `descricao` | String | Sim | Descrição do veículo |
| `marca` | Enum (Marca) | Sim | Marca do veículo |
| `modelo` | String | Sim | Modelo do veículo |
| `opcionais` | String | Não | Lista de opcionais |
| `valor` | BigDecimal | Sim | Valor do veículo |

### VeiculoResponseDTO

Objeto retornado nas operações de consulta.

| Campo | Tipo | Descrição |
|-------|------|-----------|
| `id` | Long | ID único do veículo |
| `descricao` | String | Descrição do veículo |
| `marca` | Enum (Marca) | Marca do veículo |
| `modelo` | String | Modelo do veículo |
| `opcionais` | String | Lista de opcionais |
| `valor` | BigDecimal | Valor do veículo |

### PageResponseDTO

Objeto de resposta para listagens paginadas.

| Campo | Tipo | Descrição |
|-------|------|-----------|
| `content` | List<T> | Lista de elementos da página |
| `page` | Integer | Número da página atual |
| `size` | Integer | Tamanho da página |
| `totalElements` | Long | Total de elementos |
| `totalPages` | Integer | Total de páginas |
| `first` | Boolean | É a primeira página? |
| `last` | Boolean | É a última página? |

### Enum Marca

Marcas de veículos disponíveis:

```java
TOYOTA, HONDA, FORD, CHEVROLET, VOLKSWAGEN, BMW, MERCEDES, OUTROS
```

---

## Validações

A API utiliza Jakarta Bean Validation para validar os dados de entrada.

### Erros de Validação (HTTP 400)

**Campos obrigatórios não preenchidos**:
```json
{
  "timestamp": "2026-04-24T14:30:00",
  "status": 400,
  "error": "Validation Failed",
  "errors": {
    "descricao": "Descrição é obrigatória",
    "marca": "Marca é obrigatória",
    "modelo": "Modelo é obrigatório",
    "valor": "Valor é obrigatório"
  }
}
```

**Valor negativo ou zero**:
```json
{
  "timestamp": "2026-04-24T14:30:00",
  "status": 400,
  "error": "Validation Failed",
  "errors": {
    "valor": "Valor deve ser positivo"
  }
}
```

**JSON inválido**:
```json
{
  "timestamp": "2026-04-24T14:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "JSON inválido: ..."
}
```

---

## Códigos de Resposta HTTP

| Código | Descrição |
|--------|-----------|
| 200 | OK - Operação realizada com sucesso |
| 201 | Created - Recurso criado com sucesso |
| 204 | No Content - Recurso excluído com sucesso |
| 400 | Bad Request - Erro de validação ou JSON inválido |
| 404 | Not Found - Recurso não encontrado |
| 500 | Internal Server Error - Erro interno do servidor |

---

## Collection para testes

Uma collection para Postman/Insomnia está disponível no arquivo `veiculos-api.postman_collection.json` na raiz do projeto.

Para importar no Postman:
1. Abra o Postman
2. Vá em **File > Import**
3. Selecione o arquivo `veiculos-api.postman_collection.json`

---

## Executando sem Maven Wrapper

Se preferir executar sem o Maven Wrapper:

```bash
# Compilar
mvn clean compile

# Executar
mvn spring-boot:run
```

---

## Estrutura do Banco de Dados

A tabela `veiculos` é criada automaticamente via Flyway:

```sql
CREATE TABLE veiculos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    descricao VARCHAR(255) NOT NULL,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(255) NOT NULL,
    opcionais TEXT,
    valor DECIMAL(19, 2) NOT NULL
);
```

---

## Licença

Este projeto é para fins de demonstração e teste.