# Inventory Service

Inventory Service is a Spring Boot application that manages car dealers and their vehicles. This project demonstrates best practices in Spring Boot, Spring Data JPA, Hibernate ORM, and RESTful API development.

---

## Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [Technologies](#technologies)
- [Architecture](#architecture)
- [Entities](#entities)
- [Database](#database)
- [API Endpoints](#api-endpoints)
- [Getting Started](#getting-started)
- [Data Seeder](#data-seeder)
- [Future Enhancements](#future-enhancements)
- [Interview Tips](#interview-tips)

---

## Project Overview

This application allows managing:

- **Dealers**: Basic dealer information including subscription type.
- **Vehicles**: Vehicles associated with dealers, including price and status.

The system demonstrates:

- One-to-Many relationship between Dealers and Vehicles.
- Lazy loading handling with Hibernate.
- Data initialization using `CommandLineRunner`.
- RESTful APIs for querying dealers and vehicles.

---

## Features

- CRUD operations for Dealers and Vehicles
- Data seeding on application startup
- REST endpoints with proper JSON responses
- Hibernate ORM with automatic table creation
- Enum usage for subscription types and vehicle status

---

## Technologies

- Java 17
- Spring Boot 3.1.4
- Spring Data JPA
- Hibernate ORM 6
- MySQL
- Maven
- Lombok
- Jackson

---

## Architecture

- **Controller Layer**: Handles HTTP requests.
- **Service Layer** (optional): Business logic (can be added for larger projects).
- **Repository Layer**: Spring Data JPA repositories for database access.
- **Entity Layer**: JPA entities for Dealer and Vehicle.
- **Config**: `DataSeeder` for populating initial data.

---

## Entities

### Dealer

| Field            | Type   | Notes                       |
|-----------------|--------|-----------------------------|
| id              | UUID   | Primary Key, Auto-generated |
| tenantId        | String | Not null                    |
| name            | String | Not null                    |
| email           | String | Unique, Not null            |
| subscriptionType| Enum   | BASIC / PREMIUM             |

### Vehicle

| Field    | Type       | Notes                          |
|----------|------------|--------------------------------|
| id       | UUID       | Primary Key, Auto-generated    |
| name     | String     | Not null                       |
| model    | String     | Not null                       |
| price    | BigDecimal | Not null                       |
| status   | Enum       | AVAILABLE, SOLD, etc.          |
| dealer   | Dealer     | Many-to-One relationship       |

---

## Database

- MySQL used as the database.
- Hibernate creates tables automatically.
- Relationships:
    - Dealer (1) → Vehicle (Many)

---

## API Endpoints

### Dealers

- **Get All Dealers**

### Vehicles

- **Get All Vehicles**

---

## Getting Started

Data Seeder

Populates sample dealers and vehicles on startup.

Ensures proper initialization for required fields (price, status).

Handles lazy loading to avoid HibernateProxy serialization issues.