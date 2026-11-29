# Backend (Spring Boot)

Spring Boot 3.5 / Java 17 / MongoDB port of the Express backend. Same endpoints, same JSON, same port (7000),
same MongoDB collections (`places`, `users`, `bookings`), so the existing frontend and data keep working.

## Run
1. Copy your existing `.env` (contains `MONGO_URL`) into this folder (see `.env.example`).
2. `mvn spring-boot:run`  (or `mvn package && java -jar target/backend-1.0.0.jar`)

## Endpoints
| Method | Path |
|---|---|
| GET | `/` |
| POST | `/login`, `/register` |
| POST | `/become-a-host` |
| PUT | `/update-a-place/{id}` |
| GET | `/all-places?filter=`, `/category/{q}?filter=`, `/search/{q}?filter=` |
| GET | `/hosted-places/{email}`, `/place-by-id/{id}` |
| GET | `/get-wish-list/{email}` |
| PUT | `/wish-list/{email}/{id}` |
| POST | `/booking/{email}/{id}` |
| GET | `/booked-places/{email}` |
