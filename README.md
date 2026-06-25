# Perks Backend — Kotlin + Spring Boot

The backend for the **Perks** loyalty-wallet app (Kotlin Multiplatform). It serves
the offers feed and stores users and loyalty-card metadata, exposing a small,
documented REST API secured with JWT.

Built as a deliberate counterpart to the KMP client: one Kotlin codebase on the
device, one Kotlin codebase on the server.

## Stack

| Concern | Choice |
|---|---|
| Language | Kotlin (JVM 21) |
| Framework | Spring Boot 3.3 |
| Persistence | Spring Data JPA + PostgreSQL (H2 in tests) |
| Auth | Spring Security + JWT (jjwt) |
| Validation | Jakarta Bean Validation |
| API docs | springdoc-openapi (Swagger UI) |
| Tests | JUnit 5, MockK (unit), MockMvc (integration) |
| Container | Docker + docker-compose |
| CI | GitHub Actions |

## Design notes

- **Layered architecture**: `web` (controllers) → `service` → `repository` → `domain`,
  with `dto` at the edges so entities never leak over the wire.
- **Stateless JWT auth**: a filter validates the bearer token and puts the user id
  into the security context; controllers receive it via `@AuthenticationPrincipal`.
- **Secrets stay off the server.** The card *number* is never sent to or stored by
  the backend — it lives only in device secure storage. The server holds non-sensitive
  card metadata (store name, colour). This mirrors the on-device security model.
- **Ownership enforced at the query level**: card reads/deletes are scoped by
  `userId`, so one user can never touch another's cards.

## API

| Method | Path | Auth | Purpose |
|---|---|---|---|
| POST | `/api/auth/register` | public | Create a user, return a JWT |
| POST | `/api/auth/login` | public | Log in, return a JWT |
| GET  | `/api/offers` | public | List current offers |
| GET  | `/api/cards` | bearer | List the user's cards |
| POST | `/api/cards` | bearer | Add a card (metadata only) |
| DELETE | `/api/cards/{id}` | bearer | Delete one of the user's cards |

Interactive docs at `/swagger-ui.html` when running.

## Run it

### With Docker (app + Postgres)

```bash
docker compose up --build
# API on http://localhost:8080 , Swagger on http://localhost:8080/swagger-ui.html
```

### Locally (needs a Postgres on :5432, or just run the tests on H2)

```bash
./gradlew bootRun
```

### Tests (run on in-memory H2, no Postgres needed)

```bash
./gradlew test
```

## Quick smoke test

```bash
# register -> grab the token
curl -s localhost:8080/api/auth/register \
  -H 'Content-Type: application/json' \
  -d '{"email":"me@example.com","password":"password123"}'

# offers (public)
curl -s localhost:8080/api/offers

# add a card (use the token from register)
curl -s localhost:8080/api/cards \
  -H "Authorization: Bearer <TOKEN>" \
  -H 'Content-Type: application/json' \
  -d '{"storeName":"FreshMart","colorHex":"#22AA55"}'
```

## Connecting the Perks app

Point the app's Ktor client base URL at this backend (e.g. `http://10.0.2.2:8080`
from the Android emulator, `http://localhost:8080` from the iOS simulator) and the
offers feed + card sync come from your own API instead of the public demo feed.

## Notes

- `ddl-auto: update` is used for dev convenience; for production, switch to Flyway
  or Liquibase migrations.
- The JWT secret and DB credentials are read from environment variables — never
  commit real values (`.env` is gitignored; see `.env.example`).
