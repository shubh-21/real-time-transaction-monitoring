<<<<<<< HEAD
# Real-Time Transaction Monitoring Platform

A backend-heavy, event-driven system built using:
- Java 17
- Spring Boot Microservices
- Apache Kafka
- PostgreSQL
- Docker
- React (dashboard)

## Architecture
- Transaction ingestion via REST
- Asynchronous processing using Kafka
- Alert generation and analytics
- Secure API Gateway

This project demonstrates system design, scalability, and backend engineering principles.
=======
# Real-Time Transaction Monitoring System

An event-driven microservices backend that detects risky financial transactions and generates alerts in real time. Built using Java, Spring Boot, Kafka, and an API Gateway with CQRS architecture.

---

## 1. Architecture Overview

```
                ┌───────────────┐
                │   API Gateway  │
                │     :8089      │
                └───────┬───────┘
                        │
        ┌───────────────┴────────────────┐
        │                                │
┌──────────────┐               ┌─────────────────┐
│ Analytics     │               │ Alert Management│
│ Query Service │               │ Service         │
│ :8083 (READ)  │               │ :8082 (WRITE DB)│
└───────┬───────┘               └────────┬────────┘
        │                                  │
        │                          Kafka Topic: processed-transactions
        │                                  ▲
        │                                  │
┌──────────────┐        Kafka Topic: raw-transactions     ┌──────────────────────┐
│ Transaction   │  ─────────────────────────────────────▶ │ Transaction Processing│
│ Ingestion     │                                         │ Service (Rule Engine)│
│ :8080 (REST)  │                                         │ :8081 (Consumer)     │
└──────────────┘                                         └──────────────────────┘
```

---

## 2. Service Responsibilities

### 1) Transaction Ingestion Service (Port 8080)

* Accepts REST transaction requests
* Validates payload
* Publishes event to Kafka topic: `raw-transactions`
* No database or business logic

---

### 2) Transaction Processing Service (Port 8081)

* Consumes `raw-transactions`
* Applies rule engine (risk scoring)
* Produces `processed-transactions`
* Stateless and horizontally scalable

---

### 3) Alert Management Service (Port 8082)

* Consumes `processed-transactions`
* Generates alerts if risk threshold exceeded
* Stores alerts in database
* Manages alert lifecycle (OPEN / RESOLVED)

---

### 4) Analytics Query Service (Port 8083)

* Read-only APIs (CQRS read model)
* Aggregations and reporting queries
* No Kafka usage
* Optimized for fast queries

---

### 5) API Gateway (Port 8089)

* Single entry point
* Request routing
* Authentication filter (JWT placeholder)
* Rate limiting ready
* Reactive (Spring WebFlux)

---

## 3. Data Flow

1. Client sends transaction → Ingestion Service
2. Event published to Kafka: `raw-transactions`
3. Processing Service consumes and calculates risk score
4. New event published: `processed-transactions`
5. Alert Service consumes and stores alert if risky
6. Analytics Service reads DB for reporting
7. Client queries via API Gateway

---

## 4. How to Run Locally

### Prerequisites

* Java 17+
* Maven
* Apache Kafka (running on localhost:9092)

---

### Start Kafka

```
bin/kafka-server-start.sh config/kraft/server.properties
```

---

### Start Services (in order)

1. Processing Service

```
cd transaction-processing-service
mvn spring-boot:run
```

2. Alert Service

```
cd alert-management-service
mvn spring-boot:run
```

3. Analytics Service

```
cd analytics-query-service
mvn spring-boot:run
```

4. Ingestion Service

```
cd transaction-ingestion-service
mvn spring-boot:run
```

5. API Gateway

```
cd api-gateway-service
mvn spring-boot:run
```

---

### Test End-to-End

Create transaction:

```
curl -X POST http://localhost:8080/transactions \
-H "Content-Type: application/json" \
-d '{
  "transactionId":"tx100",
  "userId":"user1",
  "amount":120000
}'
```

Query alerts:

```
curl http://localhost:8089/api/analytics/users/user1/alerts
```

---

## 5. Design Decisions

### Why Event Driven?

Avoids synchronous coupling and allows independent scaling of services.

### Why Kafka?

* High throughput
* Replay capability
* Consumer groups for scaling
* Durable event log

### Why CQRS?

Separates write-heavy alert generation from read-heavy analytics queries.
Improves performance and scalability.

### Why API Gateway?

Provides single entry point, security, and routing abstraction.
Prevents clients from depending on internal service topology.

### Why Stateless Processing Service?

Allows horizontal scaling without coordination.

### Failure Handling Strategy

* Kafka ensures durability
* Consumer group rebalancing
* Processing is retry-safe

---

## 6. Future Improvements

* Dead Letter Queue (DLQ)
* Redis caching for analytics
* Distributed tracing (Zipkin/OpenTelemetry)
* Postgres production DB
* UI dashboard

---

## Author

Shubham Acharekar
>>>>>>> a74406602b1651942439eb9135628958fed0238b
