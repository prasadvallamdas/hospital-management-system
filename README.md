# 🏥 CareFlow: Enterprise Hospital Management System

CareFlow is an advanced, full-stack enterprise application designed to completely automate end-to-end clinical workflows, secure medical records management, and real-time patient-doctor orchestration. 

Moving far beyond basic CRUD implementations, the platform manages stateless token identities, executes smart resource scheduling to prevent scheduling clashes, tracks operations, and processes production-grade financial transactions.

---

## 💻 Tech Stack

* **Backend Core Architecture:** Java, Spring Boot, Spring Data JPA, Hibernate ORM
* **Security Infrastructure:** Spring Security, JSON Web Tokens (JWT)
* **Database Engine:** SQL
* **Frontend UI Layer:** React (Vite), React Router v6, CSS3
* **Asynchronous Processing:** Client-side Axios Streams transmitting Stateless JSON Payload Objects
* **Payment Gateway:** Razorpay API Integration

---

## 🌟 Features

### 🛡️ Role-Based Access Control (RBAC) & Security
* Enforces a strict tripartite security gate splitting routing configurations and data schemas dynamically for `ROLE_PATIENT`, `ROLE_DOCTOR`, and `ROLE_OWNER`.
* Employs stateless JWT bearer tokens passed seamlessly inside request interceptor headers to protect corporate API paths.

### 🧠 Algorithmic Clash Detection & Scheduling
* Utilizes a custom programmatic validation engine to prevent double-booking of medical staff and clinic rooms across overlapping time brackets.
* Implements background Spring `@Scheduled` worker routines to autonomously clear stale, unapproved consultation tickets.

### 📋 Enterprise Clinical EMR Pipeline
* Operates a deterministic clinical state machine ensuring diagnostic entries can only link to verified active visits.
* Auto-locks medical case profiles the exact moment a doctor compiles a prescription, maintaining strict clinical audit standards.

### 💳 Financial Settlement
* Computes complex multi-tier invoices dynamically by calculating standard base fees alongside itemized pharmaceutical bills and tax structures.
* Secures the checkout channel by validating Razorpay webhook payload hashes against backend to eliminate transaction spoofing.

---

## 🔗 API End Points

### 🔓 Security Access Gateways (Public)
* `POST /api/v1/auth/login` - Authenticates user credentials and issues a secure JWT bearer token string.
* `POST /api/v1/auth/register` - Validates identity uniqueness and securely onboards new profiles into the database.

### 📅 Consultation & Scheduling Pipelines (Secured - Token Required)
* `POST /api/v1/appointments/book` - Evaluates slot availability and files a clean reservation request payload.
* `GET /api/v1/appointments/dashboard` - Streams dynamic row matrices matching the caller's specific token clearance level.

### 💊 EMR & Diagnostic Management (Secured - Strictly Requires `ROLE_DOCTOR`)
* `POST /api/v1/prescriptions/save` - Saves final patient clinical charts and switches appointment lifecycle status to `COMPLETED`.
* `GET /api/v1/prescriptions/history/{id}` - Extracts deeply nested immutable historical medical tracking objects.

### 💳 Financial Billing Gateway (Secured - Strictly Requires `ROLE_PATIENT`)
* `POST /api/v1/payments/order` - Handshakes directly with external Razorpay systems to initialize an audit-tracked payment ledger string.
* `POST /api/v1/payments/verify` - Consumes and verifies incoming cryptographic gateway tokens prior to updating invoice tables to `PAID`.

---

## 📂 Project Structure

```text
careflow-master/
│
├── backend-engine/           # ☕ Spring Boot Java Production Framework
│   ├── controller/          # Rest Endpoints & Inbound API Ingestion Handlers
│   ├── security/            # JWT Filters, Token Parsers, and Security Chains
│   ├── service/             # Pure Business Rules, Calculations & Clash logic
│   ├── repository/          # Spring Data JPA Native & JPQL Data Mapping Layers
│   └── entity/              # Strict Relational Database Schema Mapping Matrices
│
└── frontend-client/          # ⚛️ React Vite Advanced UI Client Application
    ├── src/components/      # Reusable Modular Elements (DataTables, Toast Overlays)
    ├── src/pages/           # Dedicated Dashboard Context Views per Access Role
    ├── src/services/        # Axios Endpoint Configuration & Header Interceptors
    └── src/context/         # Global User State & Token Lifecycle Storage
```

---

## ⚙️ Configuration

**File Path:** `backend-engine/src/main/resources/application.properties`

