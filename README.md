
# FlowMatrix Identity Service

Identity management microservice for the FlowMatrix platform, built using Spring Boot and Java 21.

## Features

- User registration
- User login
- User management
- User profile updates
- JWT-based authentication
- Password encryption using BCrypt
- Spring Security integration
- Request validation
- Global exception handling
- MySQL database integration

## Technology Stack

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- MySQL
- JWT
- Maven

## Service Configuration

| Property | Value |
|---|---|
| Service Name | Identity Service |
| Port | 8082 |
| Database | flowmatrix_identity |

## Running Locally

### Prerequisites

- Java 21
- Maven
- MySQL

### Create Database

```sql
CREATE DATABASE flowmatrix_identity;
```

### Configure Application

Configure your local database credentials in:

`src/main/resources/application.properties`

Never commit this file or expose passwords and secret keys.

### Build and Test

```bash
mvn clean test
```

### Run the Service

```bash
mvn spring-boot:run
```

The service runs at:

`http://localhost:8082`

## Project Structure

```text
com.flowmatrix.identity
├── config
├── controller
├── dto
├── entity
├── exception
├── repository
└── service
```

## Part of FlowMatrix

This service is part of the FlowMatrix microservices-based project management platform.