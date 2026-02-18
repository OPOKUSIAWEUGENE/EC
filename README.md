# TechBridge ICT Staff Management System

A Spring Boot REST API for tracking internal ICT staff assignments at TechBridge ICT Unit.

## Table of Contents
- [Prerequisites](#prerequisites)
- [Quick Start](#quick-start)
- [Project Structure](#project-structure)
- [API Documentation](#api-documentation)
- [Database Schema](#database-schema)
- [Development](#development)
- [Troubleshooting](#troubleshooting)

## Prerequisites

- **Java**: JDK 17 or higher
- **Maven**: 3.9 or higher
- **Docker**: Docker Desktop for Mac
- **MariaDB**: 10.11+ (provided via Docker)

## Quick Start

### Option 1: Using Docker (Recommended)

1. **Start Docker Desktop** on your Mac

2. **Build and run the application:**
   ```bash
   cd techbridge_assessment
   docker-compose up --build
   ```

3. **Verify the application is running:**
   - API: http://localhost:8080
   - Health Check: http://localhost:8080/actuator/health

### Option 2: Local Development

1. **Start MariaDB locally:**
   ```bash
   brew install mariadb
   brew services start mariadb
   ```

2. **Create the database:**
   ```sql
   CREATE DATABASE techbridge_db;
   CREATE USER 'techbridge_user'@'localhost' IDENTIFIED BY 'techbridge_pass';
   GRANT ALL PRIVILEGES ON techbridge_db.* TO 'techbridge_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

3. **Build and run:**
   ```bash
   ./mvnw spring-boot:run
   ```



## API Documentation

### Base URL
```
http://localhost:8080/api/staff
```

### Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/staff` | Register a new ICT staff member |
| GET | `/api/staff` | Fetch all registered ICT personnel |
| GET | `/api/staff/{id}` | Retrieve detailed record for a specific staff member |

### Example Requests

#### Register New Staff
```bash
curl -X POST http://localhost:8080/api/staff \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "role": "System Administrator",
    "email": "john.doe@techbridge.ict"
  }'
```

#### Get All Staff
```bash
curl http://localhost:8080/api/staff
```

#### Get Staff by ID
```bash
curl http://localhost:8080/api/staff/{uuid}
```

### Response Format

**Success Response:**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "name": "John Doe",
  "role": "System Administrator",
  "email": "john.doe@techbridge.ict",
  "createdAt": "2026-02-17T10:30:00"
}
```

**Error Response:**
```json
{
  "timestamp": "2026-02-17T10:30:00",
  "status": 400,
  "error": "Email already exists: john@techbridge.ict"
}
```

## Database Schema

### Table: `ict_staff`

| Column | Type | Constraints |
|--------|------|-------------|
| id | UUID | PRIMARY KEY, AUTO |
| name | VARCHAR(100) | NOT NULL |
| role | VARCHAR(50) | NOT NULL |
| email | VARCHAR(150) | NOT NULL, UNIQUE |
| created_at | TIMESTAMP | AUTO |

## Configuration

### Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| SPRING_DATASOURCE_URL | Database connection URL | jdbc:mariadb://localhost:3306/techbridge_db |
| SPRING_DATASOURCE_USERNAME | Database username | techbridge_user |
| SPRING_DATASOURCE_PASSWORD | Database password | techbridge_pass |
| SERVER_PORT | Application port | 8080 |

### Docker Configuration

The `docker-compose.yml` includes:
- **MariaDB 10.11**: Database container with persistent storage
- **Spring Boot App**: Application container with health checks
- **Network**: Bridge network for container communication
- **Health Checks**: Both MariaDB and application health monitoring

## Development

### Build the project:
```bash
./mvnw clean package
```

### Run tests:
```bash
./mvnw test
```

### Run without tests:
```bash
./mvnw clean package -DskipTests
```

### View logs:
```bash
docker-compose logs -f app
```

### Stop the application:
```bash
docker-compose down
```

### Remove volumes (reset database):
```bash
docker-compose down -v
```

## Troubleshooting

### Docker not running
- Start Docker Desktop on your Mac
- Wait for the whale icon to appear in the menu bar

### Port 8080 already in use
- Stop other services using port 8080
- Or modify `server.port` in `application.properties`

### Database connection errors
- Verify MariaDB container is running: `docker-compose ps`
- Check logs: `docker-compose logs mariadb`
- Ensure database credentials match in both `application.properties` and `docker-compose.yml`

### Build errors
- Ensure Java 21 is installed: `java -version`
- Clear Maven cache: `rm -rf ~/.m2/repository`

## Technology Stack

- **Framework**: Spring Boot 3.4.5
- **Language**: Java 17
- **Database**: MariaDB 10.11
- **Build Tool**: Maven 3.9
- **Container**: Docker
- **ORM**: Hibernate / Spring Data JPA
