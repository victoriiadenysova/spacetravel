# SpaceTravel 

Spring Boot backend for interplanetary ticket booking.

## Tech Stack

- Java 21
- Gradle
- Spring Boot 3.2.5
- Spring Data JPA / Hibernate
- H2 (in-memory database)
- Flyway (database migrations)
- JUnit 5

## Build & Run

### Prerequisites
- Java 17+ (Java 21 recommended)

### Build
```powershell
.\gradlew.bat clean build
```

### Run
```powershell
.\gradlew.bat bootRun
```

### Tests only
```powershell
.\gradlew.bat test
```

## Project Structure

```
src/main/java/com/spacetravel/
├── SpaceTravelApplication.java
├── entity/
│   ├── Client.java
│   ├── Planet.java
│   └── Ticket.java
├── repository/
│   ├── ClientRepository.java
│   ├── PlanetRepository.java
│   └── TicketRepository.java
└── service/
    ├── ClientCrudService.java
    ├── PlanetCrudService.java
    └── TicketCrudService.java

src/main/resources/
├── application.properties
└── db/migration/
    ├── V1__create_db.sql   # Schema: client, planet, ticket
    └── V2__populate_db.sql # Seed: 10 clients, 5 planets, 10 tickets

src/test/java/com/spacetravel/service/
├── ClientCrudServiceTest.java
├── PlanetCrudServiceTest.java
└── TicketCrudServiceTest.java
```

## Database Schema

- **client**: id (BIGINT PK), name (VARCHAR 200)
- **planet**: id (VARCHAR PK, uppercase+digits), name (VARCHAR 500)
- **ticket**: id (BIGINT PK), created_at (TIMESTAMP UTC), client_id (FK), from_planet_id (FK), to_planet_id (FK)

## Validation

TicketCrudService validates before save/update:
- Client must not be null and must exist in DB
- fromPlanet and toPlanet must not be null and must exist in DB
