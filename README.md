# Grocery Demo App

Minimal Kotlin + http4k skeleton for a grocery service.

## What's included

- Gradle Kotlin/JVM application setup
- http4k HTTP server with JSON endpoints
- In-memory grocery repository with seeded sample data
- Basic tests for health, listing, and item creation

## Endpoints

- `GET /` - plain text readiness message
- `GET /health` - health status payload
- `GET /api/items` - list grocery items
- `GET /api/items/{id}` - fetch a grocery item
- `POST /api/items` - create a grocery item

## Run

```bash
./gradlew run
```

The application starts on port `8080` by default. Set `PORT` to override it.
