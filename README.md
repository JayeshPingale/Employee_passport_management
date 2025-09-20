# Employee–Passport Management System

## 📌 Project Overview

The **Employee–Passport Management System** is a Spring Boot application that demonstrates **one-to-one mapping** using **JPA/Hibernate**. It manages employee records along with their associated passport details. The project follows a **layered architecture** with DTOs, Mapper, Service, Repository, and Controller layers, ensuring scalability, maintainability, and clean code practices.

This project is designed to help understand how to:

* Implement **One-to-One entity relationships** in Spring Boot using JPA/Hibernate.
* Build **RESTful APIs** for CRUD operations.
* Apply **validation rules** (unique email, passport format, date validation).
* Use **Spring Data JPA** for seamless database interactions.
* Implement **global exception handling** for consistent error responses.

---

## ⚙️ Tech Stack

* **Backend:** Java, Spring Boot, Spring MVC, Hibernate, JPA
* **Database:** MySQL
* **Tools:** Maven, Postman
* **Build & Dependency Management:** Spring Data JPA, Hibernate Validator

---

## 🗂️ Project Structure

```
src/main/java/com/testlab/demo
│
├── controller        # REST Controllers (API endpoints)
├── dto               # Data Transfer Objects (Request & Response DTOs)
├── entity            # JPA Entities (Employee, Passport)
├── exception         # Custom Exceptions & Global Exception Handler
├── mapper            # Mapper classes (Entity <-> DTO conversions)
├── repository        # JPA Repositories (EmployeeRepository, PassportRepository)
├── service           # Service Layer (Business Logic)
└── Application.java  # Main Spring Boot Application Runner
```

---

## 📖 Features

* **Employee Management**

  * Create, read, update, and delete employees.
  * Each employee is associated with a unique passport.

* **Passport Management**

  * One passport per employee (One-to-One).
  * Passport number format validated: 4 letters + 3 digits (e.g., `ABCD123`).
  * Passport issue date must be present or past.
  * Expiry date must be exactly **10 years** after issue date.

* **Validations & Constraints**

  * Employee email must be **unique**.
  * Passport number must be **unique** and follow regex format.
  * Only **email** can be updated once employee is created (first name, last name, and passport cannot be modified).

* **Error Handling**

  * Centralized global exception handler.
  * Clear error messages for invalid input (e.g., invalid passport number, duplicate email).

---

## 🚀 How to Run

1. **Clone the repository**

   ```bash
   git clone https://github.com/yourusername/employee-passport-management.git
   cd employee-passport-management
   ```

2. **Configure MySQL Database**

   * Create a database in MySQL:

     ```sql
     CREATE DATABASE employeedb;
     ```
   * Update `application.properties`:

     ```properties
     spring.datasource.url=jdbc:mysql://localhost:3306/employeedb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
     spring.datasource.username=root
     spring.datasource.password=your_password
     spring.jpa.hibernate.ddl-auto=update
     spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
     ```

3. **Build and Run**

   ```bash
   mvn spring-boot:run
   ```

4. **Test APIs using Postman**

   * `POST /api/employees` → Create employee with passport.
   * `GET /api/employees/{id}` → Fetch employee by ID.
   * `GET /api/employees` → List all employees.
   * `PATCH /api/employees/{id}` → Update only email.
   * `DELETE /api/employees/{id}` → Delete employee.

---

## 📌 Sample API Request

### Create Employee with Passport

```json
POST /api/employees
{
  "firstName": "Jayesh",
  "lastName": "Pingale",
  "email": "jayesh@example.com",
  "passportReqDto": {
    "passport_number": "ABCD123",
    "issue_date": "2023-01-01",
    "expiry_date": "2033-01-01"
  }
}
```

### Response

```json
{
  "id": 1,
  "firstName": "Jayesh",
  "lastName": "Pingale",
  "email": "jayesh@example.com",
  "passport": {
    "passportNumber": "ABCD123",
    "issueDate": "2023-01-01",
    "expiryDate": "2033-01-01"
  }
}
```

---

## 📌 Future Enhancements

* Add JWT authentication & role-based access.
* Extend relationships (e.g., One-to-Many for Employees → Projects).
* Integrate frontend using React or Angular.

---

## 👨‍💻 Author

**Jayesh Pingale**
Java Full Stack Developer | Spring Boot | Hibernate | REST APIs | SQL | MongoDB

---


