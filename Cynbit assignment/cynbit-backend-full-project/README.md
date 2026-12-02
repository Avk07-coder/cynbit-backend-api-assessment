# Cynbit Backend Technical Audit Demo
## API Input Validation, Error Handling & Data Integrity

**Candidate:** Adityavardhan Kakade  
**Stack:** Java 21, Spring Boot 3.5, Spring Web, Jakarta Validation, Spring Data JPA, Hibernate, H2, MySQL

> This is an independent educational demonstration inspired by publicly visible website features. It is not Cynbit's source code, does not connect to Cynbit systems, and does not claim that Cynbit has the issues discussed below.

## 1. Why this topic?
User-facing forms such as contact and newsletter forms create backend input. Robust APIs should validate incoming data, return consistent errors, and protect database integrity. This project demonstrates those practices through a sample newsletter subscription API.

## 2. Features
- REST API with versioned route `/api/v1/subscriptions`
- Email validation using `@NotBlank`, `@Email`, and `@Size`
- Email normalization (trim + lowercase)
- Duplicate detection and database unique constraint
- Centralized error handling using `@RestControllerAdvice`
- Consistent JSON response envelope
- Create, list, get-by-ID, and delete endpoints
- Pagination with bounded page size
- H2 profile for quick local startup
- MySQL profile and Docker Compose
- OpenAPI/Swagger UI
- Integration tests with MockMvc

## 3. Requirements
- JDK 21
- Maven 3.9+
- Optional: Docker Desktop for MySQL + container startup
- Postman or curl

## 4. Run locally (H2)
From the project root:

```bash
mvn clean test
mvn spring-boot:run
```

API base URL: `http://localhost:8080`

Swagger UI: `http://localhost:8080/swagger-ui/index.html`  
OpenAPI JSON: `http://localhost:8080/v3/api-docs`  
H2 console: `http://localhost:8080/h2-console`

H2 JDBC URL: `jdbc:h2:mem:cynbitdb`  
Username: `sa`  
Password: (blank)

## 5. API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/v1/subscriptions` | Create subscription |
| GET | `/api/v1/subscriptions` | List subscriptions (paginated) |
| GET | `/api/v1/subscriptions/{id}` | Get one subscription |
| DELETE | `/api/v1/subscriptions/{id}` | Delete subscription |

### Create a subscription

```http
POST /api/v1/subscriptions
Content-Type: application/json
```

```json
{ "email": "developer@example.com" }
```

Expected: `201 Created`.

### Invalid email

```json
{ "email": "not-an-email" }
```

Expected: `400 Bad Request` with a field error.

### Duplicate email

Send the same email twice. The second request should return `409 Conflict`.

### List records

```http
GET /api/v1/subscriptions?page=0&size=10
```

### Get by ID

```http
GET /api/v1/subscriptions/1
```

### Delete

```http
DELETE /api/v1/subscriptions/1
```

A missing ID returns `404 Not Found`.

## 6. Example error response

```json
{
  "timestamp": "2026-12-02T10:00:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/api/v1/subscriptions",
  "fieldErrors": {
    "email": "Enter a valid email address"
  }
}
```

## 7. Architecture

```text
HTTP Client / Postman
        |
SubscriptionController
        |
Jakarta Bean Validation
        |
SubscriptionService
        |
SubscriptionRepository (Spring Data JPA)
        |
H2 / MySQL Database

GlobalExceptionHandler handles API errors across controllers.
```

## 8. Run with MySQL using Docker

Copy `.env.example` to `.env`, then change the sample passwords. Start:

```bash
docker compose up --build
```

The API will be available at `http://localhost:8080`.

Stop containers:

```bash
docker compose down
```

Remove local database volume (this deletes demo data):

```bash
docker compose down -v
```

Do not commit `.env` or real credentials to GitHub.

## 9. Security and performance considerations

- Validate all input on the server, not only in the browser.
- Keep database unique constraints as the final duplicate-data safeguard.
- Return generic 500 messages; log diagnostic details only on the server.
- Add rate limiting/API gateway throttling before exposing a public endpoint.
- Add bot protection to public forms where appropriate.
- Configure CORS for known frontend origins rather than allowing every origin.
- Use HTTPS and managed secrets in production.
- Add authentication and role-based authorization to administrative endpoints.
- Add structured logs, metrics, tracing, and alerting.
- Use Flyway or Liquibase for production database migrations.
- Consider pagination and query limits to prevent unbounded data retrieval.

This sample does not implement production authentication or rate limiting. Those are documented as next steps rather than represented as completed features.

## 10. Testing checklist

Run `mvn clean test`. Integration tests cover:
- Successful subscription (`201`)
- Invalid email (`400`)
- Blank email (`400`)
- Duplicate email (`409`)
- Unknown subscription ID (`404`)

Also manually test:
- Malformed JSON
- Oversized email
- Pagination boundary values
- Delete existing and missing IDs
- Restart behaviour (H2 in-memory data resets)

## 11. Audit scope and limitations

The audit report should distinguish:
- **Observed:** public website content and visible user-facing features.
- **Not publicly confirmed:** private API routes, server-side validation, authentication configuration, database schema, infrastructure, and internal error handling.
- **Recommended:** controls demonstrated by this independent sample application.

Only passive and authorized observation of public pages is appropriate. Do not probe private endpoints, bypass controls, exploit vulnerabilities, overload systems, or submit automated traffic to Cynbit.

## 12. GitHub publishing

1. Create a GitHub repository named `cynbit-backend-technical-audit`.
2. Extract this ZIP and open the folder in VS Code.
3. Run tests and the application locally.
4. Add screenshots of your own Postman tests to a `screenshots/` folder.
5. Commit the source code and README.
6. Add the repository URL to your assessment submission.

Suggested repository description:

`Independent Java Spring Boot backend audit demo covering REST API validation, consistent exception handling, and database integrity.`

Suggested commit:

`Build validated subscription REST API with centralized error handling`

## 13. Conclusion

This project demonstrates how a backend developer can design a reliable API by validating user input, applying business rules in a service layer, protecting database integrity, and returning predictable HTTP responses. It is a practical reference implementation for the audit topic, not a claim about Cynbit's internal implementation.
