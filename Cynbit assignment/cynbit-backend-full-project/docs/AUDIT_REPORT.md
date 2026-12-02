# Backend Technical Audit Report
## API Input Validation, Error Handling & Data Integrity

**Company under review:** Cynbit Technologies  
**Public website:** https://cynbit.in/  
**Candidate:** Adityavardhan Kakade  
**Role:** Backend Developer Intern

## 1. Executive summary
This report considers publicly visible website features and proposes a focused backend review of input validation, error handling, and data integrity. The public site includes user-facing contact/discovery and newsletter-related content. Such features make user-input handling a relevant area for a backend engineering review.

The internal backend is not publicly documented. Therefore, this report does not claim to have verified private endpoints, database structures, authentication controls, or vulnerabilities.

## 2. Why this topic?
Input validation and error handling are core to the reliability of every REST API. Incorrect or incomplete data can create poor user experiences and inconsistent records. Consistent error responses also make frontend integration and troubleshooting easier.

## 3. Scope and method
- Passive review of publicly accessible website content only.
- No authentication bypass, exploitation, load testing, fuzzing, or unauthorized endpoint probing.
- No changes or automated submissions to Cynbit systems.
- Findings below are potential risks and recommended checks, not confirmed vulnerabilities.

## 4. Publicly observable context
The public website presents company services, product-related information, contact/discovery calls to action, and a newsletter subscription area. These visible features can be used to define questions for an authorized backend review.

## 5. Potential findings

### F-01: Input validation for public forms
**Category:** Data validation  
**Priority:** Medium — potential risk, not confirmed

If server-side validation is incomplete, blank, malformed, or excessively long input may reach application logic or persistence layers.

**Recommended checks in an authorized review:** confirm required fields, format validation, maximum lengths, normalization, and clear field-level error messages.

**Recommendation:** use DTOs with Jakarta Bean Validation annotations such as `@NotBlank`, `@Email`, and `@Size`, and validate on the server.

### F-02: Consistency of error responses
**Category:** Error handling  
**Priority:** Medium — potential risk, not confirmed

If endpoints return different error shapes, client applications may need endpoint-specific parsing and may mishandle failures.

**Recommendation:** centralize exception handling with Spring `@RestControllerAdvice`; return appropriate HTTP status codes and a stable JSON schema. Do not expose stack traces, SQL, or internal exception messages.

### F-03: Duplicate data and database integrity
**Category:** Data integrity  
**Priority:** Medium — potential risk, not confirmed

Repeated submissions may create duplicate records unless business rules and database constraints prevent them.

**Recommendation:** normalize identifiers such as email addresses, check duplicates in the service layer, and enforce a unique database constraint. The database constraint is important because two simultaneous requests can pass an application-level pre-check.

### F-04: Public endpoint abuse controls
**Category:** Security / availability  
**Priority:** Medium — recommended review area, not confirmed

Public forms can attract automated or repeated submissions.

**Recommendation:** consider rate limiting, bot protection, request-size limits, monitoring, and abuse alerting. Apply controls proportionately to the endpoint.

## 6. Recommended architecture

```text
Client
  |
REST Controller
  |
DTO validation
  |
Service layer (business rules, normalization)
  |
Repository (Spring Data JPA)
  |
Database constraints
  |
Database
```

A centralized exception handler should translate expected failures into predictable API responses. Logging should retain diagnostic context on the server without leaking sensitive details to clients.

## 7. Example API contract

**Request**

`POST /api/v1/subscriptions`

```json
{ "email": "developer@example.com" }
```

**Successful response:** `201 Created`

```json
{
  "success": true,
  "message": "Subscription created successfully",
  "data": {
    "id": 1,
    "email": "developer@example.com",
    "createdAt": "2026-12-02T10:00:00Z"
  }
}
```

**Invalid request:** `400 Bad Request`

```json
{
  "success": false,
  "status": 400,
  "message": "Validation failed",
  "fieldErrors": {
    "email": "Enter a valid email address"
  }
}
```

**Duplicate request:** `409 Conflict`

```json
{
  "success": false,
  "status": 409,
  "message": "Email is already subscribed",
  "fieldErrors": {}
}
```

These are proposed example contracts for the demonstration application, not captured Cynbit responses.

## 8. Implementation
An accompanying Spring Boot project demonstrates:
- Jakarta Bean Validation on request DTOs.
- Email normalization in the service layer.
- Duplicate detection and a database unique constraint.
- Centralized exception handling.
- Consistent response and error DTOs.
- Integration tests for valid, invalid, duplicate, and missing-record scenarios.

## 9. Verification plan
In an authorized test environment, verify:
1. Valid request returns 201.
2. Blank and malformed email return 400.
3. Duplicate email returns 409.
4. Unknown record returns 404.
5. Malformed JSON returns a safe 400 response.
6. Unexpected server errors do not expose stack traces or SQL.
7. Pagination is bounded.
8. Database constraints prevent duplicate records under concurrent submissions.

## 10. Conclusion
Input validation, predictable error handling, and database constraints are practical areas for improving API reliability. The accompanying project demonstrates a possible Spring Boot implementation. Further conclusions about Cynbit's actual backend would require explicit authorization and access to a suitable test environment or technical documentation.
