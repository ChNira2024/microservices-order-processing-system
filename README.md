# 🛒 E-Commerce Microservices System

## 📌 Overview

This project is a **Microservices-based E-commerce System** built using **Spring Boot** and **Spring Cloud**.
It demonstrates real-world architecture including **API Gateway, Service Discovery, Config Server, Circuit Breaker, Redis Caching, Kafka Event-Driven Communication, and Monitoring using Admin Server**.

---

## 🏗️ Architecture

```text
Client
  ↓
API Gateway (Spring Cloud Gateway)
  ↓
-------------------------------
| Order Service               |
| Inventory Service           |
| Payment Service             |
| Notification Service        |
-------------------------------
  ↓
Kafka (Event Streaming)
  ↓
Async Processing (Consumers)

Supporting Services:
- Eureka Server (Service Discovery)
- Config Server (Centralized Config)
- Admin Server (Monitoring)
- Redis (Caching)
```

---

## ⚙️ Tech Stack

* **Backend:** Java 17+, Spring Boot, Spring Cloud
* **Microservices:** REST APIs, OpenFeign
* **Service Discovery:** Eureka
* **API Gateway:** Spring Cloud Gateway
* **Configuration:** Spring Cloud Config Server (Git-based)
* **Messaging:** Kafka (Event-driven architecture)
* **Caching:** Redis
* **Resilience:** Resilience4j (Circuit Breaker)
* **Monitoring:** Spring Boot Admin
* **Build Tool:** Maven

---

## 📦 Microservices

### 🧾 Order Service

* Creates orders
* Calls Inventory Service using Feign Client
* Implements **Circuit Breaker**
* Publishes events to Kafka

---

### 📦 Inventory Service

* Checks product stock
* Uses **Redis caching** for faster response
* Fetches from DB on cache miss

---

### 💳 Payment Service

* Processes payment
* Consumes order events from Kafka

---

### 🔔 Notification Service

* Sends notifications (Email/SMS simulation)
* Triggered via Kafka events

---

### 🌐 API Gateway

* Single entry point for all services
* Routes requests using **Spring Cloud Gateway**
* Load balances using Eureka

---

## 🔄 Key Features

### ✅ Circuit Breaker (Resilience4j)

* Prevents cascading failures
* Provides fallback response when service is down

---

### ✅ Redis Caching

* Improves performance
* Implements **Cache-Aside Pattern**

```text
Check Cache → If Miss → Fetch DB → Store in Cache
```

---

### ✅ Kafka Event-Driven Communication

* Asynchronous processing
* Decouples services

---

### ✅ Centralized Configuration

* All configs managed in Git via Config Server

---

### ✅ Service Discovery (Eureka)

* Dynamic service registration
* Load balancing support

---

### ✅ Monitoring (Admin Server)

* View health, metrics, logs of all services

---

## 🚀 API Flow

### 🔹 Place Order

```text
POST /orders/{productId}
```

### Flow:

```text
Client → API Gateway
        ↓
Order Service
        ↓
Inventory Service (check stock)
        ↓
If available → Save Order
        ↓
Publish Event (Kafka)
        ↓
Payment Service (Consumer)
        ↓
Notification Service (Consumer)
```

---

## 🧪 Sample Request

```bash
POST http://localhost:6001/orders/101
```

### Response:

```text
Order Placed
```

---

## 🛠️ Setup & Run

### 1️⃣ Start Services in Order

1. Config Server
2. Eureka Server
3. Admin Server
4. Kafka & Zookeeper
5. Microservices:

   * Inventory Service
   * Order Service
   * Payment Service
   * Notification Service
6. API Gateway

---

### 2️⃣ Access URLs

* Eureka Dashboard: http://localhost:8761
* Config Server: http://localhost:8888
* Admin Dashboard: http://localhost:9090
* API Gateway: http://localhost:6001

---

## 📊 Monitoring

* View all services in Admin Dashboard
* Check health: `/actuator/health`
* Metrics: `/actuator/metrics`

---

## 🧠 Concepts Covered

* Microservices Architecture
* API Gateway Pattern
* Service Discovery
* Circuit Breaker Pattern
* Event-Driven Architecture
* Distributed Caching (Redis)
* Centralized Configuration
* Monitoring & Observability

---

## 📌 Future Enhancements

* Add JWT Security
* Implement Rate Limiting
* Add Distributed Tracing (Zipkin)
* Use Docker & Kubernetes deployment

---

## 👨‍💻 Author

**Niranjana Charty**
Java Full Stack Developer

---
