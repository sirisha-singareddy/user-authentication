# user-authentication
A secure, stateless RESTful API built with Java and Spring Boot. Implements JWT-based authentication, BCrypt password encryption, and a layered architecture (Controller-Service-Repository) for scalable backend management.

Overview:-
This is a professional, stateless RESTful API built with Java and Spring Boot. It implements industry-standard security protocols to handle user registration, login, and secure data access.

Tech Stack:-
Language: Java 17+
Framework: Spring Boot 3.x
Security: Spring Security and JWT (JSON Web Tokens)
Data Persistence: Spring Data JPA (MySQL)
Build Tool: Maven
API Testing: Postman

Architecture and Design Patterns:-
The project follows a Layered Architecture (Controller-Service-Repository) to ensure clean code, high maintainability, and scalability:

Controller Layer: Manages REST endpoints and request/response mapping.

Service Layer: Encapsulates business logic and service-level validations.

Repository Layer: Handles abstraction for database operations.

Security Configuration: Custom filters for JWT validation and BCrypt password hashing.

Key Features:-
Stateless Authentication: Secure login using JWT tokens.
Password Encryption: Uses BCrypt to ensure user credentials are never stored in plain text.
Global Exception Handling: Centralized error management for consistent API responses.
Input Validation: Ensures data integrity for registration and login requests.

Getting Started:-
Clone the project: git clone https://github.com/sirisha-singareddy/user-authentication.git

Configure Database: Update src/main/resources/application.properties with your MySQL credentials.

Run: Execute "mvn spring-boot:run" or run the main class in your IDE.
