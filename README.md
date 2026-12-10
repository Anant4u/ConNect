# ConNect

Java console application for student registration and login, with secure password storage.

## Features
- User registration and login
- BCrypt password hashing (salted, never stored in plain text)
- SQL injection protection using PreparedStatement
- Student profile (view profile after login)
- Layered structure: model, DAO, service, util

## Tech Stack
Java 21, MySQL, JDBC, Maven, jBCrypt, Git

## Project Structure
- `model`: entities (User, Student)
- `dao`: database access
- `service`: business logic
- `util`: PasswordUtil (BCrypt hashing)
- `database`: connection setup

## Setup
1. Create the database `connect_db` and the tables (schema below).
2. Copy `config.properties.example` to `config.properties` and add your MySQL details.
3. Run `Main.java`.

## Database Schema

```
users(user_id PK, name, email, password, created_at)
student(student_id PK, user_id FK -> users, phone, cgpa, branch, passing_year, resume_url, created_at)
```

## Future Improvements
Spring Boot REST API, JWT authentication, input validation, unit tests with JUnit.