Full-Featured Library Management System
A robust backend system for a library, built with Java and Spring Boot. This project provides a secure set of RESTful APIs to manage books and user accounts.

Key Features
Secure Authentication System: User authentication and authorization are handled using Spring Security and JWT (JSON Web Tokens).

Book Management: Full CRUD (Create, Read, Update, Delete) operations for managing book records.

PostgreSQL Database: The application uses a PostgreSQL database for reliable and persistent data storage.

Organized Structure: The code is well-structured into distinct layers (Controller, Service, Repository) for easy maintenance and scalability.

Technologies Used
Java 21

Spring Boot 3.x

Spring Security

JWT (JSON Web Tokens)

Spring Data JPA

PostgreSQL

Maven

How to Run
Prerequisites:

Java Development Kit (JDK) 21 or later.

Maven 3.x.

A running PostgreSQL database server.

Steps:

Clone the repository:

git clone [https://github.com/a-a-mamdouh/full-featured-library-management-system.git](https://github.com/a-a-mamdouh/full-featured-library-management-system.git)

Configure the Database:

Ensure your PostgreSQL server is running.

Update the database connection details in src/main/resources/application.properties to match your setup.

spring.datasource.url=jdbc:postgresql://localhost:5432/Library
spring.datasource.username=postgres
spring.datasource.password=1234

Run the Application:

From the project's root directory, execute the following command:

mvn spring-boot:run

The application will start on port 8080.

API Endpoints
You can use Postman to test the following endpoints:

Authentication
POST /api/auth/register - Register a new user.

POST /api/auth/login - Log in and get a JWT token.

Book Management
GET /api/books - Get a list of all books.

`GET /
