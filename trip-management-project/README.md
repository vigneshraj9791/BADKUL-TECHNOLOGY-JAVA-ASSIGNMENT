
# Trip Management - Spring Boot (Demo)

## Overview
Simple Spring Boot application to manage Trips (CRUD, search, filter, pagination, Swagger docs).

## Defaults used
- Build tool: **Maven**
- Java: **17**
- MySQL default credentials: **root / root**
- Database: **tripdb** (auto-created)

## How to run

1. Make sure you have Java 17+ and Maven installed.
2. Make sure MySQL is running. Defaults: username `root`, password `root`.
3. Import the project in IntelliJ or run via command line:

```bash
cd trip-management-project
mvn spring-boot:run
```

or build jar:

```bash
mvn clean package
java -jar target/trip-management-1.0.0.jar
```

4. API base: `http://localhost:8080/api/trips`
5. Swagger UI: `http://localhost:8080/swagger-ui.html`

## Endpoints examples
- Create Trip (POST /api/trips)
```json
{
  "destination":"Paris",
  "startDate":"2025-09-10",
  "endDate":"2025-09-20",
  "price":1500.0,
  "status":"PLANNED"
}
```

- Get trips: GET `/api/trips?page=0&size=5&sort=startDate,asc`
- Search: GET `/api/trips/search?destination=Par`
- Filter: GET `/api/trips/filter?status=PLANNED`
- Date range: GET `/api/trips/daterange?start=2025-09-01&end=2025-09-30`
- Summary: GET `/api/trips/summary`

## Postman collection
A `postman_collection.json` is included with sample requests.

