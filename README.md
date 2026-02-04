# Fleet Dispatch API

A Spring Boot REST API for a fleet dispatch system built with hexagonal architecture (ports and adapters pattern).

## Tech Stack

- **Language**: Kotlin 1.9+
- **Framework**: Spring Boot 3.2+
- **Database**: H2 (in-memory)
- **Build Tool**: Maven

## Architecture

This project follows hexagonal architecture:

```
src/main/kotlin/com/fleetdispatch/
├── domain/           # Core business logic (no framework dependencies)
│   ├── model/        # Domain entities and enums
│   └── port/         # Interfaces (ports) for external systems
├── application/      # Use cases and orchestration
│   └── service/      # Business logic services
└── adapter/          # External system implementations
    ├── input/        # Controllers, DTOs (driving adapters)
    └── output/       # Repository implementations (driven adapters)
```

## Quick Start

### Prerequisites

- Java 17 or higher
- Maven 3.8+ (or use the included Maven wrapper)

### Running the Application

```bash
# Using Maven wrapper (recommended)
./mvnw spring-boot:run

# Or on Windows
mvnw.cmd spring-boot:run
```

The API will be available at `http://localhost:8080`

### H2 Console

Access the database console at: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:fleetdb`
- Username: `sa`
- Password: (leave empty)

## API Endpoints

### Drivers

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/drivers/{id}` | Get driver details with trips |
| GET | `/api/drivers/{id}/trips` | Get all trips for a driver |

### Trips

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/trips/available` | Get all available trips |
| POST | `/api/trips/{id}/accept?driverId={driverId}` | Accept a trip |

## Domain Model

### Driver
- `id`: Long (primary key)
- `name`: String
- `email`: String
- `subscription`: SubscriptionTier (BASIC or PREMIUM)
- `createdAt`: LocalDateTime

### Trip
- `id`: Long (primary key)
- `driverId`: Long (foreign key)
- `pickupLocation`: String
- `deliveryLocation`: String
- `rate`: BigDecimal
- `status`: TripStatus (AVAILABLE, ASSIGNED, COMPLETED)
- `completedAt`: LocalDateTime (nullable)
- `createdAt`: LocalDateTime

### Subscription Tiers

| Tier | Monthly Trip Limit | Fee Percentage |
|------|-------------------|----------------|
| BASIC | 5 | 10% |
| PREMIUM | 20 | 5% |

## Test Data

The application loads sample data on startup:

| Driver | Subscription | Monthly Trips | Status |
|--------|-------------|---------------|--------|
| Juan Pérez | BASIC | 4 | Under limit |
| María García | PREMIUM | 15 | Under limit |
| Carlos López | BASIC | 5 | At limit |

Available trips: Trip 10 ($500), Trip 11 ($750)

## Example API Calls

```bash
# Get driver 1
curl http://localhost:8080/api/drivers/1

# Get trips for driver 1
curl http://localhost:8080/api/drivers/1/trips

# Get available trips
curl http://localhost:8080/api/trips/available

# Accept trip 10 as driver 1
curl -X POST "http://localhost:8080/api/trips/10/accept?driverId=1"
```

## Building

```bash
# Compile and package
./mvnw clean package

# Run tests
./mvnw test
```

## License

This project is for educational purposes.