```properties
spring.application.name=careflow

# Relational Connection Engine Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_management_system?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=org.sql.Driver

# Hibernate Object Relational Lifecycle Rules
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Secure External Financial Gateway Integration Keys
razorpay.key.id=YOUR_RAZORPAY_KEY_ID
razorpay.key.secret=YOUR_RAZORPAY_KEY_SECRET
```

---

## 🗄️ Database Schema

SQL schemas are dynamically parsed and maintained via Hibernate's object-relational mapping interface at boot time.

### Generated Entities Matrix

* **👤 USERS:** System-wide identity map holding encrypted credential paths, user metadata, and specific corporate security role strings (`PATIENT`, `DOCTOR`, `OWNER`).
* **📅 APPOINTMENT:** The foundational relationship hub linking clinic staff to clients while tracking state transitions (`REQUESTED`, `APPROVED`, `COMPLETED`).
* **💊 PRESCRIPTION:** Holds diagnosis logs, drug listings, and individual medicine cost parameters tied directly to completed visits.
* **🧾 INVOICE:** Financial tracking database record summarizing base consulting costs, medication fees, and automated tax calculations.
* **💳 TRANSACTION:** High-fidelity billing table locking down transaction hashes, external Razorpay order identifiers, and settlement flags.

---

## 🏃 How to Run (Local)

1. Open your pgAdmin terminal or command-line terminal interface and instantiate the target environment database shell:
   ```sql
   CREATE DATABASE hospital_db;
   ```
2. Import the backend-engine directory into Eclipse Enterprise Edition as an Existing Maven Project, execute a Maven Force Update to pull dependencies, and run `HospitalManagementSystemApplication.java` as a Spring Boot App. 🚀
3. Launch your command-line workspace inside the frontend-client folder directory, install the package management tree, and fire up the development environment:
   ```
   npm install
   npm run dev   
   ```
4. Access the system gateway via your browser endpoint viewport:
   `http://localhost:5173 🌐`

---

## 📥 Example API Request

### 🔐 Security Sign In & Token Retrieval (`POST /api/v1/auth/login`)

