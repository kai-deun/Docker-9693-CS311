# Reservation System

This repository contains the containerized reservation system. Each reservation operation is a separate gRPC microservice with its own PostgreSQL database. The API Gateway exposes the REST API and communicates with the services over gRPC.

## Project layout

```text
.
|-- api-gateway/                 # REST API Gateway
|-- frontend/                    # Static website served by nginx
|-- proto/                       # Shared gRPC protocol definitions
|-- services/
|   |-- create-reservation/      # R service and its database
|   |-- read-reservation/        # Java service and its database
|   |-- update-reservation/      # Node.js service and its database
|   `-- delete-reservation/      # Python service and its database
|-- compose.yaml
`-- README.md
```

## Team ownership

| Member | Component |
| --- | --- |
| PHIL | Project integration, Compose, README, and final ZIP |
| FRITZ | Create Reservation service (R) |
| KEN | Read Reservation service (Java) |
| KOBY | Update Reservation service (Node.js) |
| Brix | Delete Reservation service (Python) |
| KURT | REST API Gateway and gRPC integration |
| ELLOUISE | HTML, CSS, JavaScript frontend and web server |

## Containers

`compose.yaml` defines the frontend, API Gateway, four reservation services, and four separate PostgreSQL instances with separate persistent volumes. The databases are available only on the Compose network; the frontend is published on port `8081` and the Gateway on port `8080`. The service containers expose gRPC port `50051` internally.

## REST API

The Gateway (`http://localhost:8080`) turns REST calls into gRPC calls defined in `proto/`. Bodies are JSON; errors come back as `{"error": "..."}`.

| Method | Path | Body | Success |
| --- | --- | --- | --- |
| `GET` | `/reservations` | | `200` with all reservations |
| `POST` | `/reservations` | `{"name":"Ana","date":"12/24/2099"}` (`MM/DD/YYYY`) | `201` with the reservation |
| `GET` | `/reservations/{id}` | | `200` with the reservation |
| `PUT` | `/reservations/{id}` | `{"name", "date"}` | `200` with the reservation |
| `DELETE` | `/reservations/{id}` | | `204` |

gRPC `INVALID_ARGUMENT` becomes `400`, `NOT_FOUND` `404`, and an unreachable service `503`/`504`. Run the Gateway tests with `npm test` in `api-gateway/`.

Start the stack from the repository root with (the first build takes about 3–4 minutes because of the R packages):

```powershell
docker compose up --build
```

## API tests and expected output

Once running, open the frontend at `http://localhost:8081` or test the API Gateway (`http://localhost:8080`) directly:

**Windows (PowerShell):**

```powershell
# Create (201 Created)
$created = Invoke-RestMethod -Method Post -Uri http://localhost:8080/reservations -ContentType "application/json" -Body '{"name":"Alice","date":"12/24/2099"}'
$created
# Expected: id: ..., name: Alice, date: 12/24/2099

# Read (200 OK)
Invoke-RestMethod -Uri "http://localhost:8080/reservations/$($created.id)"
# Expected: same id, name Alice, date 12/24/2099

# List (200 OK)
Invoke-RestMethod -Uri http://localhost:8080/reservations
# Expected: list containing { id: ..., name: Alice, date: 12/24/2099 }

# Update (200 OK)
Invoke-RestMethod -Method Put -Uri "http://localhost:8080/reservations/$($created.id)" -ContentType "application/json" -Body '{"name":"Alice","date":"12/26/2099"}'
# Expected: id: ..., name: Alice, date: 12/26/2099

# Delete (204 No Content)
Invoke-WebRequest -Method Delete -Uri "http://localhost:8080/reservations/$($created.id)" | Select-Object StatusCode
# Expected: StatusCode: 204
```

Responses also include suite_id, end_date, and guests; expected outputs below show the core fields.

**Linux / macOS (curl):**

```bash
# Create (201 Created)
curl -X POST http://localhost:8080/reservations -H "Content-Type: application/json" -d '{"name":"Alice","date":"12/24/2099"}'
# Expected: {"id":"...","name":"Alice","date":"12/24/2099"}

# Copy the id returned by create:
id="REPLACE_WITH_CREATED_ID"
# Read (200 OK)
curl "http://localhost:8080/reservations/$id"
# Expected: same id, name Alice, date 12/24/2099

# List (200 OK)
curl http://localhost:8080/reservations
# Expected: [{"id":"...","name":"Alice","date":"12/24/2099"}]

# Update (200 OK)
curl -X PUT "http://localhost:8080/reservations/$id" -H "Content-Type: application/json" -d '{"name":"Alice","date":"12/26/2099"}'
# Expected: {"id":"<id>","name":"Alice","date":"12/26/2099"}

# Delete (204 No Content)
curl -i -X DELETE "http://localhost:8080/reservations/$id"
# Expected: HTTP/1.1 204 No Content
```

If you have old database volumes from an earlier run, reset them first with `docker compose down --volumes`.

Stop the stack with `docker compose down`. Add `--volumes` only when intentionally deleting the persisted reservation data.

## Clean rebuild and browser persistence check

Run from the repository root (this intentionally deletes existing reservation data):

```sh
docker compose down --volumes
docker compose up --build
```

The first build takes about 3–4 minutes because it installs and compiles the R packages; cached builds are faster. Wait for the Gateway and all four gRPC services to start.

1. Open http://localhost:8081 and open the browser Network panel, filtering for reservations.
2. Create a booking for Alice in Suite 2, two guests, 12-24-2099 through 12-25-2099. Expect POST /reservations (201), followed by GET (200). The card shows December 24-25.
3. Reload. Expect GET (200). Use the pencil button and verify Alice, Suite 2, two guests, and both dates remain.
4. Edit the name and dates, then Update. Expect PUT (200), followed by GET (200). Reload and verify the edited values.
5. Select the booking and Delete. Expect DELETE (204), followed by GET (200). Reload: the booking stays absent, including when the API list is empty.
6. Repeat after the clean rebuild above. No action should report API offline or local-only success. A failed write now displays an error and leaves the form available for retry.

API dates are MM/DD/YYYY; form inputs use MM-DD-YYYY. The frontend accepts both slash-formatted API dates and legacy ISO YYYY-MM-DD responses. Suite, end date, and guest count are optional API fields (suite_id, end_date, guests) persisted in the read database; omitted fields default to Suite 1, the start date, and one guest.

For the demo, use future dates (as in the examples above). Both create and update reject past start dates, including edits to bookings that have already started. Optional end_date values are validated before either write service is called.
