# JPMorgan Midas Core System (Kafka + Spring Boot)

This project is part of the JPMorgan Chase Software Engineering Virtual Experience (Forage). It simulates a backend microservice responsible for processing financial transactions using Kafka, persisting data in a relational database, and integrating external APIs.

---

## 🚀 Features

- Kafka-based message consumption for high-volume transaction processing
- Transaction validation and persistence using Spring Data JPA and H2
- Integration with external REST Incentive API
- Balance updates with business logic enforcement
- REST API for querying user balances
- End-to-end system tested using embedded Kafka and Maven

---

## 🧠 Architecture
Producer → Kafka → Consumer (Spring Boot) → Database (H2)
↓
Incentive API (REST)
↓
Balance Controller



## 🛠️ Tech Stack

- Java 17
- Spring Boot
- Apache Kafka
- Spring Data JPA
- H2 Database
- REST APIs (RestTemplate)
- Maven

---

## 📌 Key Learnings

- Event-driven architecture using Kafka
- Microservices communication patterns
- Database consistency and transaction validation
- External API integration
- Debugging distributed systems

---

## ▶️ How to Run

### 1. Start Incentive API
```bash
Git Bash:
cd services
java -jar transaction-incentive-api.jar

 ### 2.Run Application
Git Bash:
./mvnw spring-boot:run

### 3. Run Tests
Git Bash:
./mvnw test

