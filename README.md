# saga-orchestration


---Movie Tickets Booking Systems.

## 🧩 Modules Overview

### 1️⃣ Booking Orchestrator
**Role:** Saga Orchestrator (Central Controller)

- Starts the booking saga
- Sends commands to other services
- Listens to events and decides next steps
- Triggers compensation on failure

**Key Packages:**
- `controller` → REST API entry point
- `service` → Saga flow logic
- `config` → Kafka configuration

---

### 2️⃣ Booking Service
**Role:** Booking lifecycle management

- Persists booking data
- Updates booking status based on saga events
- Consumes booking-related events

**Key Components:**
- Kafka consumer (`MovieBookingConsumer`)
- JPA entity (`Booking`)
- Repository & service layers

---

### 3️⃣ Payment Service
**Role:** Payment processing

- Processes payment requests
- Publishes payment success/failure events
- Handles payment-related exceptions

**Key Components:**
- `PaymentEventListener`
- `PaymentEventsProducer`
- `PaymentService`

---

### 4️⃣ Seat Inventory Service
**Role:** Seat reservation management

- Blocks seats on booking request
- Releases seats on payment failure
- Maintains seat status

**Key Components:**
- `SeatReservationConsumer`
- `SeatReserveProducer`
- `SeatInventoryService`
- `SeatInventory` entity

---

### 5️⃣ Movie Booking Commons
**Role:** Shared library across services

- Common DTOs
- Kafka topic constants
- Event definitions

**Includes:**
- `BookingRequest`
- `BookingResponse`
- `BookingCreatedEvent`
- `BookingPaymentEvent`
- `SeatReservedEvent`
- `KafkaConfigProperties`

⚠️ **Must be built first**

---

## 🔄 Saga Flow (Orchestration)

1. Client sends booking request to **Booking Orchestrator**
2. Orchestrator publishes booking command
3. Booking Service creates booking
4. Payment Service processes payment
5. Seat Inventory reserves seats
6. Booking confirmed

### ❌ Failure Handling
- If payment fails → seats released
- If seat reservation fails → payment rollback
- Compensation done via **Kafka events**

---

## 🔐 Transaction Management Strategy

- ❌ No distributed `@Transactional`
- ✅ Local DB transactions per service
- ✅ Rollbacks handled via **compensating events**
- Ensures **eventual consistency**

---

## 🔄 Communication Type

| Type | Usage |
|----|----|
| Async | Kafka event-based communication |
| Sync | Only REST entry point in Orchestrator |

---

## 📑 API Documentation (Swagger)

Swagger is enabled in **Booking Orchestrator**

After starting the service:

