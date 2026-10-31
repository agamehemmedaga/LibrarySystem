# 📚 Library Management System

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5-brightgreen?style=for-the-badge)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue?style=for-the-badge)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge)
![Gradle](https://img.shields.io/badge/Gradle-Build-02303A?style=for-the-badge)

A RESTful backend application for managing a library's book collection, built with Java and Spring Boot. It provides full CRUD operations, stores data in PostgreSQL, and runs in Docker containers.

## 🚀 Features

- Add, list, update and delete books through a REST API
- Layered architecture: Controller → Service → Repository
- DTOs separate the API contract from the database entity
- PostgreSQL persistence with Spring Data JPA (Hibernate)
- One-command setup with Docker Compose

## 🛠️ Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot 3.5 (Spring Web, Spring Data JPA)
- **Database:** PostgreSQL 16
- **Containerization:** Docker & Docker Compose (multi-stage build)
- **Build Tool:** Gradle
- **Other:** Lombok

## ⚙️ Getting Started

### Prerequisites

- [Docker Desktop](https://www.docker.com/products/docker-desktop/) (or Docker Engine + Docker Compose)

### Option 1: Run everything with Docker

```bash
git clone https://github.com/agamehemmedaga/LibrarySystem.git
cd LibrarySystem
docker compose up --build
```

The API will be available at `http://localhost:8080/api/library`.

### Option 2: Run from an IDE (e.g. IntelliJ IDEA)

Requires JDK 21.

```bash
docker compose up -d db
```

Then run `LibrarySystemApplication`. The app connects to the database on `localhost:5433` by default.

### Configuration

Database settings can be overridden with environment variables:

| Variable | Default |
|----------|---------|
| `DB_URL` | `jdbc:postgresql://localhost:5433/library_db` |
| `DB_USERNAME` | `Library_db` |
| `DB_PASSWORD` | `db_1212` |

> The default credentials are for local development only.

## 📡 API Endpoints

Base path: `/api/library`

| Method | Endpoint | Description | Success |
|--------|----------|-------------|---------|
| POST | `/api/library` | Add a new book | 201 Created |
| GET | `/api/library` | Get all books | 200 OK |
| PUT | `/api/library/{id}` | Update a book | 200 OK |
| DELETE | `/api/library/{id}` | Delete a book | 204 No Content |

### Request body (POST / PUT)

```json
{
  "name": "Example Book",
  "author": "Example Author",
  "libraryEnum": "COMEDY"
}
```

`libraryEnum` is the book category: `ROMANTC`, `COMEDY` or `DEDEKTIV`.

### Example

```bash
curl -X POST http://localhost:8080/api/library \
  -H "Content-Type: application/json" \
  -d '{"name": "Example Book", "author": "Example Author", "libraryEnum": "COMEDY"}'

curl http://localhost:8080/api/library
```

## 📁 Project Structure

```
src/main/java/az/librarysystem/
├── Controller/   REST endpoints
├── Service/      Service interface
├── Impl/         Service implementation
├── Repository/   Spring Data JPA repository
├── Entity/       JPA entity
├── Dto/          Request and response objects
└── Enum/         Book category enum
```

## 👤 Author

**Aga** - Java Backend Developer
GitHub: [agamehemmedaga](https://github.com/agamehemmedaga)
