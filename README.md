# Customer Management API

A RESTful Web Service built with Spring Boot for managing customer data. This project demonstrates CRUD operations, validation, DTO mapping, and global exception handling.

## 🚀 Project Overview

- **Project Name:** `customer-api`  
- **Description:** Backend system to Create, Read, Update, and Delete customer records  
- **Framework:** Spring Boot 3.4.12  
- **Language:** Java 17  

---

## 🛠️ Technologies Used

- Spring Boot (Web, Data JPA, Validation)
- MySQL 8.0
- Maven
- JDK 17

---

## ⚙️ Setup & Installation

### 1️⃣ Prerequisites

- JDK 17 or higher  
- Maven  
- MySQL Server installed & running  

---

### 2️⃣ Database Setup

Create the database:

```sql
CREATE DATABASE customer_management;
```

---

### 3️⃣ Configuration

Open:  
`src/main/resources/application.properties`

```properties
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/customer_management?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=Bensam^061506   # Change if needed

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 4️⃣ Running the Application

Navigate to the project folder and run:

#### macOS / Linux
```bash
./mvnw spring-boot:run
```

#### Windows
```bash
mvnw.cmd spring-boot:run
```

API starts at:  
http://localhost:8080

---

## 📡 API Endpoints

**Base URL:** `/api/customers`

| Method | Endpoint | Description | Request Body | Response |
|--------|----------|-------------|---------------|-----------|
| GET | `/api/customers` | Get all customers | None | 200 OK |
| GET | `/api/customers/{id}` | Get customer by ID | None | 200 OK |
| POST | `/api/customers` | Create customer | JSON | 201 Created |
| PUT | `/api/customers/{id}` | Update customer | JSON | 200 OK |
| DELETE | `/api/customers/{id}` | Delete customer | None | 200 OK |

### Sample JSON (POST/PUT)

```json
{
  "customerCode": "C001",
  "fullName": "John Doe",
  "email": "john.doe@example.com",
  "phone": "1234567890",
  "address": "123 Main St, City",
  "status": "ACTIVE"
}
```

---

## 📂 Project Structure

```
src/main/java/com/example/customer_api/
├── controller/          # REST Controllers
├── service/             # Business Logic
├── repository/          # JPA Repositories
├── entity/              # Customer Entity
├── dto/                 # Request/Response DTOs
└── exception/           # Global Exception Handling
```

---

## ✅ Features Implemented

- Input validation (email, phone, customerCode)
- Duplicate checks (email & customerCode)
- Global exception handling (404, 409, 400)
- DTO pattern to avoid exposing entities
- Layered architecture (Controller → Service → Repository)

---

## 👤 Author

- **Student:** Trương Minh Trí 
- **ID:** ITCSIU24090 
- **Class:** WAD-Lab8
