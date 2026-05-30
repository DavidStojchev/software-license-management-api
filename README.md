# Software License Management API

## Description

Software License Management API is a Spring Boot backend for managing corporate software licenses. It tracks software products, purchased licenses, seat counts, employees, license assignments, revoked assignments, expiration dates, reports, soft deletes, and audit logs.

## How to run the project

Run the application with:

```bash
./mvnw spring-boot:run
```

The application runs on:

```text
http://localhost:8081
```

## API Key

Every protected API request must include this header:

```text
X-API-Key: demo-key-2026
```

Swagger UI and H2 Console are public for testing.

## Important Links

Swagger UI:

```text
http://localhost:8081/swagger-ui.html
```

H2 Console:

```text
http://localhost:8081/h2-console
```

H2 login:

```text
JDBC URL: jdbc:h2:mem:licensedb
User Name: sa
Password: leave empty
```

Health check:

```text
http://localhost:8081/health
```

## Business Invariant

At no time can the number of active seat assignments for a license exceed the license's total seat count.

## How the Business Invariant Is Enforced

The invariant is enforced in `LicenseService`, inside the `assignLicenseSeat` method. Before creating a new assignment, the system counts active assignments using `countBySoftwareLicenseIdAndRevokedAtIsNull`. If the active assignment count is greater than or equal to the license seat count, the system throws a `BusinessRuleException`, which is converted by `GlobalExceptionHandler` into `409 Conflict`.

## Example curl Commands

### 1. Create a product

```bash
curl -X POST "http://localhost:8081/products" \
  -H "Content-Type: application/json" \
  -H "X-API-Key: demo-key-2026" \
  -d '{
    "name": "Adobe Photoshop",
    "vendorName": "Adobe",
    "description": "Professional image editing software"
  }'
```

### 2. Create an employee

```bash
curl -X POST "http://localhost:8081/employees" \
  -H "Content-Type: application/json" \
  -H "X-API-Key: demo-key-2026" \
  -d '{
    "fullName": "Ana Petrovska",
    "email": "ana.petrovska@example.com",
    "department": "Design"
  }'
```

### 3. Create a license

```bash
curl -X POST "http://localhost:8081/licenses" \
  -H "Content-Type: application/json" \
  -H "X-API-Key: demo-key-2026" \
  -d '{
    "productId": 1,
    "seats": 3,
    "purchasedOn": "2026-01-15",
    "expiresOn": "2027-01-14",
    "vendorName": "Adobe"
  }'
```

### 4. Get licenses with pagination

```bash
curl -X GET "http://localhost:8081/licenses?page=0&size=20" \
  -H "X-API-Key: demo-key-2026"
```

### 5. Assign a license seat

```bash
curl -X POST "http://localhost:8081/licenses/1/assign" \
  -H "Content-Type: application/json" \
  -H "X-API-Key: demo-key-2026" \
  -d '{
    "employeeId": 1
  }'
```

### 6. Revoke a license seat

```bash
curl -X POST "http://localhost:8081/licenses/1/revoke" \
  -H "Content-Type: application/json" \
  -H "X-API-Key: demo-key-2026" \
  -d '{
    "employeeId": 1
  }'
```

### 7. Soft delete a license

```bash
curl -X DELETE "http://localhost:8081/licenses/1" \
  -H "X-API-Key: demo-key-2026"
```

### 8. Expiring licenses report

```bash
curl -X GET "http://localhost:8081/reports/expiring-licenses" \
  -H "X-API-Key: demo-key-2026"
```

### 9. View audit logs

```bash
curl -X GET "http://localhost:8081/audit-logs?page=0&size=20" \
  -H "X-API-Key: demo-key-2026"
```

## Demo Test Scenario

1. Create one product: Adobe Photoshop.
2. Create four employees.
3. Create one license with 3 seats.
4. Assign employee 1.
5. Assign employee 2.
6. Assign employee 3.
7. Try assigning employee 4.
8. The fourth assignment must return `409 Conflict`.
9. Revoke employee 2.
10. Assign employee 4 again.
11. The assignment should now succeed because one seat was freed.

## Technologies Used

* Java 17
* Spring Boot 3.5.14
* Spring Web
* Spring Data JPA
* Hibernate
* H2 Database
* Bean Validation
* Swagger / OpenAPI
* Maven
