# 🚀 CODOMAX JAVA INTERNSHIP – MODULE 05

## Java Web & REST API Development

### 📌 Project Overview
This project is developed as part of my Java Internship at **Codomax Digital Solutions**.

The project focuses on building a User Management REST API using Java, Spring Boot, MySQL, and Hibernate.

### 🎯 Learning Objectives
- Understanding HTTP protocols and REST APIs.
- Learning Spring Boot framework.
- Implementing MVC Architecture.
- Understanding Controllers, Services, and Repositories.
- Integrating MySQL using JPA and Hibernate.
- Implementing CRUD operations.
- Handling validation and exceptions.

### 🛠️ Technologies Used
- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman
- VS Code

### 📂 Project Structure

```text
CODOMAX-JAVA-MODULE-05
│
├── src
│   └── main
│       ├── java
│       │   └── com.codomax.codomaxmodule5
│       │       ├── controller
│       │       ├── entity
│       │       ├── repository
│       │       ├── service
│       │       ├── exception
│       │       └── CodomaxModule5Application.java
│       │
│       └── resources
│           └── application.properties
│
├── pom.xml
└── README.md
```

### ⚙️ Features
1. Create new users.
2. Retrieve all users.
3. Retrieve users by ID.
4. Update existing user details.
5. Delete users.
6. Validate user information.
7. Handle application exceptions.
8. Store user data in MySQL.

### 🔗 REST API Endpoints

| HTTP Method | Endpoint | Operation |
|---|---|---|
| POST | /api/users | Create User |
| GET | /api/users | Get All Users |
| GET | /api/users/{id} | Get User By ID |
| PUT | /api/users/{id} | Update User |
| DELETE | /api/users/{id} | Delete User |

### ▶️ How to Run the Project

**Step 1:** Clone the repository.

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

**Step 2:** Open the project folder.

**Step 3:** Configure MySQL database credentials in `application.properties`.

**Step 4:** Create the database.

```sql
CREATE DATABASE codomax_module5;
```

**Step 5:** Run the application.

```bash
mvnw.cmd spring-boot:run
```

**Step 6:** Test the REST APIs using Postman.

Base URL:

```text
http://localhost:8080/api/users
```

### 📚 Key Learning Outcomes
- Practical understanding of Spring Boot.
- REST API development.
- Database connectivity using MySQL.
- MVC architecture implementation.
- CRUD operations using Spring Data JPA.
- API testing using Postman.

### 👨‍💻 Internship Details

**Internship:** Java Development Internship  
**Organization:** Codomax Digital Solutions  
**Module:** 05  
**Module Name:** Java Web & REST API Development  
**Student:** ABISHEK S  
**Department:** B.Tech – Artificial Intelligence and Machine Learning

### 🌟 Acknowledgement

I sincerely thank Codomax Digital Solutions for providing this opportunity to improve my Java programming and backend development skills.

---

⭐ Thank you for visiting my repository!
