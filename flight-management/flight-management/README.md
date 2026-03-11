
# Flight Management System

Spring Boot + Thymeleaf + MySQL application implementing CRUD for flights.

## Prerequisites
- JDK 17+
- Maven 3.9+
- MySQL Server

## Configure Database
Edit `src/main/resources/application.properties` and set:

```properties
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

Ensure the database `flightdb` exists (it will be created if `createDatabaseIfNotExist=true`).

## Run
```bash
mvn spring-boot:run
# or
mvn clean package && java -jar target/flight-management-0.0.1-SNAPSHOT.jar
```

## URLs
- Add Flight: http://localhost:8080/addFlight
- View Flights: http://localhost:8080/viewFlights

## Optional JSON API
- POST /api/addFlight
- GET /api/viewFlights
- PUT /api/updateFlight/{id}
- DELETE /api/deleteFlight/{id}
