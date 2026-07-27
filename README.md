# Spring Boot Rate Limiter

A Spring Boot application implementing multiple rate-limiting algorithms with JWT authentication and Redis integration.

## Features

- Fixed Window Rate Limiter
- Sliding Window Rate Limiter
- Token Bucket Rate Limiter
- Redis-based Distributed Rate Limiting
- JWT Authentication
- User-based Rate Limiting
- Spring Security
- Strategy Design Pattern

## Tech Stack

- Java 21+
- Spring Boot
- Spring Security
- Redis
- JWT
- Maven

## API Endpoints

### Generate JWT

POST /login?username=tarun

### Access Protected API

GET /hello

Header:

Authorization: Bearer <JWT_TOKEN>

## Rate Limit

- 5 requests per minute
- Returns HTTP 429 when the limit is exceeded
