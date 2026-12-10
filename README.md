# Comment-to-Ticket-Triage

A Spring Boot application that processes user comments and uses AI to distinguish between general feedback and actionable support issues.

The application automatically classifies incoming comments as either `Comment` or `Ticket`. When a comment is identified as a support issue, AI generates relevant ticket information, including its category, priority, and summary.

## Features

- **AI-powered classification:** Distinguishes general comments from actionable support tickets.
- **Automatic ticket generation:** Generates ticket categories, priorities, and concise summaries.
- **Structured AI responses:** Uses JSON-formatted responses for consistent parsing and processing.
- **Persistent entities:** Stores comments and tickets using Spring Data JPA.
- **REST API:** Provides endpoints for submitting comments and retrieving stored comments and tickets.
- **Interactive API documentation:** Supports endpoint testing through Swagger UI.

## Tech Stack

| Component | Technology |
|---|---|
| Language | Java |
| Framework | Spring Boot |
| Database | H2 (in-memory) |
| Persistence | Spring Data JPA / Hibernate |
| AI Integration | Hugging Face Inference API |
| JSON Processing | Jackson |
| API Documentation | Springdoc OpenAPI / Swagger UI |
| Logging | SLF4J / Lombok |

## Getting Started

### Prerequisites

- Java 17 or later
- Maven
- Hugging Face API token

### Installation

Clone the repository:

```bash
git clone <your-repo-url>
cd <your-project-folder>
```

Create a `.env` file in the project root:

```properties
HUGGINGFACE_TOKEN=<YOUR_API_KEY>
```

Build the project:

```bash
mvn clean install
```

Run the application:

```bash
mvn spring-boot:run
```

The application will start at `http://localhost:8080`.

## Configuration

Configure the Hugging Face integration and database in `application.properties`.

Example configuration:

```properties
spring.config.import=optional:file:.env[.properties]

spring.datasource.url=jdbc:h2:mem:clientComments
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=create-drop

spring.ai.huggingface.chat.url=https://router.huggingface.co/v1/chat/completions
spring.ai.huggingface.chat.api-key=${HUGGINGFACE_TOKEN}
spring.ai.model.chat=meta-llama/Llama-3.1-8B-Instruct
```

**Note:** The configured Hugging Face model must be available through a provider enabled for your account.

## Usage

### Submit a comment

Send a POST request to `/comments` with the following JSON payload:

```json
{
  "title": "High delay",
  "comment": "Everything feels so slow"
}
```

The application processes the comment and determines whether it should be stored as a regular comment or converted into a support ticket.

### Example responses

**Regular comment:**

```json
{
  "id": 1,
  "title": "High delay",
  "comment": "Everything feels so slow"
}
```

**Generated ticket:**

```json
{
  "id": 1,
  "title": "Horrible delay",
  "category": "other",
  "priority": "low",
  "summary": "Everything feels slow"
}
```

The exact response depends on the AI classification and generated ticket information.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/comments` | Submit a comment for classification |
| GET | `/comments` | Retrieve all stored comments |
| GET | `/tickets` | Retrieve all generated tickets |
| GET | `/tickets/{id}` | Retrieve a ticket by ID |

## Database

The application uses an in-memory H2 database with Spring Data JPA.

- Comment and Ticket entities are persisted using Hibernate.
- The database is recreated whenever the application restarts.
- SQL logging can be enabled through `spring.jpa.show-sql`.

H2 Console (if enabled):

```text
URL: jdbc:h2:mem:clientComments
Username: sa
Password: <empty>
```

## Swagger UI

Once the application is running, access the interactive API documentation at:

[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

Swagger UI allows you to explore available endpoints, submit requests, and inspect API responses without requiring a separate API client.