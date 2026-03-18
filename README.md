# Smart Job Tracker – Backend

A scalable backend application built using **Java Spring Boot** to manage job applications, interviews, and notifications efficiently. This project demonstrates clean architecture, RESTful API design, and real-world backend development practices.

---

## 🚀 Tech Stack
- Java
- Spring Boot
- Spring MVC
- Spring Data JPA (Hibernate)
- MySQL
- Maven

---

## 📌 Features
- User Management
- Company Management
- Job Application Tracking
- Interview Scheduling
- Notification System
- Application History Tracking

---

## 🏗️ Architecture
The project follows a **layered architecture**:

- **Controller Layer** – Handles HTTP requests and API endpoints  
- **Service Layer** – Contains business logic  
- **Repository Layer** – Handles database operations using JPA  
- **DTO Pattern** – Ensures clean data transfer between layers  
- **Exception Handling** – Custom exceptions for better error responses  

---

## 🔗 API Overview
- Create, update, delete, and fetch job applications  
- Manage users and companies  
- Track application status changes  
- Schedule interviews and send notifications  

Tested using **Postman** for API validation.

---

## 🗄️ Database
- Relational database design using **MySQL**
- Entity relationships managed using **JPA/Hibernate**
- Optimized queries for better performance

---

## ▶️ How to Run
1. Clone the repository  
2. Configure MySQL database in `application.properties`  
3. Run the Spring Boot application  

```bash
mvn spring-boot:run