* **Headers:** `Content-Type: application/json`
* **Body:**
```json
{
  "username": "prasad@patient1.com",
  "password": "patient321"
}
```
* **Response Payload Object Stream:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJyb2xlIjoiUk9MRV9QQVRJRU5UIiw... ",
  "username": "Durga Prasad",
  "role": "ROLE_PATIENT"
}
```

---

## 🖥️ Web Frontend

The web frontend is architected as a complete role-based Hospital Management System with distinct, secure user experiences for Patients, Doctors, and Admin/Owners. Each role is served a dedicated dashboard, custom navigation flow, and specific feature modules governed by JWT clearance.

### Patient Portal
The Patient Portal is designed for frictionless healthcare access, allowing patients to onboard, explore hospital resources, book appointments, receive live doctor responses, view clinical prescriptions, process payments, and retrieve generated invoices.

* **Dashboard & Navigation:** Contextual routing for Home, About, Booking, Queries, Contact, and secure Logout modules.
* **Smart Booking Interface:** An intelligent form that captures parameters (Name, Age, Reason, requested slot) and routes them directly to the target doctor's queue.
* **Real-Time Patient Pipeline:** Features live status mutations, instant toast notifications for doctor approvals, interactive prescription cards, Razorpay checkout integration, and automated post-payment bill generation.

### Doctor Portal
The Doctor Portal provides medical staff with a focused clinical dashboard to manage inbound appointment requests, review patient histories, allocate physical rooms, and issue official prescriptions.

* **Interactive Data Views:** Visual analytical dashboards (powered by Recharts) summarizing consultation activity tracking through day, week, and month filters.
* **Queue Management System:** An administrative queue table allowing doctors to evaluate pending requests, accept appointments, and lock down physical room locations in real-time.
* **Clinical EMR Integration:** A secure clinical entry tool used to prescribe medical schedules, apply pharmaceutical costs, and seamlessly close patient charts.

### Admin / Owner Portal
The Admin portal serves as the command center, providing complete hospital-level visibility and management over branches, medical staff, patient pools, logistical vehicles, and financial records.

* **Global Visibility Control:** Sidebar navigation managing the entire hospital network, including doctors, patients, and transport vehicles.
* **Financial Auditing Engine:** Comprehensive read-access data grids that monitor all branch revenues, invoices, and live Razorpay transactional logs.
* **Time-Series Advanced Search:** A robust filtering engine enabling administrators to audit complete hospital interactions and system workflows across specific day or month indexes.

### Role-Based Dashboard Flow

Upon successful authentication, users are intercepted and dynamically routed to their clearance-level dashboard.

| Role | Dashboard | Core Capabilities |
|---|---|---|
| **Patient** | Patient Dashboard | Appointment booking, real-time doctor responses, prescription retrieval, payments, billing |
| **Doctor** | Doctor Dashboard | Queue management, volume analytics, room allocation, clinical EMR entry |
| **Admin/Owner** | Admin Dashboard | Global branch management, staff/patient oversight, financial auditing, system-wide search |

### Operational Workflows

1. **The Appointment Pipeline:** Patient logs in $\rightarrow$ Completes Booking Form $\rightarrow$ Request is securely routed to Doctor Dashboard $\rightarrow$ Doctor reviews and allocates room/time $\rightarrow$ Patient receives a real-time toast notification $\rightarrow$ Post-consultation, Doctor issues a digital prescription $\rightarrow$ Patient views the clinical chart and settles the bill.
2. **The Financial Pipeline:** Accessible exclusively to verified patients. Following prescription generation, the patient initiates a Razorpay checkout. Upon successful cryptographic verification of the webhook, the backend engine generates and serves the final settled invoice to the patient's dashboard.

### Real-Time Interactivity
The frontend architecture is optimized for asynchronous, real-time user interactions. This includes live appointment state updates, instantaneous doctor responses, push toast notifications, and immediate UI refreshes upon prescription generation or payment completion across all role-based dashboards.

---

## 🛡️ Validation and Exception Handling

System stability and data integrity are maintained through a dual-layer validation architecture spanning both the client and server.

* **Corporate Form Constraints (Client-Side):** Form inputs strictly enforce structural compliance checks (e.g., email verification patterns, mandatory field presence, datatype filters). Invalid inputs trigger immediate CSS pseudo-class visual warnings, preventing malformed payloads from reaching the network layer.
* **Centralized Interception Wrapper (Server-Side):** The backend utilizes a custom `@RestControllerAdvice` framework hooked across all inbound threads. This layer acts as a global catch-all for SQL constraint breaches, missing resource exceptions (e.g., `PatientNotFoundException`), or illegal state transitions. It intercepts raw server stack traces and maps them into structured, client-friendly JSON response objects with appropriate HTTP status codes, ensuring the frontend never crashes due to an unhandled backend fault.

---

## 🚀 Future Implementations & Roadmap

To transition this platform from a medium-scale application to a large-scale, enterprise-distributed system, the following architectural upgrades are planned:

### 🏢 Expanded Domain Entities (Branch & Receptionist)
* Introducing a multi-tenant architectural layer to support `Branch` entities, managed by a new `ROLE_RECEPTIONIST`. Receptionists will act as branch-specific operational hubs, handling walk-in appointments, assigning offline treatments, and routing patients to available doctors across different hospital wings.
### 🧠 AI-Driven Diagnostics & Chatbots (Spring AI & RAG)
* Integrating **Spring AI** combined with Retrieval-Augmented Generation (RAG) to build an intelligent medical assistant. This model will securely parse historical hospital EMR data to help doctors reference similar past cases and suggest standard medical protocols based on patient symptoms.
### ☕ Next-Gen Java AI Integrations (JDK 26)
* Leveraging the latest features in upcoming JDK releases (like advanced Vector Math and enhanced pattern matching) to optimize the backend processing of AI-driven patient queries and analytics, reducing overhead and improving inference speeds.
### 🏗️ Microservices Architecture
* Decoupling the current monolithic structure into independent, scalable microservices (e.g., `Identity-Service`, `Booking-Service`, `Billing-Service`). This will utilize Spring Cloud API Gateways, Eureka Service Discovery, and Kafka message brokers to handle high-throughput traffic across global hospital branches.
### 🔄 Agile Lifecycle & Continuous Delivery:
* Transitioning the project management and deployment pipeline to a formal Agile/Scrum methodology. This includes establishing structured two-week sprint cycles, setting up automated CI/CD pipelines (via GitHub Actions) for zero-downtime rolling updates.
### ☁️ Enterprise Cloud Deployment (AWS):
* Migrating the platform infrastructure to a fully managed Amazon Web Services (AWS) ecosystem. This includes migrating the SQL database to Amazon RDS for automated backups, deploying the Spring Boot backend via AWS Elastic Beanstalk (EC2) for auto-scaling load management, and serving the React frontend globally utilizing Amazon S3 paired with the CloudFront CDN for sub-second load times.

---

## 📬 Contact

Feel free to connect for feedback or collaboration:

📧 Email: durgaprasadvallamdas2002@gmail.com
