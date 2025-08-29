# Spring Boot SQL Webhook Solver

This project is a Spring Boot application that demonstrates a workflow for receiving and solving SQL problems via webhooks. The app showcases how to automate interactions with external systems using HTTP, SQL, and JWT authentication.

## Features

- **Webhook Registration:** On startup, the app sends a POST request to an external service to generate a webhook.
- **SQL Problem Solving:** Based on the webhook response, the app solves a SQL problem and stores the result locally.
- **Secure Submission:** The final SQL solution is submitted back to the provided webhook URL, authorized by a JWT token.

---

## How It Works

1. **Startup:**  
   When the application starts, it automatically sends a POST request to register a webhook endpoint.

2. **SQL Problem Processing:**  
   It receives a SQL problem in the webhook response, solves it, and stores the resulting query or data.

3. **Submission:**  
   The app sends the solution (a final SQL query) to the webhook URL, including a JWT token in the Authorization header.

---

## Quick Start

### Prerequisites

- Java 17+
- Maven

### Run the Application

```bash
mvn clean install
java -jar target/bajaj-qualifier-app-0.0.1-SNAPSHOT.jar
```

---

## Configuration

All configurations (API endpoints, tokens, DB connection, etc.) can be set in `application.properties`.

---

## Project Structure

- `WebhookService.java`  
  Handles webhook registration, SQL solution, and submission.
- `GenerateWebhookRequest.java`  
  Model for the webhook registration request.
- `SubmitQueryRequest.java`  
  Model for sending the SQL solution.
- `Application.java`  
  Main Spring Boot app entrypoint.

---

## Security

- The SQL solution is submitted to the webhook endpoint using a JWT token for authorization.

---

## License

This project is provided for educational purposes.
