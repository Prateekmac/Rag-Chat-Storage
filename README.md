# RAG Chat Storage Microservice

Stores chat sessions and messages for a RAG-based chatbot.

## Features
- Create sessions, rename, mark favorite/unfavorite, delete.
- Save messages with sender, content and optional context JSON.
- Retrieve messages with pagination.
- API key authentication via `X-API-KEY` header.
- Rate limiting per API key (Bucket4j).
- Swagger UI, Actuator health endpoints.
- Dockerized with Postgres and Adminer for DB browsing.

## Requirements
- Docker & docker-compose (for local quick start)
- Java 17 and Maven (if building locally)

## Swagger endpoint
- {HOST_NAME}/swagger-ui/index.html