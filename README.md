# Flight Platform Backend

A production-grade, cloud-native backend service built with Spring Boot 3.x and Java 17, implementing a robust, layered architecture for high-throughput flight searching, real-time booking management, and resilient third-party API integration (AviationStack).

Designed with strict adherence to enterprise design patterns, security compliance, and data-access optimizations to handle high-concurrency transactional workloads.

---

## 🏗️ Architectural & Design Patterns

This system is engineered for low latency, predictable scaling, and high maintainability by leveraging clean separation of concerns:

*   **Layered Domain Architecture:** Enforces strict decoupling between the Transport/API layer (`Controllers`/`DTOs`), Business Domain (`Services`), and Data Persistence (`Repositories`/`Entities`).
*   **Decoupled Integration Abstractions:** Third-party upstream communication (AviationStack API) is encapsulated within distinct service wrappers, shielding the core business logic from external API schema drift.
*   **Fail-Fast Configuration Validation:** Leverages externalized configuration profiles with strict environment boundaries. Missing runtime infrastructure secrets intentionally halt application boot, preventing silent failures or insecure misconfigurations in production.

---

## ⚡ Production Optimization & Engineering Highlights

*   **Anti-Pattern Mitigation (OSIV Disabled):** `spring.jpa.open-in-view` is explicitly set to `false`. This prevents the notorious N+1 query problem and eliminates connection pool starvation by ensuring database sessions are strictly bound to `@Transactional` boundaries.
*   **Performance-Oriented Logging:** Database interactions are optimized using formatted SQL output, while raw terminal-blocking standard outputs (`show-sql: true`) are suppressed to protect standard I/O performance under stress.
*   **Defensive Secrets Management:** Zero API keys or database credentials are hardcoded into version control. The system relies entirely on dynamic environment variable substitution with safe local fallback defaults for rapid engineering onboarding.
*   **Integrated Testing Architecture:** Shipped with comprehensive integration test boundaries (`FlightPlatformApplicationTests`) and built-in HTTP client scratchpads (`booking-tests.http`) to ensure fast, deterministic verification of core workflows.

---

## 🛠️ Technology Stack & Ecosystem

*   **Runtime Environment:** Java 17 (LTS)
*   **Framework:** Spring Boot 3.x (Web, Data JPA)
*   **Build & Dependency Management:** Maven Wrapper (`mvnw`)
*   **Database Engine:** PostgreSQL (Driver: `org.postgresql.Driver`)
*   **Code Quality Framework:** Qodana Static Analysis (`qodana.yaml`)

---

## 🚀 Getting Started & Local Development

### 1. Prerequisites
*   Docker / Local PostgreSQL instance running on port `5433`
*   JDK 17

### 2. Environment Variables
To spin up the service locally with live integration capabilities, export your third-party API token:

```bash
export AVIATIONSTACK_API_KEY="your_api_key_here"