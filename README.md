# Actor and Movie Management API
## Project Description
This project is a RESTful API built using Spring Boot and Spring Data JPA. It is designed to manage two core entities: Actors and Movies, along with their Many-to-Many relationship. The application provides comprehensive CRUD (Create, Read, Update, Delete) operations for both entities through dedicated REST endpoints. It features a layered architecture, custom exception handling, and the use of Data Transfer Objects (DTOs) for clean data exposure.

## Key Features
* Entity Modeling: Defines the Actor and Movie database entities, including Lombok annotations for boilerplate code reduction.
* Relational Data Management: Implements a Many-to-Many relationship between Actor and {Movie} using a dedicated join table (movie\_actor) and EAGER fetching.
* Full CRUD Operations: Supports all standard HTTP methods (GET, POST, PUT, DELETE) for managing both actors and movies.
* Custom Exception Handling: Utilizes a GlobalExceptionHandler to catch custom ApiException instances, ensuring graceful error responses (e.g., 404 Not Found) across the entire application.
* Layered Architecture: Strict separation of concerns is maintained through Controller, Service, and Repository layers.
* Data Transfer Objects (DTOs): Uses ActorResponse and ActorRequest to control the data structure sent over the network, enhancing security and decoupling the API from the internal database entities.

## Project Structure
* com.example.actorApi.entity,                      Contains core database models (Actor, Movie) and the Gender enum.
* com.example.actorApi.repository,                  Contains JpaRepository interfaces for direct data access operations.
* com.example.actorApi.service,                     Holds the business logic and orchestrates interactions between the Controller and Repository layers.
* com.example.actorApi.controller,                  Defines the RESTful endpoints that handle incoming HTTP requests and return responses.
* com.example.actorApi.exceptions,                  Custom exception classes (ApiException) and the centralized GlobalExceptionHandler.
* com.example.actorApi.dto,                         Data Transfer Objects (ActorRequest, ActorResponse) used for API communication.
* com.example.actorApi.util,                        Utility class (Converter) for mapping entities to DTOs.

## API Endpoints
* Actor,GET,/actor,                                 Retrieves a list of all actors.
* Actor,GET,/actor/{id},                            Retrieves a specific actor by ID.
* Actor,POST,/actor,                                Creates a new actor, potentially linking them to existing movies.
* Actor,PUT,/actor/{id},                            Updates the information for an actor.
* Actor,DELETE,/actor/{id},                         Deletes an actor by ID.
* Movie,GET,/movies,                                Retrieves a list of all movies.
* Movie,GET,/movies/{id},                           Retrieves a specific movie by ID.
* Movie,POST,/movies,                               Creates a new movie.
* Movie,PUT,/movies/{id},                           Updates the information for a movie.

## How to Run
1. Java Development Kit (JDK 17+)
2. Maven (for dependency management)
3. A PostgreSQL database instance.
4. Configure Database:
```
spring.application.name=actorApi
server.port=8080 # Example port, replace **** with desired value

spring.datasource.url=jdbc:postgresql://localhost:5432/postgres # Replace **** with port number if different
spring.datasource.username=postgres # Replace with your username
spring.datasource.password=your_password # Replace with your password

# Example JPA properties for database initialization (optional, recommended for first run)
# spring.jpa.hibernate.ddl-auto=update
# spring.jpa.show-sql=true
```
5. Start the Application:
```
./mvnw spring-boot:run
```
6. Access the API:
The API will be available at http://localhost:server.port. You can test the endpoints using tools like Postman or cURL.

## Learning Outcomes
By exploring or working on this project, you will gain experience in the following areas:
* Spring Boot Fundamentals: Mastering the Controller, Service, Repository pattern and Spring's IoC container.
* JPA and ORM: Practical application of JPA annotations (@Entity, @Table, @JoinTable) to map Java objects to a relational database schema.
* Relational Mapping: Implementing and managing complex database relationships, specifically the Many-to-Many mapping, using Hibernate.
* Robust Error Handling: Utilizing @ControllerAdvice to implement global, consistent, and informative error responses for RESTful services.
* DTO Pattern: Understanding the importance of separating internal data models (Entities) from external API contracts (DTOs) for flexibility and security.
