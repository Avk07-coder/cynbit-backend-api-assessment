# cynbit-backend-api-assessment
Backend API analysis and security testing of Cynbit Subscription API using Java, Spring Boot and Swagger.

## Overview

This repository contains a backend-focused technical assessment of Cynbit's Subscription API.

The assessment examines API functionality, input validation, database integrity, security considerations, pagination, and error handling.

## Candidate Information

- **Name:** Adityavardhan Kakade
- **Assessment:** Backend Developer Intern
- **Technology:** Java, Spring Boot, REST API, SQL
- **Testing Tool:** Swagger UI

## API Endpoints Analyzed

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/subscriptions` | Retrieve subscriptions |
| POST | `/api/v1/subscriptions` | Create a subscription |

## Topics Covered

1. Input Validation and Data Integrity
2. Duplicate Email Prevention
3. Password Security and Hashing
4. SQL Injection Prevention
5. Pagination and API Performance
6. API Error Handling
7. Sensitive Data Exposure
8. HTTP Methods and Status Codes
9. Authentication and Authorization
10. Logging and Monitoring

## Repository Structure

```text
cynbit-backend-api-assessment/
│
├── report/
│   ├── Cynbit_Backend_Assessment.pdf
│   └── Cynbit_Backend_Assessment.md
│
├── screenshots/
│   ├── 01-get-subscriptions.png
│   ├── 02-get-response.png
│   ├── 03-post-request.png
│   └── 04-post-response.png
│
└── README.md
```

## Testing Approach

API testing was performed using Swagger UI.

The assessment includes:
- Functional testing
- Input validation testing
- Duplicate record testing
- SQL injection safety testing
- Pagination testing
- Security review

## Observed Results

- GET subscriptions: 200 OK
- POST subscription: 201 Created
- Pagination metadata successfully returned.

Additional security and validation tests are documented separately as proposed tests or pending verification.

## Recommendations

The assessment recommends improving input validation, password hashing, database constraints, centralized exception handling, authentication, authorization, and pagination limits.

## Assessment Report

See the `report/` directory for the complete technical report.

## Author

**Adityavardhan Kakade**

Backend Developer | Java | Spring Boot | REST APIs | SQL
