# Global Trade — Supply Chain & Logistics Management System

> A modular Jakarta EE enterprise application for managing international supply chain operations, from purchase orders and shipments to customs clearance and warehouse inventory.

![Jakarta EE](https://img.shields.io/badge/Jakarta%20EE-Enterprise%20Java-E76F00?style=flat-square)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-4169E1?style=flat-square&logo=postgresql&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-ORM-59666C?style=flat-square&logo=hibernate&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Multi--Module-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![GlassFish](https://img.shields.io/badge/GlassFish-7-0078D4?style=flat-square)

<!-- Optional: Add your existing project cover to docs/images/cover.png, then uncomment the next line. -->
<!-- ![Global Trade application showcase](docs/images/cover.png) -->

[Project Overview](#project-overview) · [Features](#key-features) · [Architecture](#system-architecture) · [Enterprise Engineering](#enterprise-engineering) · [Getting Started](#getting-started)

## Project Overview

Global Trade centralizes supply chain activities that would otherwise be managed across separate systems. It connects suppliers, purchase orders, shipments, customs records and warehouse inventory in a single application, with access controlled by operational roles.

Developed as an academic enterprise software engineering project, this first version demonstrates how Jakarta EE business components can support reliable, auditable and maintainable business workflows. Its focus is not just CRUD operations, but also automated monitoring, asynchronous messaging and transaction consistency.

## Key Features

| Business module | Capabilities |
| --- | --- |
| User management | Authentication, user administration and role-based authorization |
| Supplier management | Maintain supplier records, supplied products, lead times and supplier performance information |
| Purchase orders | Manage orders with products, quantities, suppliers and destination warehouses |
| Shipment management | Create shipments and track their progression through the shipment lifecycle |
| Warehouse & inventory | Maintain warehouse-level product stock and update inventory following relevant supply chain events |
| Customs management | Manage customs records, clearance status and deadline monitoring |
| Automated alerts | Send low-stock alerts, customs deadline alerts, shipment notifications and supplier performance reports |
| Audit logging | Record significant business activities for traceability and accountability |

**Shipment lifecycle:** `CREATED` → `PICKED_UP` → `IN_TRANSIT` → `CUSTOMS` → `DELIVERED`

## Technology Stack

| Layer | Technologies |
| --- | --- |
| Web & API | JSP, JAX-RS (REST APIs) |
| Business services | Java, Jakarta EE, Enterprise JavaBeans (EJB) |
| Persistence | Jakarta Persistence (JPA), Hibernate ORM |
| Database | PostgreSQL |
| Messaging & automation | JMS, Message-Driven Beans, EJB Timer Service |
| Security | JWT authentication, role-based authorization, JSP page filter |
| Build & deployment | Apache Maven, Enterprise Archive (EAR), GlassFish 7 |

## System Architecture

The application follows a layered, multi-module architecture. Shared classes, business services and web resources are packaged together into an EAR for deployment on GlassFish. This is a modular enterprise application, not a distributed microservices system.

```mermaid
flowchart TD
    Browser[Web browser] --> Web[Web module: JSP and JAX-RS]
    Web --> Security[JWT authentication and role checks]
    Security --> EJB[EJB module: business services]
    EJB --> JPA[JPA and Hibernate ORM]
    JPA --> DB[(PostgreSQL)]
    EJB --> Audit[Audit and validation interceptors]
    Timer[EJB Timer Services] --> EJB
    Timer --> JMS[JMS notification messaging]
    JMS --> MDB[Message-Driven Beans]
    MDB --> Email[Email notifications]
    Core[Core module: entities, DTOs and enums] -. shared classes .-> Web
    Core -. shared classes .-> EJB
```

### Maven Modules

| Module | Responsibility |
| --- | --- |
| `global-trade-core` | Shared entities, DTOs, enums and common application classes |
| `global-trade-ejb` | Business services, timers, interceptors, transactions and asynchronous notification processing |
| `global-trade-web` | JSP interfaces, JAX-RS resources, authentication and web security |
| `global-trade-ear` | Packages application modules for enterprise server deployment |

## Enterprise Engineering

### 1. Container-managed transactions

A customs clearance operation illustrates why transaction consistency matters. Customs status, warehouse stock and shipment status may need to be updated as part of one business operation.

```mermaid
flowchart LR
    A[Customs clearance] --> B[Update customs status]
    B --> C[Update inventory]
    C --> D[Update shipment status]
    D --> E[Commit transaction]
    B -. failure .-> F[Roll back]
    C -. failure .-> F
    D -. failure .-> F
```

- `REQUIRED` groups related database changes within the transaction context, helping avoid partial updates.
- `REQUIRES_NEW` isolates audit persistence from the main business transaction, allowing an audit record to survive a rollback when written successfully.
- Business services use an injected JPA `EntityManager` within the EJB-managed transaction context.

### 2. Scheduled monitoring and asynchronous notifications

Singleton EJB timer components automate routine checks. JMS supports asynchronous email processing so notification delivery can be handled separately from business operations.

| Timer component | Purpose |
| --- | --- |
| `CustomsTimerService` | Detect delayed customs clearance and send alerts |
| `InventoryMonitorTimerBean` | Monitor inventory levels and notify administrators of low stock |
| `ShipmentTimerService` | Monitor shipment status and notify on completion |
| `VendorPerformanceTimer` | Evaluate supplier performance and send monthly reports |

### 3. Interceptor-based audit and validation

- `AuditLogInterceptor` captures business activity details such as the user, role, action, status and timestamp.
- `SupplierValidationInterceptor` performs supplier-specific validations before relevant business operations.

This separates cross-cutting concerns from core service logic and reduces repetitive code.

### 4. Authentication and authorization

The application uses JWT-based authentication and Jakarta EE authorization to restrict operations by assigned role. The authentication mechanism validates the JWT, `@RolesAllowed` restricts protected API operations, and a JSP page filter protects restricted web pages.

Supported roles:

- `ADMIN`
- `SUPPLIER_COORDINATOR`
- `LOGISTICS_COORDINATOR`
- `WAREHOUSE_MANAGER`
- `CUSTOMS_AGENT`

### 5. Business services and exception handling

- Stateless session beans implement the main supply chain business services.
- Singleton session beans support centralized scheduled monitoring.
- Custom business exceptions and JAX-RS exception mappers provide structured API error handling.

## Database Design

PostgreSQL stores the system's relational business data. JPA and Hibernate map domain entities to database tables, while the EJB layer manages data access and business rules.

The main relationships include:

- A purchase order contains multiple order items and references a supplier.
- A shipment is associated with a purchase order, carrier and warehouse.
- Customs records belong to their related shipment.
- Inventory records associate products with warehouses.
- Supplier-product associations store supplier-specific information such as lead time.

## Getting Started

### Prerequisites

- A JDK compatible with the project's Maven configuration and GlassFish 7
- Apache Maven
- PostgreSQL
- GlassFish 7 application server
- JMS and email service configuration for notification processing

### Local setup

1. Clone the repository:

   ```bash
   git clone https://github.com/RasheedaIdusara/global-trade-supply-chain-management-System.git
   cd global-trade-supply-chain-management-System
   ```

2. Create a PostgreSQL database and configure the persistence settings using the project's `persistence.xml`. Configure the corresponding JDBC resources in GlassFish if required by the persistence unit.
3. Configure JMS destinations and email settings according to the application configuration. Keep database credentials, mail credentials and JWT signing secrets outside public source control.
4. From the Maven parent project directory, build the application:

   ```bash
   mvn clean package
   ```

5. Deploy the generated EAR from the `global-trade-ear` module to GlassFish 7 using its administration console or your IDE.
6. Open the web application using the context root shown in the server deployment configuration. Initialize the necessary database records and user roles according to the project's setup.

> Configuration names, credentials, the application context root and any database initialization steps must match the checked-out source code and your local environment.

## Project Status

This repository represents the Jakarta EE (V1) implementation of Global Trade. The Spring Boot modernization is a separate development effort and is not presented as an implemented feature of this version.

## About the Developer

**Rasheeda Idusara** — BEng (Hons) Software Engineering undergraduate.

- [GitHub](https://github.com/RasheedaIdusara)
- [LinkedIn](https://www.linkedin.com/in/rasheeda-idusara/)
- [Portfolio](https://rasheeda-idusara.vercel.app/)

---

*Academic portfolio project — demonstrating enterprise Java development, modular architecture and integrated supply chain workflows.*
