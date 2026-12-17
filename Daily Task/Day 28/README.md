# Day 28 - Books REST API

## Features
- In-memory `ConcurrentHashMap` storage.
- CRUD endpoints for books.
- Search by title and author query parameters.
- `201 Created` and `Location` header on create.
- `204 No Content` on delete.
- `404 Not Found` for missing books.

## Run
```powershell
mvn spring-boot:run
```

## Postman Requests

Create:
```text
POST http://localhost:8080/api/books
Content-Type: application/json

{"title":"Java Streams","author":"A. Kumar","isbn":"9781"}
```

List/search:
```text
GET http://localhost:8080/api/books
GET http://localhost:8080/api/books?title=java
GET http://localhost:8080/api/books?author=kumar
```

Get:
```text
GET http://localhost:8080/api/books/1
```

Update:
```text
PUT http://localhost:8080/api/books/1
Content-Type: application/json

{"title":"Advanced Java Streams","author":"A. Kumar","isbn":"9781"}
```

Delete:
```text
DELETE http://localhost:8080/api/books/1
```
