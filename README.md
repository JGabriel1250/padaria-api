# Padaria API

API RESTful desenvolvida em **Java**, **Spring Boot** e **JPA/Hibernate** para gerenciamento de uma padaria (categorias, produtos com controle de estoque e pedidos), aplicando arquitetura em camadas, mapeamento objeto-relacional com chave composta e tratamento global de exceções.

> **Status do projeto:** **v1 concluída** (leitura de categorias, produtos e pedidos com *database seeding* automático no perfil `test` e tratamento padronizado de erros `404`). Próximos passos planejados: operações de escrita (`POST`, `PUT`, `DELETE`), validações de estoque e deploy.

---

## Tecnologias Utilizadas

- **Linguagem:** Java 25
- **Framework:** Spring Boot 4.2.1 (`spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa`)
- **ORM:** Hibernate
- **Gerenciador de Dependências:** Maven
- **Bancos de Dados:**
  - **H2 Database** (perfil `test` em memória com *database seeding* automático via `TestConfig`)
  - **PostgreSQL** (perfil `prod` preparado via variáveis de ambiente)
- **Servidor Embutido:** Apache Tomcat

---

## Arquitetura em Camadas

A aplicação segue o padrão de arquitetura em camadas lógicas para desacoplar responsabilidades:

```mermaid
flowchart TD
    Client([Navegador / Postman]) --> Resource[Resource Layer - REST Controllers]
    Resource --> Service[Service Layer - Regras de Negócio]
    Service --> Repository[Data Access Layer - Spring Data JPA Repositories]
    Repository --> DB[(Banco de Dados - H2 / PostgreSQL)]
    Entity[Domain Model / Entities] -.-> Resource
    Entity -.-> Service
    Entity -.-> Repository
```

---

## Modelo de Domínio (UML)

O modelo contempla relacionamentos **um-para-muitos** (`Category` ↔ `Product`), **enum com código explícito** (`OrderStatus`) e **associação com chave composta e atributos extras** (`OrderItem` / `OrderItemPK`).

```mermaid
classDiagram
    class Category {
        -Long id
        -String name
    }

    class Product {
        -Long id
        -String name
        -Double price
        -Integer stockQuantity
    }

    class Order {
        -Long id
        -Instant moment
        -Integer status
        +getTotal() Double
    }

    class OrderStatus {
        <<enumeration>>
        PENDING
        PREPARING
        READY
        DELIVERED
        CANCELED
    }

    class OrderItem {
        -Integer quantity
        -Double price
        +getSubTotal() Double
    }

    Category "1" -- "*" Product : category / products
    Order "1" -- "*" OrderItem : order / items
    Product "1" -- "*" OrderItem : product / items
    Order --> OrderStatus
```

---

## Endpoints Disponíveis (v1)

| Recurso | Método | Rota | Descrição | Status de Sucesso |
| :--- | :--- | :--- | :--- | :--- |
| Categorias | `GET` | `/categories` | Lista todas as categorias cadastradas | `200 OK` |
| Categorias | `GET` | `/categories/{id}` | Busca uma categoria específica por ID | `200 OK` |
| Produtos | `GET` | `/products` | Lista todos os produtos e seu saldo em estoque | `200 OK` |
| Produtos | `GET` | `/products/{id}` | Busca um produto específico por ID | `200 OK` |
| Pedidos | `GET` | `/orders` | Lista todos os pedidos com itens, status e valor total | `200 OK` |
| Pedidos | `GET` | `/orders/{id}` | Busca um pedido específico por ID | `200 OK` |

---

## Tratamento de Exceções

A API utiliza `@ControllerAdvice` (`ResourceExceptionHandler`) para interceptar falhas e retornar respostas JSON padronizadas (`StandardError` com `timestamp`, `status`, `error`, `message` e `path`):

- **`404 Not Found` (`ResourceNotFoundException`):** lançado nos services quando o ID solicitado não existe no banco de dados.

---

## Como Executar o Projeto

### Pré-requisitos
- **JDK 25** instalado
- **Maven** (ou uso do wrapper `./mvnw` / `mvnw.cmd` incluído no projeto)

### Passo a passo (perfil `test` com H2)

1. Clone o repositório:
   ```bash
   git clone [https://github.com/JGabriel1250/padaria-api.git](https://github.com/JGabriel1250/padaria-api.git)
   cd padaria-api
   ```

2. Execute a aplicação com o perfil `test` ativo (padrão no `application.properties`, já populando o banco automaticamente via `TestConfig`):
   ```bash
   ./mvnw spring-boot:run
   ```
   *(No Windows, use `mvnw.cmd spring-boot:run`.)*

3. Acesse os recursos:
   - **API Base:** `http://localhost:8080`
   - **Console do Banco H2:** `http://localhost:8080/h2-console`
     - **JDBC URL:** `jdbc:h2:mem:padariadb`
     - **User Name:** `sa`
     - **Password:** *(em branco)*
