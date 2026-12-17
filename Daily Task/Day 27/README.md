# Day 27 - School Library REST API Design Review

## Resources

| Resource | URL | Purpose |
|---|---|---|
| Books | `/api/books` | Manage the library catalogue |
| Authors | `/api/authors` | Manage authors |
| Members | `/api/members` | Manage library members |
| Loans | `/api/loans` | Manage borrowing transactions |
| Reservations | `/api/reservations` | Manage book reservations |

## Designed URLs and Methods

| Operation | Method | URL | Success status |
|---|---|---|---|
| List/search books | GET | `/api/books?search=java&available=true` | `200 OK` |
| Get one book | GET | `/api/books/{bookId}` | `200 OK` |
| Add book | POST | `/api/books` | `201 Created` |
| Replace book | PUT | `/api/books/{bookId}` | `200 OK` |
| Update book fields | PATCH | `/api/books/{bookId}` | `200 OK` |
| Remove book | DELETE | `/api/books/{bookId}` | `204 No Content` |
| List member loans | GET | `/api/members/{memberId}/loans` | `200 OK` |
| Borrow a book | POST | `/api/loans` | `201 Created` |
| Return a book | PATCH | `/api/loans/{loanId}/return` | `200 OK` |
| Cancel reservation | DELETE | `/api/reservations/{reservationId}` | `204 No Content` |

## Common Status Codes
- `200 OK`: successful retrieval or update
- `201 Created`: resource successfully created; include `Location`
- `204 No Content`: successful deletion with no response body
- `400 Bad Request`: invalid JSON or invalid parameters
- `404 Not Found`: resource does not exist
- `409 Conflict`: reservation or loan rule prevents the operation
- `422 Unprocessable Entity`: valid request shape but invalid business state

## Bad Endpoint Critique and Fixes

| Bad design | Why it is wrong | Fixed design |
|---|---|---|
| `GET /deleteBook?id=5` | Verb in URL; GET causes a change | `DELETE /api/books/5` |
| `POST /getBooks` | POST used to read data | `GET /api/books` |
| `GET /books/5/delete` | GET and action URL used for deletion | `DELETE /api/books/5` |
| `GET /findBook?name=Java` | Search is expressed through a custom action | `GET /api/books?title=Java` |
| `POST /createMember` | Noun is singular and action is RPC-style | `POST /api/members` |
| `PUT /api/books/5/status=false` | Status should be resource state updated through PATCH | `PATCH /api/books/5` |
| `GET /api/borrowBook?book=5&member=3` | Verb and query parameters hide the loan resource | `POST /api/loans` with JSON body |
| `DELETE /api/loans/return/12` | Delete does not represent returning a loan | `PATCH /api/loans/12/return` |
| `/api/ALLBOOKS` | Case, verb, and redundant ALL do not follow REST naming | `GET /api/books` |
| `POST /api/books/5/reserve/create` | Nested action chain is too specific | `POST /api/books/5/reservations` |

## Resource Representation Examples

Book:
```json
{"id":5,"title":"Java Streams","author":"A. Kumar","isbn":"9781","available":true}
```

Create loan:
```json
{"bookId":5,"memberId":3,"dueDate":"2026-12-31"}
```
