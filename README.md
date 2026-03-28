# High-Performance Concurrent Ticket Booking Server

A high-throughput, thread-safe transaction engine engineered in Java 17 and Spring Boot to manage intense data contention and state mutations under heavy multi-threaded stress. The system successfully isolates financial transactions and inventory states, processing highly concurrent reservation spikes without suffering from race conditions, deadlocks, or data isolation leakages.

## 🚀 Key Architectural Features

* **Concurrency Control & Thread Safety:** Engineered a robust reservation API capable of securely processing 100+ parallel data mutation requests colliding within the exact same millisecond.
* **Pessimistic Concurrency Management:** Mitigated severe race conditions by implementing explicit Database Pessimistic Locking (`PESSIMISTIC_WRITE`), ensuring a strict sequential queuing execution flow during high-contention booking windows.
* **ACID Transaction Guarantees:** Enforced absolute data atomicity across wallet balances and inventory counts by orchestrating transactional boundaries via Spring `@Transactional` metadata rules.
* **Custom Performance Stress-Testing:** Designed and executed a rigorous local stress-test harness utilizing `ExecutorService` thread pools and `CountDownLatch` synchronization gates to evaluate system behavior under maximum parallel load.

---

## 🛠️ Core Technologies & Libraries

* **Language:** Java (JDK 17)
* **Framework:** Spring Boot 3.x
* **Data Access & ORM:** Spring Data JPA / Hibernate[cite: 3]
* **Database:** H2 Relational Database (Configured for transactional tracking)[cite: 3]
* **Build Tool:** Maven[cite: 3]
* **Concurrency Core:** Java Concurrency API (`ExecutorService`, `CountDownLatch`)[cite: 3]

---
## 📊 Performance & Stress-Testing Results

The system was evaluated using a high-contention concurrent execution harness built on the Java Concurrency API (`ExecutorService` and `CountDownLatch`).

### Test Configuration
* **Total Concurrent Requests:** 100 parallel worker threads colliding within the same millisecond.
* **Available Target Inventory:** 1 specific seat row (High Contention Zone).
* **Database Isolation Level:** Read Committed (Enforced via Pessimistic Write Locking).
## 📐 Transactional Lifecycle & Locking Data Flow

```text
[ Request 1 ] ---\
[ Request 2 ] ----+==> [ API Gateway ] ==> [ @Transactional Service Layer ]
[ Request 3 ] ---/                            ||
                                              || (Acquires PESSIMISTIC_WRITE)
                                              \/
                                    [ DB: Ticket Table Row ]
                                    (Locked Sequentially)
                                              ||
                                 [ Atomic Update Wallet/Seats ]
                                              || (Commit & Release Lock)
                                              \/
                                    [ Safe DB State Written ]