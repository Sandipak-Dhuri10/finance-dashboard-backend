# Finance Dashboard Backend

## 1. Overview

This project is a production-style backend system built using Spring Boot for managing financial records. It supports role-based access control, secure authentication using JWT, and provides analytical APIs for dashboard insights.

The system is designed with a clean layered architecture and focuses on maintainability, scalability, and correctness of business logic.

---

## 2. Features

- JWT-based authentication and authorization
- Role-based access control (VIEWER, ANALYST, ADMIN)
- User management (admin-controlled)
- Financial records management with soft delete
- Filtering, pagination, and search support
- Dashboard analytics:
    - Total income, expenses, and net balance
    - Category-wise aggregation
    - Monthly trends
    - Recent transactions
- Global exception handling with consistent error responses
- Input validation using Jakarta Validation
- Unit testing using JUnit and Mockito

---

## 3. Tech Stack

| Category       | Technology                     |
|---------------|------------------------------|
| Language      | Java 21                       |
| Framework     | Spring Boot                  |
| Security      | Spring Security + JWT        |
| Database      | PostgreSQL                   |
| ORM           | Spring Data JPA (Hibernate)  |
| Build Tool    | Maven                        |
| Testing       | JUnit 5, Mockito             |

---

## 4. Project Structure
```
src/main/java/com/sandipak/financedashboard/
│
├── config/ Security configuration
├── controller/ REST controllers
├── service/ Business logic
├── repository/ Data access layer
├── model/ Entity classes
├── dto/ Request and response objects
├── exception/ Custom exceptions and handlers
├── security/ JWT utilities and filters
└── util/ Utility classes
```
---

## 5. Setup Instructions

### 5.1 Prerequisites

- Java 21
- Maven
- PostgreSQL

---

### 5.2 Clone the Repository

git clone https://github.com/Sandipak-Dhuri10/finance-dashboard-backend.git  
cd financedashboard

---

### 5.3 Configure Database
```
Update `application.properties`:
spring.datasource.url=jdbc:postgresql://localhost:5432/finance_db
spring.datasource.username=postgres
spring.datasource.password=Minal#1928

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```
---

### 5.4 Run the Application  
mvn spring-boot:run

The application will start at:  
http://localhost:8081

---

## 6. Authentication

### Register

**POST** `/api/auth/register`
```
Request body:
{
"username": "testuser",
"email": "test@gmail.com",
"password": "password123"
}
```
---

### Login

**POST** `/api/auth/login`
```
Response:
{
"token": "JWT_TOKEN"
}
```
---

### Using the Token
```
Include the token in all secured requests:
Authorization: Bearer <JWT_TOKEN>
```
---

## 7. Roles and Permissions

| Action                         | VIEWER | ANALYST | ADMIN |
|--------------------------------|--------|---------|-------|
| View records                   | Yes    | Yes     | Yes   |
| Filter/search records          | Yes    | Yes     | Yes   |
| View dashboard summary         | Yes    | Yes     | Yes   |
| Category & trend analytics     | No     | Yes     | Yes   |
| Create/update/delete records   | No     | No      | Yes   |
| Manage users                   | No     | No      | Yes   |

---

## 8. API Overview

### Authentication

| Method | Endpoint              | Access |
|--------|----------------------|--------|
| POST   | /api/auth/register   | Public |
| POST   | /api/auth/login      | Public |

---

### Users

| Method | Endpoint                  | Access |
|--------|--------------------------|--------|
| GET    | /api/users               | ADMIN  |
| GET    | /api/users/{id}          | ADMIN  |
| PUT    | /api/users/{id}/role     | ADMIN  |
| PUT    | /api/users/{id}/status   | ADMIN  |
| DELETE | /api/users/{id}          | ADMIN  |

---

### Financial Records

| Method | Endpoint              | Access                |
|--------|----------------------|-----------------------|
| POST   | /api/records         | ADMIN                 |
| GET    | /api/records         | VIEWER, ANALYST, ADMIN |
| GET    | /api/records/{id}    | VIEWER, ANALYST, ADMIN |
| PUT    | /api/records/{id}    | ADMIN                 |
| DELETE | /api/records/{id}    | ADMIN                 |

---

### Dashboard

| Method | Endpoint                     | Access                |
|--------|------------------------------|-----------------------|
| GET    | /api/dashboard/summary       | All roles             |
| GET    | /api/dashboard/by-category   | ANALYST, ADMIN        |
| GET    | /api/dashboard/trends        | ANALYST, ADMIN        |
| GET    | /api/dashboard/recent        | All roles             |

---

## 9. Filtering and Query Parameters

The `/api/records` endpoint supports:

- `type` (INCOME / EXPENSE)
- `category`
- `startDate`, `endDate`
- `search` (category + notes)
- `page`, `size`
- `sort` (e.g., `date,desc`)

---

## 10. Error Handling
```
All errors follow a consistent format:
{
"status": 404,
"error": "Not Found",
"message": "User not found",
"path": "/api/users/10",
"timestamp": "2026-04-05T19:30:00"
}
```
Handled cases include:

- Validation errors
- Unauthorized access
- Forbidden actions
- Resource not found
- Duplicate data
- Server errors

---
## 11. API Testing

All APIs have been tested using Postman.

The complete Postman collection is available in the repository:

/postman/FinanceDashboard.postman_collection.json

It includes:
- Authentication APIs
- User management APIs
- Financial record APIs
- Dashboard analytics APIs

---
## 12. Testing

Unit tests are implemented for:

- AuthService
- UserService
- FinancialRecordService
- DashboardService

Tools used:

- JUnit 5
- Mockito

---

## 13. Assumptions

- Default user role is VIEWER
- Currency is fixed (INR)
- Categories are stored as plain strings
- Soft delete is used for financial records
- No refresh token mechanism implemented

---

## 14. Limitations

- No frontend integration
- No caching layer
- No rate limiting
- Swagger not included due to compatibility issues with current Spring Boot version

---

## 15. Author

Sandipak Dhuri