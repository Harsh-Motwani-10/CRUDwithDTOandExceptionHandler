# Student Management System – DTO & Exception Handling

A Spring Boot REST API for managing student records using **Data Transfer Objects (DTOs)** and **centralized exception handling**.

## Key Concepts

### 1. DTO (Data Transfer Object)

DTOs are used to transfer data between the client and application without exposing the entity directly.

- **Request DTOs** (`CreateStudentReqDto`, `UpdateStudentReqDto`) receive only the data required from the client.
- The service layer uses the request DTO data to create or update the `Student` entity.
- **Response DTOs** (`CreateStudentRespDto`, `UpdateStudentRespDto`) return the required student details to the client.
- This separates the API input/output structure from the database entity, improving data control and maintainability.

**Typical Flow:**

`Client Request → Request DTO → Service Layer → Student Entity → Repository → Response DTO → Client Response`

### 2. Exception Handling

The project uses centralized exception handling through `@RestControllerAdvice`, allowing errors to be handled consistently across controller endpoints.

- **ResourceNotFoundException** – Thrown when the requested student record does not exist.
- **DuplicateResourceException** – Thrown when a duplicate student resource is detected, such as an existing email.
- **GlobalExceptionHandler** – Catches these exceptions using `@ExceptionHandler` methods and returns suitable HTTP status codes.
- **ExceptionRespDto** – Returns structured error details, including timestamp, status code, error description, message, and request path.
- **ValidationExceptionRespDto** – Represents validation-related errors.

This keeps error-handling logic separate from controller code and provides consistent, meaningful API responses.

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Maven
- REST APIs

## Project Structure

- `controller` – REST API endpoints
- `dto` – Request, response, and validation DTOs
- `entity` – Student entity
- `repository` – Database operations
- `service` – Business logic
- `exception` – Custom exceptions and global exception handler

## Run Locally

1. Clone the repository:
   ```bash
   git clone <repository-url>
   ```
2. Open the project in IntelliJ IDEA.
3. Configure database settings in `src/main/resources/application.properties`.
4. Run the main Spring Boot application class.

Test the student CRUD endpoints using Postman or another REST client.
