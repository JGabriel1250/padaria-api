@'
# Padaria API

API RESTful em desenvolvimento com **Java**, **Spring Boot** e **JPA/Hibernate** para gerenciamento de uma padaria (categorias, produtos com controle de estoque e pedidos), aplicando arquitetura em camadas e mapeamento objeto-relacional com chave composta.

> **Status do projeto:** Em desenvolvimento — entidades, repositories e services concluídos. Próximos passos: camada `resource` (controllers REST), *database seeding* (`TestConfig`), tratamento global de exceções e deploy.

---

## Tecnologias Utilizadas

- **Linguagem:** Java 25
- **Framework:** Spring Boot 4.2.1 (`spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa`)
- **ORM:** Hibernate
- **Gerenciador de Dependências:** Maven
- **Bancos de Dados:**
  - **H2 Database** (perfil `test` em memória com console web)
  - **PostgreSQL** (perfil `prod` preparado via variáveis de ambiente)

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
        +total() Double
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

## Endpoints Planejados (v1)

| Recurso | Método | Rota | Descrição |
| :--- | :--- | :--- | :--- |
| Categorias | `GET` | `/categories` e `/categories/{id}` | Lista ou busca categorias por ID |
| Produtos | `GET` | `/products` e `/products/{id}` | Lista ou busca produtos e seu saldo em estoque |
| Pedidos | `GET` | `/orders` e `/orders/{id}` | Consulta pedidos com itens, status e valor total |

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

2. Execute a aplicação com o perfil `test` ativo (padrão no `application.properties`):
   ```bash
   ./mvnw spring-boot:run
   ```
   *(No Windows, use `mvnw.cmd spring-boot:run`.)*

3. Acesse o console do banco H2:
   - **URL:** `http://localhost:8080/h2-console`
   - **JDBC URL:** `jdbc:h2:mem:padariadb`
   - **User Name:** `sa`
   - **Password:** *(em branco)*
'@ | Set-Content -Path README.md -Encoding UTF8
