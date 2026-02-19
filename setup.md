# Student Management System - Setup Guide

## Prerequisites

1. **Java 17** or higher installed
   - Verify: `java -version`

2. **Maven 3.8+** installed
   - Verify: `mvn -version`

3. **PostgreSQL** installed and running
   - Download: https://www.postgresql.org/download/

---

## Database Setup

1. Open a terminal / PostgreSQL shell (`psql`) and login:

   ```
   psql -U postgres
   ```

2. Create the database:

   ```sql
   CREATE DATABASE sms_db;
   ```

3. Exit psql:

   ```
   \q
   ```

---

## Configure Database Connection

Open `src/main/resources/application.properties` and update the credentials if needed:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/sms_db
spring.datasource.username=postgres
spring.datasource.password=postgres
```

Change `username` and `password` to match your PostgreSQL setup.

---

## Run the Application

1. Open a terminal in the project root folder (`SMS/`).

2. Build and run:

   ```
   mvn spring-boot:run
   ```

3. The application will start on **http://localhost:8080**

---

## Usage

### First Time

1. Go to **http://localhost:8080** — you'll be redirected to the login page.
2. Click **"Sign up here"** to create an account.
3. Choose a role (**Student** or **Teacher**), fill in the details, and register.
4. Login with your email and password.

### Student Role

- **Courses** — View all courses (read-only)
- **Departments** — View all departments (read-only)
- **Teachers** — View all teachers (read-only)
- **My Profile** — View and edit your name and department

### Teacher Role

- **Students** — View, edit, and delete student records
- **Courses** — View, add, edit, and delete courses
- **Departments** — View all departments (read-only)
- **Teachers** — View all teachers (read-only)
- **My Profile** — View and edit your name and department

---

## Default Departments

On first run, the app automatically seeds these departments:

- Computer Science
- Mathematics
- Physics
- English
- Chemistry

---

## Project Structure

```
SMS/
├── pom.xml
├── setup.md
└── src/main/
    ├── java/com/sms/
    │   ├── SmsApplication.java          # Main entry point
    │   ├── config/
    │   │   ├── SecurityConfig.java      # Spring Security config
    │   │   ├── CustomAuthSuccessHandler.java
    │   │   └── DataInitializer.java     # Seeds initial departments
    │   ├── model/
    │   │   ├── Role.java                # STUDENT / TEACHER enum
    │   │   ├── User.java
    │   │   ├── Course.java
    │   │   └── Department.java
    │   ├── repository/
    │   │   ├── UserRepository.java
    │   │   ├── CourseRepository.java
    │   │   └── DepartmentRepository.java
    │   ├── service/
    │   │   ├── UserService.java
    │   │   ├── CourseService.java
    │   │   ├── DepartmentService.java
    │   │   └── CustomUserDetailsService.java
    │   └── controller/
    │       ├── AuthController.java      # Login / Signup
    │       ├── StudentController.java   # Student pages
    │       └── TeacherController.java   # Teacher pages
    └── resources/
        ├── application.properties
        ├── static/css/style.css
        └── templates/
            ├── login.html
            ├── signup.html
            ├── fragments/navbar.html
            ├── student/   (home, courses, departments, teachers, profile)
            └── teacher/   (home, students, student-edit, courses, course-form, departments, teachers, profile)
```

---

## Tech Stack

| Component       | Technology                  |
| --------------- | --------------------------- |
| Backend         | Spring Boot 3.2             |
| Security        | Spring Security             |
| Database        | PostgreSQL                  |
| ORM             | Spring Data JPA / Hibernate |
| Template Engine | Thymeleaf                   |
| Build Tool      | Maven                       |
