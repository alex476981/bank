# Bank Management System

A backend banking system built with Spring Boot.

This project provides RESTful APIs for managing bank accounts, including account creation, account inquiry, deposit, and withdrawal operations.

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- RESTful API

## Project Architecture

This project follows a layered architecture:

```
Controller
    ↓
Service
    ↓
Repository
    ↓
Database (MySQL)
```

### Layer Description

- Controller: Handles HTTP requests and API responses
- Service: Contains business logic
- Repository: Handles database operations using JPA
- Entity: Represents database tables
- DTO: Transfers data between layers
- Mapper: Converts Entity and DTO objects

## Features

- Create bank account
- Retrieve account information
- Deposit money
- Withdraw money

## API Endpoints

### Create Account

```
POST /api/accounts
```

### Get Account

```
GET /api/accounts/{id}
```

### Deposit

```
PUT /api/accounts/{id}/deposit
```

Request Body:

```json
{
    "amount": 1000
}
```

### Withdraw

```
PUT /api/accounts/{id}/withdraw
```

Request Body:

```json
{
    "amount": 500
}
```

## Database

Database: MySQL

This project uses Spring Data JPA and Hibernate for ORM mapping between Java objects and database tables.

Example:

```
Account Entity
        ↓
   Hibernate / JPA
        ↓
      MySQL
```

## How to Run

### 1. Clone Repository

```bash
git clone https://github.com/alex476981/bank.git
```

### 2. Configure Database

Update database settings in:

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/banking
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Run Application

```bash
mvn spring-boot:run
```

## Future Improvements

- Add Spring Security JWT authentication
- Add transaction history
- Add global exception handling
- Add unit tests
