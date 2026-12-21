# EquipIT

EquipIT is a Spring Boot application for managing internal IT equipment loans: a REST API and a web interface served by the same server.

## Prerequisites

- JDK 25
- Maven 3.9+

## Run

```bash
mvn spring-boot:run
```

The web interface is available at `http://localhost:8080`, the API under `http://localhost:8080/api` and Swagger UI at `http://localhost:8080/swagger-ui.html`. The SQLite database `equipit.db` is created in the project folder on first start.

## API

- `GET /api/equipment`
- `PUT /api/equipment/{id}/borrow`
- `PUT /api/equipment/{id}/return`

## Structure

The backend is organized around the equipment domain: entity and repository, service layer, DTO, and REST controller. The web interface is a Thymeleaf template (`src/main/resources/templates/index.html`) with its stylesheet and JavaScript in `src/main/resources/static/`. It runs on simulated data held in `static/js/equipment-api.js`, the only file to change in Exercise 2 to call the API.