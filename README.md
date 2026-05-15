# Fahad's Knowledge — Library Management System

Java library management system. Spring Boot backend + JavaFX desktop client.

## Stack

- **Backend**: Spring Boot 3.2, Java 17, Spring Security + JWT, Spring Data JPA, Flyway
- **DB**: MySQL 8
- **Client**: JavaFX 21 desktop
- **Build**: Maven (wrapper)

## Prerequisites

- Java 17 (`brew install openjdk@17`)
- MySQL 8 running on `localhost:3306` with root password `1-8`
- DB `library_db` (auto-created on startup)

## Run backend

```bash
cd backend
./mvnw spring-boot:run
```

API base: `http://localhost:8080/api`
Swagger UI: `http://localhost:8080/api/swagger-ui.html`

## Run JavaFX client

```bash
cd client
./mvnw javafx:run
```

## Default admin

After first migration:
- username: `admin`
- password: `admin123` (change immediately)

## Features

See feature list in project plan: book/member/loan/fine/reservation mgmt, JWT auth, role-based access (Admin/Librarian/Member), reports, audit log.

## Layout

```
backend/   Spring Boot REST API
client/    JavaFX desktop app
```
