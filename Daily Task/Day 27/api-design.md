# School Library API Design - Summary

Use resource-oriented nouns, HTTP methods for operations, query parameters for filtering, and consistent JSON errors.

Example create:
- Request: `POST /api/books`
- Success: `201 Created`
- Headers: `Location: /api/books/5`
- Error: `400 Bad Request` for missing title or invalid ISBN

Example delete:
- Request: `DELETE /api/books/5`
- Success: `204 No Content`
- Missing: `404 Not Found`
