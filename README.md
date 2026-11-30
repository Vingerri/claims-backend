# Claims microservices

Java 17 + Quarkus workspace for the claims application. The browser talks only to the API Gateway; the claims and notification services own separate data stores and communicate over HTTP.

## Services

| Service | Port | Responsibility | Local database |
|---|---:|---|---|
| API Gateway | 8080 | Frontend API, CORS, routes requests to backend services | none |
| Claims Service | 8081 | Claim creation, details, editing, statuses, assignment and deletion | `services/claims-service/data/claims` |
| Notification Service | 8082 | Persisted notifications and read state | `services/notification-service/data/notifications` |

Each service is an independent Quarkus application and can be built/run on its own. H2 file databases are used for convenient local development; PostgreSQL remains configurable for deployment. Services do not share entities, repositories, or tables.

## Run locally (PowerShell)

Open three PowerShell windows from `C:\Users\V1nGeri\Downloads\claims-backend`:

```powershell
mvn.cmd -f .\pom.xml -pl services\notification-service quarkus:dev
```

```powershell
mvn.cmd -f .\pom.xml -pl services\claims-service quarkus:dev
```

```powershell
mvn.cmd -f .\pom.xml -pl services\api-gateway quarkus:dev
```

Start the frontend in a fourth window:

```powershell
cd C:\Users\V1nGeri\Downloads\claims-frontend
npm.cmd run dev
```

Frontend `.env.local` must contain:

```env
VITE_API_BASE_URL=http://localhost:8080
```

Restart Vite after changing the environment file. Service URLs are configurable with `CLAIMS_SERVICE_URL` and `NOTIFICATIONS_SERVICE_URL`.

## Frontend API via Gateway

- `GET /api/requests` (supports `q`, `category`, `status`, `page`, `size` query parameters)
- `GET /api/requests/{id}`
- `POST /api/requests`
- `PUT /api/requests/{id}`
- `PATCH /api/requests/{id}/status`
- `PATCH /api/requests/{id}/assignment`
- `DELETE /api/requests/{id}`
- `GET /api/notifications`
- `PATCH /api/notifications/{id}/read`
- `PATCH /api/notifications/read-all`

OpenAPI UI for claims service: `http://localhost:8081/q/swagger-ui`. Health endpoints are at `/health` on gateway and notification service.

## Direct service endpoints

Claims Service also exposes its claim routes on `http://localhost:8081/api/requests`. Notification Service exposes its notification routes on `http://localhost:8082/api/notifications`; its create endpoint is intended for service-to-service calls.

## Build and test

From the workspace root:

```powershell
mvn.cmd -f .\pom.xml test
mvn.cmd -f .\pom.xml package
```

## Database configuration

Local development uses independent H2 files, persisted across restarts. The claims service supports a PostgreSQL `prod` profile via `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`; production deployment should provide PostgreSQL, managed schema migrations, authentication/authorization, and audited access before exposing the system externally.
