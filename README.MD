# Parcel Delivery Tracking System

A full-stack parcel delivery tracking application developed for the Exchange Telecommunication Limited Junior Full-Stack Developer practical assessment.

The application allows staff to create shipments, manage delivery statuses, and track parcels through a public tracking interface. It also uses Apache Kafka to process shipment status updates and save simulated customer SMS notifications.

## Features

- Create shipments with automatically generated tracking numbers.
- View all shipments.
- Filter shipments by delivery status.
- Update shipment delivery statuses.
- Public parcel tracking with a complete delivery timeline.
- Validate shipment status transitions.
- Publish shipment status updates using Apache Kafka.
- Save simulated customer notifications in an SMS outbox table.
- Responsive React frontend.
- Dockerized application with Nginx reverse proxy.
- Automated backend tests and GitHub Actions CI/CD workflow.

## Technology Stack

### Backend
- Java 21
- Spring Boot 3.5
- Spring Data JPA
- Spring Validation
- Spring Kafka
- PostgreSQL
- Flyway

### Frontend
- React
- JavaScript
- Vite
- Tailwind CSS
- Axios
- React Router

### Infrastructure and DevOps
- Docker
- Docker Compose
- Apache Kafka
- Nginx
- GitHub Actions

## Application Architecture

The backend follows a layered architecture:

- **Controllers:** Handle incoming HTTP requests.
- **Services:** Contain business logic, separated into interfaces and implementations.
- **Repositories:** Handle database operations.
- **DTOs:** Define API request and response structures.
- **Entities:** Represent database records.

The React frontend communicates with the Spring Boot backend through REST APIs. Nginx serves the frontend and proxies API requests to the backend.

## Project Structure

```text
parcel-tracking/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/parceltracking/
│   │   │   └── resources/
│   │   └── test/
│   └── Dockerfile
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   └── routes/
│   ├── Dockerfile
│   └── nginx.conf
├── .env.example
├── compose.yaml
└── README.md
```

## Getting Started

### Prerequisites

- Docker Engine
- Docker Compose

### 1. Clone the Repository

```bash
git clone https://github.com/isaacurba/parcel-delivery-tracking.git
cd parcel-delivery-tracking
```

### 2. Configure Environment Variables

Create your environment file:

```bash
cp .env.example .env
```

Update the environment values if necessary. Do not commit your actual `.env` file.

### 3. Build and Start the Application

```bash
docker compose up --build -d
```

### 4. Access the Application

| Service | Address |
|---|---|
| Frontend | http://localhost |
| Backend API | http://localhost:8080 |
| PostgreSQL | localhost:5434 |
| Kafka | localhost:9094 |

The frontend is served through Nginx, which forwards API requests to the backend.

### 5. Stop the Application

```bash
docker compose down
```

To remove the database volume and stored data:

```bash
docker compose down -v
```

## API Documentation

Base URL: `/api`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/shipments` | Create a shipment |
| GET | `/shipments` | Retrieve all shipments |
| GET | `/shipments?status=IN_TRANSIT` | Filter shipments by status |
| POST | `/shipments/{id}/events` | Add a tracking event |
| GET | `/track/{trackingNumber}` | Public shipment tracking |

### Create Shipment Example

```json
{
  "sender": "Isaac Urban",
  "recipient": "John Kennedy",
  "recipientPhone": "08123456789",
  "destinationCity": "Lagos"
}
```

A unique tracking number is automatically generated when a shipment is created.

### Add Tracking Event Example

```json
{
  "status": "PICKED_UP",
  "location": "Lagos",
  "note": "Parcel picked up successfully"
}
```

## Shipment Status Transitions

The application supports the following shipment statuses:

- `CREATED`
- `PICKED_UP`
- `IN_TRANSIT`
- `OUT_FOR_DELIVERY`
- `DELIVERED`
- `FAILED`

Statuses follow a defined progression. A failed delivery can be retried by moving the shipment from `FAILED` back to `OUT_FOR_DELIVERY`.

Once a shipment reaches `DELIVERED`, no further tracking updates are allowed.

The public tracking endpoint does not expose the recipient's phone number.

## Kafka Notification Workflow

The application uses an event-driven notification workflow:

1. A shipment status is updated.
2. The backend publishes a `shipment.status_updated` event to Kafka.
3. A Kafka consumer receives the event.
4. The consumer creates a simulated customer notification.
5. The notification is saved in the `sms_outbox` PostgreSQL table.

No actual SMS messages are sent.

## Running Backend Tests

Navigate to the backend directory:

```bash
cd backend
```

Run the test suite:

```bash
./mvnw clean test
```

Tests cover repository operations, service behaviour, shipment status transitions, and tracking functionality.

## CI/CD Pipeline

GitHub Actions is configured to:

- Run backend tests.
- Build the React frontend.
- Build Docker images.
- Include a deployment job for pushes to the `main` branch.

Remote deployment requires a Linux server and the following GitHub repository secrets:

- `DEPLOY_HOST`
- `DEPLOY_USER`
- `DEPLOY_SSH_KEY`
- `DEPLOY_PATH`

When remote server credentials are unavailable, the workflow provides the manual deployment evidence fallback permitted by the assessment.

## Deployment Status

The application has been built and deployed locally using Docker Compose on a Linux (Zorin OS) machine.

Nginx serves the frontend and proxies API requests to the Spring Boot backend.

A public VPS deployment and public live URL have not been configured. Manual deployment evidence will be provided as permitted by the assessment.

## Known Limitations

- SMS notifications are simulated and stored in the `sms_outbox` table. No external SMS provider is integrated.
- Remote VPS deployment and HTTPS configuration remain outstanding.

## AI Tools Used

ChatGPT was used as an AI development assistant for implementation guidance, debugging, code review, documentation, and troubleshooting during development.

## Candidate Information

- **Candidate:** 7
- **Project:** Parcel Delivery Tracking System
- **Assessment:** Junior Full-Stack Developer Practical Assessment
- **Organization:** Exchange Telecommunication Limited