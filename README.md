# Gestión de Empleados API

REST API for employee management built with Spring Boot 3.5 and Java 21.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.5.11 |
| Persistence | Spring Data JPA + Hibernate |
| Database | H2 (in-memory) |
| Security | Spring Security + JWT |
| Documentation | Swagger / OpenAPI 3 |
| Build | Maven |
| Testing | JUnit 5 + Mockito |

---

## Architecture

The project follows a standard **layered architecture**:

```
Controller  →  Service  →  Repository  →  Database
(HTTP)         (Logic)      (Data)
```

```
src/main/java/com/proyecto/gestionempleados/
├── controller/       # HTTP endpoints
├── service/          # Business logic (interface + implementation)
├── repository/       # JPA data access
├── model/            # JPA entities
├── dto/              # Request and response DTOs (Java Records)
├── exception/        # Custom exceptions and global handler
├── security/         # JWT filter, utilities and Spring Security config
└── config/           # CORS and Swagger configuration
```

---

## Getting Started

### Prerequisites

- Java 21
- Maven 3.x (or use the included Maven Wrapper)

### Run the application

```bash
./mvnw spring-boot:run
```

The API will start at `http://localhost:8080`.

On startup, the database is automatically populated with 10 sample employees from `data.sql`.

---

## Authentication

The API uses **JWT (JSON Web Token)** authentication.

### Login

```
POST /api/v1/auth/login
```

```json
{
  "username": "admin",
  "password": "admin123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "username": "admin",
  "role": "ROLE_ADMIN"
}
```

Include the token in subsequent requests:
```
Authorization: Bearer <token>
```

### Available users

| Username | Password | Role | Permissions |
|---|---|---|---|
| admin | admin123 | ROLE_ADMIN | Full access (GET, POST, PUT, DELETE) |
| user | user123 | ROLE_USER | Read only (GET) |

---

## API Endpoints

### Authentication
| Method | Endpoint | Description | Auth required |
|---|---|---|---|
| POST | `/api/v1/auth/login` | Login and get JWT token | No |

### Employees
| Method | Endpoint | Description | Role required |
|---|---|---|---|
| GET | `/api/v1/empleados` | Get all employees | ROLE_USER |
| GET | `/api/v1/empleados/{id}` | Get employee by ID | ROLE_USER |
| GET | `/api/v1/empleados/paginado` | Get paginated employees with optional filters | ROLE_USER |
| POST | `/api/v1/empleados` | Create new employee | ROLE_ADMIN |
| PUT | `/api/v1/empleados/{id}` | Update employee | ROLE_ADMIN |
| DELETE | `/api/v1/empleados/{id}` | Delete employee | ROLE_ADMIN |

### Paginated endpoint parameters

| Parameter | Type | Default | Description |
|---|---|---|---|
| `page` | int | 0 | Page number (0-based) |
| `size` | int | 5 | Page size |
| `sortBy` | string | apellidos | Field to sort by |
| `departamento` | string | - | Optional department filter |

**Example:**
```
GET /api/v1/empleados/paginado?departamento=Desarrollo&page=0&size=5
```

---

## API Documentation

Interactive Swagger UI available at:
```
http://localhost:8080/swagger-ui/index.html
```

OpenAPI JSON spec:
```
http://localhost:8080/v3/api-docs
```

---

## H2 Console

In-memory database console available at:
```
http://localhost:8080/h2-console
```

| Field | Value |
|---|---|
| JDBC URL | `jdbc:h2:mem:empleadosdb` |
| Username | `sa` |
| Password | *(empty)* |

---

## Running Tests

```bash
./mvnw test
```

    Unit tests cover the service layer using JUnit 5 and Mockito.

---

## Git Workflow

This project follows a simplified **Git Flow**:

```
main          ← stable, production-ready code
  └── develop ← feature integration
        └── feature/* ← one branch per feature
```

Commits follow the **Conventional Commits** standard:
```
feat: add paginated employees endpoint
fix: correct null check in EmpleadoService
chore: configure H2 datasource
refactor: remove Lombok, use explicit accessors
test: add unit tests for EmpleadoServiceImpl
```
