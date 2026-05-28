# School Management System

A backend REST API built with Java, Spring Boot, and PostgreSQL for managing students, teachers, subjects, classes, and grades.

This project was created as a learning project to practice backend development concepts such as REST APIs, layered architecture, database relationships, and Spring Boot application structure.

---

## Features

* Student management
* Teacher management
* Subject management
* School class management
* Grade management
* Teaching assignment management
* Relational database mapping with JPA/Hibernate
* REST API endpoints
* PostgreSQL integration

---

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* PostgreSQL
* Maven
* Docker Compose

---

## Project Structure

```text
src/main/java/com/smug/newone
│
├── student/
├── teacher/
├── subject/
├── grade/
├── teaching/
└── resources/
```

The project follows a layered architecture:

* Controller Layer → Handles API requests
* Service Layer → Contains business logic
* Repository Layer → Handles database operations
* Entity Layer → Represents database tables

---

## Database Configuration

Update the database configuration inside:

```text
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=YOUR_DATABASE_URL
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

---

## Running the Project

### Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/school-management-system.git
```

### Enter the project directory

```bash
cd school-management-system
```

### Run the application

Using Maven Wrapper:

```bash
./mvnw spring-boot:run
```

Or on Windows:

```bash
mvnw.cmd spring-boot:run
```

---

## Future Improvements

Planned features and improvements:

* Authentication and authorization (JWT)
* Admin dashboard
* DTO architecture
* Validation
* Global exception handling
* Swagger/OpenAPI documentation
* Unit and integration testing
* Pagination and filtering
* Better API structure
* Frontend integration

---

## Learning Goals

This project was built to learn and practice:

* Spring Boot fundamentals
* REST API development
* Relational database design
* JPA/Hibernate relationships
* Backend application architecture
* Git and GitHub workflow

---

## Author

Aymen MEROUCHE
