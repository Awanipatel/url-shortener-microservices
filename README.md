# URL Shortener Microservices

A microservice-based URL shortener built with Spring Boot.

## Services

| Service | Port | Description |
|---|---|---|
| Eureka Server | 8761 | Service Discovery |
| API Gateway | 8080 | Single entry point |
| URL Service | 8081 | Create short URLs |
| Redirect Service | 8082 | Redirect to original URL |
| Analytics Service | 8083 | Track click analytics |

## Tech Stack
- Java 17
- Spring Boot 3.2.5
- Spring Cloud (Eureka, Gateway)
- MySQL
- Maven

## How to Run
1. Start Eureka Server
2. Start URL Service
3. Start Redirect Service
4. Start Analytics Service
5. Start API Gateway
6. Visit http://localhost:8761 for Eureka Dashboard

## API Endpoints
- POST /api/urls - Create short URL
- GET /{shortCode} - Redirect to original URL
- GET /api/analytics/count/{shortCode} - Get click count
