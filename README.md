# Car Service Microservice

## Description
A robust and modern Spring Boot microservice designed to manage a catalog of cars. It provides a RESTful API to seamlessly create, read, and update car records. This project demonstrates a clean, layered architecture suitable for enterprise backend development.

## Tech Stack
- **Java 17 (Compatible up to Java 25)**
- **Spring Boot 3.2.4**
- **Gradle 9.4**
- **H2 Database** (In-Memory)
- **Lombok** (Boilerplate reduction)
- **Springdoc OpenAPI** (Swagger UI)

## Project Structure
```text
car-service
├── build.gradle
├── settings.gradle
├── src
│   └── main
│       ├── java
│       │   └── com
│       │       └── company
│       │           └── cars
│       │               ├── CarServiceApplication.java
│       │               ├── config
│       │               │   └── OpenApiConfig.java
│       │               ├── controller
│       │               │   └── CarController.java
│       │               ├── dto
│       │               │   ├── CarRequestDTO.java
│       │               │   └── CarResponseDTO.java
│       │               ├── model
│       │               │   └── Car.java
│       │               ├── repository
│       │               │   └── CarRepository.java
│       │               └── service
│       │                   ├── CarService.java
│       │                   └── CarServiceImpl.java
│       └── resources
│           └── application.yml
```

## Getting Started

### Prerequisites
- **JDK 17+**: Can be easily installed via [Homebrew](https://brew.sh/) (`brew install openjdk@17`) or [SDKMAN!](https://sdkman.io/) (`sdk install java 17.0.10-tem`).
- **Git**: For version control.

### Installation & Running the Project
1. **Clone the repository:**
   ```bash
   git clone https://github.com/your-org/car-service.git
   cd car-service
   ```

2. **Run the application:**
   Using the included Gradle Wrapper, launch the server locally:
   ```bash
   ./gradlew bootRun
   ```
   The application will boot up and bind to `http://localhost:8080`.

## API Documentation (Swagger)
The project utilizes Springdoc to automatically generate OpenAPI documentation. 
Once the application is running, you can visually explore and test the API through the built-in Swagger interface:
- **Swagger UI:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- **OpenAPI JSON Spec:** [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

## Database Console
This application is configured with an embedded H2 database for isolated, rapid development. You can explore the database tables and execute raw SQL queries securely via the web console.

1. Navigate to: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
2. Connect using the following credentials:
   - **JDBC URL:** `jdbc:h2:mem:testdb`
   - **User Name:** `sa`
   - **Password:** *(leave empty)*

> **Note:** The `application.yml` file is configured out-of-the-box to use `jdbc:h2:mem:cardb`. If you test locally, make sure to enter the correct JDBC URL according to your active property settings.

## Main Endpoints

| Method | Path | Description |
| :--- | :--- | :--- |
| **POST** | `/api/v1/cars` | Creates a new car record using a `CarRequestDTO` and returns the newly created `CarResponseDTO`. |
| **PUT** | `/api/v1/cars/{id}` | Updates an existing car matching `{id}` with the given `CarRequestDTO` payload, returning the updated `CarResponseDTO`. |
| **GET** | `/api/v1/cars` | Retrieves a full list of all existing cars inside the database mapped to `CarResponseDTO`s. |
