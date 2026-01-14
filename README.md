# 🚗 Car Rental Microservices System

A robust, distributed system designed to manage vehicle rentals using a modern **Service-Oriented Architecture (SOA)**. The project moves away from traditional monolithic design, embracing decoupled microservices to ensure scalability, security, and maintainability.

> 📄 **Full Documentation:** For a deep dive into the architectural decisions, C4 models, and implementation details, please refer to the official project report: [**Microservices-based Car Rental System Documentation.pdf**](./docs/Microservices-based%20Car%20Rental%20System%20Documentation.pdf).

---

## 🎯 Project Overview

The system creates a digital environment where users can securely register, authenticate, and browse a fleet of vehicles. The backend handles complex logic by splitting responsibilities into distinct domains, communicating asynchronously to ensure high performance.

### Key Features
* **Microservices Architecture:** Business logic is split into independent services (Users, Cars, Hosts).
* **Event-Driven Design:** Uses **Apache Kafka** to decouple high-volume operations (like user registration) from background processing.
* **Secure Access:** All resources are protected using **JWT (JSON Web Tokens)** and Spring Security.
* **Data Persistence:** Uses containerized **PostgreSQL** databases with JPA/Hibernate.

---

## 🏗️ Architecture Highlights

The solution is composed of three core services:

1.  **User Service (Port 8080):** The identity provider. It handles secure registration and login, acting as the entry point for user data.
2.  **Car Service (Port 8081):** The inventory manager. It allows viewing and managing vehicles, strictly protected by authentication tokens.
3.  **Host Service (Port 8082):** The background processor. It listens to system events via Kafka to handle downstream tasks without blocking the user experience.

All components are containerized using **Docker**, ensuring the environment is consistent and isolated.

---

## 🛠️ Technology Stack

* **Language:** Java 17
* **Framework:** Spring Boot 3.4
* **Messaging:** Apache Kafka & Zookeeper
* **Database:** PostgreSQL
* **Security:** Spring Security & JWT
* **Containerization:** Docker & Docker Compose

---
