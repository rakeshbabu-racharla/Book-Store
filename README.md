# Book Management System

A simple Spring Boot application demonstrating Swagger/OpenAPI documentation and AOP logging.

## Features
- **CRUD Operations**: Create, Read, Update, Delete books
- **Search Functionality**: Search by title and filter by author
- **Swagger/OpenAPI**: Interactive API documentation
- **AOP Logging**: Method execution logging with timing
- **MySQL Database**: Persistent database with sample data

## Technologies
- Spring Boot 3.5.4
- Spring Data JPA
- Spring AOP
- Swagger/OpenAPI 3
- MySQL Database

## Setup

1. **Create MySQL Database**:
```sql
CREATE DATABASE bookstore_db;
```

2. **Run Application**:
```bash
mvn spring-boot:run
```

## Access Points
- **Application**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **Database**: MySQL on localhost:3306
- **API Docs**: http://localhost:8080/api-docs

## API Endpoints
- `GET /api/books` - Get all books
- `GET /api/books/{id}` - Get book by ID
- `POST /api/books` - Create new book
- `PUT /api/books/{id}` - Update book
- `DELETE /api/books/{id}` - Delete book
- `GET /api/books/author/{author}` - Get books by author
- `GET /api/books/search?title={title}` - Search books by title

## Sample Request
```json
{
  "title": "Spring Boot Guide",
  "author": "John Doe",
  "price": 29.99,
  "quantity": 10
}
```