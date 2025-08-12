# Contactless Biometrics Backend API (Spring Boot)

## Run locally
- Java 21 and Gradle installed
- Start with wrapper (if configured): `./gradlew bootRun` (Linux/macOS) or `./gradlew.bat bootRun` (Windows)
- Or with system Gradle: `gradle bootRun`
- Swagger UI: `http://localhost:8080/swagger-ui`
- H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:uidai_db`)
- API key header: `X-API-KEY: dev-secret-api-key`

## Endpoints
- POST `/sessions` create session
- GET `/sessions/{sessionId}` session details
- POST `/captures` create capture
- GET `/captures/{captureId}` capture details
- GET `/captures/user/{userId}` list by user
- GET `/captures/session/{sessionId}` list by session
- GET `/reports/session/{sessionId}` session report

## Data Model
- User → Session (1:N)
- Session → Capture (1:N)
- AuditLog for CREATE_SESSION, CAPTURE_ADDED, FETCH

## Postman
Import `src/main/resources/static/postman/ContactlessBiometrics.postman_collection.json`.

## Notes
- H2 in-memory DB with `spring.jpa.hibernate.ddl-auto=update`
- Simple API-key filter protecting all endpoints except Swagger/H2


