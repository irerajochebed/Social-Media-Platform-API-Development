# Social Media Platform API

A RESTful API for a social media platform built with Spring Boot, providing endpoints to manage authors and posts.

## Tech Stack

- Java 17
- Spring Boot 4.1.0
- Spring Data JPA
- PostgreSQL
- Lombok
- Maven

## Prerequisites

- Java 17+
- Maven
- PostgreSQL running on `localhost:5432`

## Database Setup

Create a PostgreSQL database and update `src/main/resources/application.properties` with your credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/<your_db_name>
spring.datasource.username=<your_username>
spring.datasource.password=<your_password>
```

## Run the Application

```bash
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`.

---

## API Endpoints

### Authors — `/api/authors`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/authors` | Create a new author |
| GET | `/api/authors` | Get all authors |
| GET | `/api/authors/{id}` | Get author by ID |
| GET | `/api/authors/username/{username}` | Get author by username |
| GET | `/api/authors/email/{email}` | Get author by email |
| GET | `/api/authors/period?start=&end=` | Get authors created in a period |
| PUT | `/api/authors/{id}/bio?bio=` | Update author bio |
| PUT | `/api/authors/{id}/profile` | Update author profile |
| DELETE | `/api/authors/{id}` | Delete author by ID |

#### Create Author — Request Body
```json
{
  "fullName": "John Doe",
  "username": "johndoe",
  "email": "john@example.com",
  "bio": "Software developer"
}
```

---

### Posts — `/api/posts`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/posts` | Create a new post |
| GET | `/api/posts` | Get all posts |
| GET | `/api/posts/{id}` | Get post by ID |
| GET | `/api/posts/author/{authorId}` | Get posts by author |
| PUT | `/api/posts/{id}?title=&content=` | Update a post |
| DELETE | `/api/posts/{id}` | Delete post by ID |
| DELETE | `/api/posts/author/{authorId}` | Delete all posts by author |
| DELETE | `/api/posts/period?start=&end=` | Delete posts in a time period |

#### Create Post — Request Body
```json
{
  "title": "My First Post",
  "content": "This is the content of my post.",
  "authorId": 1
}
```

---

## Project Structure

```
src/main/java/com/igire/Social/Media/Platform/
├── controller/      # REST controllers
├── dtos/            # Request and response DTOs
├── model/           # JPA entities (Author, Post)
├── repository/      # Spring Data JPA repositories
└── service/         # Business logic
```

## License

This project is open-source and free to use.
