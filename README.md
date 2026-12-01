# StayEase — PG & Rental Property Management System

StayEase is a backend REST API application designed to simplify PG and rental property management. It helps property owners manage properties, rooms, rental units, tenants, occupancies, invoices, and payments.

## Tech Stack

- Java 21
- Spring Boot 4
- Spring Data JPA / Hibernate
- Spring Security
- JWT Authentication
- MySQL
- Maven
- REST APIs
- Postman

## Features

- User registration and login
- JWT-based authentication
- Role-based access control
- Property management
- Room and rental unit management
- Tenant management
- Occupancy management
- Monthly invoice generation and tracking
- Partial and full payment management
- Owner dashboard and summary
- Centralized exception handling

## Application Architecture

The application follows a layered architecture:

Controller → Service → Repository → Database

The project is organized into feature-based packages, keeping related functionality together.

## Domain Flow

Property → Room → Rental Unit → Occupancy → Invoice → Payment

An occupancy connects a tenant to a rental unit. The agreed rent is captured for that occupancy, and invoices and payments are managed against it.

## Local Setup

### Prerequisites

- Java 21
- Maven
- MySQL

### 1. Clone the repository

```bash
git clone https://github.com/RupeshTandale/stayease.git
cd stayease
```

### 2. Create the MySQL database

```sql
CREATE DATABASE stayease_db;
```

### 3. Configure environment variables

Configure these variables in your IDE or terminal:

| Variable       | Description                     |
|----------------|---------------------------------| 
| `DB_URL`       | MySQL JDBC connection URL       |
| `DB_USERNAME`  | MySQL username                  |
| `DB_PASSWORD`  | MySQL password                  |
| `JWT_SECRET`   | Secret key used for JWT signing |

Example URL:

`jdbc:mysql://localhost:3306/stayease_db`

Use your own local values. Never commit actual credentials or JWT secrets.

### 4. Run the application

```bash
./mvnw spring-boot:run
```

The application runs on:

`http://localhost:8080`

## API Testing

Use Postman to test the REST APIs.

Typical workflow:

1. Register a user and log in.
2. Use the returned JWT token for authenticated requests.
3. Create a property.
4. Add rooms and rental units.
5. Register tenants.
6. Create occupancies.
7. Generate invoices.
8. Record payments.
9. View dashboard information.

## Security

- Password hashing with BCrypt.
- JWT-based authentication.
- Role-based authorization.
- Owner-scoped data access.
- Credentials supplied through environment variables.

## Future Improvements

- Automated tests for business workflows.
- Cloud deployment.
- API documentation and additional integration tests.
- Tenant-facing features and notifications.

---

**Project Status:** Backend MVP developed and tested locally. Some final exception-handling verification remains.