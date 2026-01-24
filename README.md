# Comment-to-Ticket-Triage
A fictional platform that collects user comments. Some comments are just compliments, but others are real issues that should become support tickets.
# Table of Contents
1. [Features](#features)
2. [Tech Stack](#tech-stack)
3. [Getting Started](#getting-started)
4. [Configuration](#configuration)
5. [Usage](#usage)
6. [Database](#database)
7. [Swagger UI](#swagger-ui)
# Features
Classifies user comments as Comment or Ticket.

Automatically generates ticket details: category, priority, summary.

Stores all entries in an in-memory H2 database.

Integrates with HuggingFace Inference API for AI-based classification.

JSON-only structured output for consistent function calls.
# Tech Stack
Backend: Java, Spring Boot

Database: H2 (in-memory)

AI Service: HuggingFace Inference API

JSON Processing: Jackson

Logging: Lombok + SLF4J
# Getting Started
Installation

Clone the repository:

`git clone <your-repo-url>
cd <your-project-folder>`


Create a .env file in the root of your project and add your HuggingFace API key:

`HUGGINGFACE_API_KEY=<YOUR_API_KEY>`


Build the project:

`mvn clean install`


Run the application:

`mvn spring-boot:run`
# Configuration
Configure your HuggingFace API and model in application.properties:

`spring.config.import= optional:file:.env[.properties]
spring.main.allow-bean-definition-overriding=true
spring.datasource.url=jdbc:h2:mem:clientComments
spring.datasource.driver-class-name= org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect= org.hibernate.dialect.H2Dialect
spring.jpa.properties.hibernate.format_sql= true
spring.ai.huggingface.chat.url=https://router.huggingface.co/v1/chat/completions
spring.ai.huggingface.chat.api-key=${HUGGINGFACE_TOKEN}
spring.ai.model.chat=meta-llama/Llama-3.1-8B-Instruct:novita`
# Usage
Send a JSON payload to classify a comment:

`{
"title": "High delay",
"comment": "Everything feels so slow"
}`

Example responses:
* saveComment

 ` {
  "id": 1,
  "title": "High delay",
  "comment": "Everything feels so slow"
  }`
* saveTicket

`  {
  "id": 1,
  "title": "Horrible delay",
  "category": "other",
  "priority": "low",
  "summary": "Everything feels slow"
  }`
# Database
H2 is in-memory; data resets on application restart.

Default table mapping uses JPA entities for Comment and Ticket.

Console is enabled for debugging:

`URL: jdbc:h2:mem:clientComments
Username: sa
Password: <empty>`
# API Endpoints


POST	/comments	- Send a CommentDto for classification

GET	/comments	- Show all saved comments

GET	/tickets	- Show all saved tickets

GET	/tickets/{id} - Show a ticket by ID
# Swagger UI
You can test all endpoints interactively using Swagger UI. After running the application, visit:

http://localhost:8080/swagger-ui/index.html

This allows you to send requests, see responses, and explore the API without writing any client code.
