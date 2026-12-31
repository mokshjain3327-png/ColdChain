# ❄️ ColdChain – IoT-Based Temperature & Storage Monitoring Platform

ColdChain is an IoT-based temperature and storage monitoring platform designed to monitor temperature, humidity, and door-access conditions in temperature-sensitive storage environments.

The platform aims to connect physical storage environments with a centralized web application, enabling continuous monitoring, threshold-based alerts, historical data analysis, and compliance reporting.

The project is being developed with a focus on pharmaceutical storage, cold-chain logistics, warehouses, and other temperature-sensitive environments.

---

## 🎯 Project Objectives

- Monitor temperature and humidity using IoT sensors.
- Monitor storage unit door access using magnetic reed switches.
- Organize storage environments through organizations, facilities, storage units, and zones.
- Store sensor readings and maintain historical records.
- Configure temperature thresholds for individual zones.
- Generate alerts when storage conditions exceed configured limits.
- Provide a centralized dashboard for monitoring storage conditions.
- Generate PDF reports for monitoring and compliance purposes.
- Maintain records of important system activities.

---

## 🏗️ System Architecture

The planned system follows this architecture:

```text
        IoT Hardware Layer
               |
       ESP32 Sensor Node
               |
       -----------------
       |               |
     DHT22          Reed Switch
       |               |
 Temperature &      Door Status
   Humidity             |
       |               |
       -----------------
               |
        HTTP / REST API
               |
        Spring Boot Backend
               |
       ---------------------
       |         |         |
    Validation  Business  Alert
               Logic     Logic
       |         |         |
       ---------------------
               |
          PostgreSQL
               |
        React Web Frontend
               |
        Monitoring Dashboard
```

The backend will handle incoming sensor data, store readings, evaluate configured thresholds, and provide data to the frontend.

---

## 🛠️ Technology Stack

### Backend
- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- REST APIs
- Maven
- Bean Validation

### Database
- PostgreSQL 17
- Docker

### Frontend
- React.js
- Vite
- Tailwind CSS
- Recharts

### IoT Hardware
- ESP32
- DHT22 Temperature and Humidity Sensor
- Magnetic Reed Switch (Door Sensor)

### Development Tools
- IntelliJ IDEA
- Postman
- Docker Desktop
- Git & GitHub

---

## 📂 Project Structure

```text
ColdChain/
│
├── backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/coldchain/backend/
│   │       │       ├── organization/
│   │       │       ├── facility/
│   │       │       ├── StorageUnit/
│   │       │       └── Zone/
│   │       │
│   │       └── resources/
│   │           ├── application.properties
│   │           └── db/migration/
│   │
│   └── pom.xml
│
├── frontend/
│
├── infrastructure/
│
├── docs/
│   └── Phase-1-Facility-and-Zone-Management.md
│
└── README.md
```

---

## 🗄️ Database Architecture

The initial storage hierarchy is:

```text
Organization
     |
     | One-to-Many
     |
  Facility
     |
     | One-to-Many
     |
 Storage Unit
     |
     | One-to-Many
     |
    Zone
     |
     | One-to-Many (planned)
     |
   Device
     |
     | One-to-Many (planned)
     |
 Sensor Readings
```

### Current Database Modules

| Table | Purpose | Status |
|---|---|---|
| organizations | Stores organization information | Implemented |
| facilities | Stores physical facility information | Implemented |
| storage_units | Stores storage unit information | Implemented |
| zones | Stores individual storage zones | Implemented |
| devices | IoT device registration | Planned |
| sensor_readings | Temperature and humidity records | Planned |
| door_events | Door open/close records | Planned |
| thresholds_config | Zone-specific threshold configuration | Planned |
| alerts | Temperature and system alerts | Planned |

---

## 🚀 Current Development Progress

Development is divided into multiple phases to keep implementation organized.

| Phase | Module | Status |
|---|---|---|
| Phase 1 | Facility & Zone Management | ✅ Completed |
| Phase 2 | Device Management | ⏳ Planned |
| Phase 3 | Sensor Data Ingestion | ⏳ Planned |
| Phase 4 | Door Monitoring | ⏳ Planned |
| Phase 5 | Thresholds & Alerts | ⏳ Planned |
| Phase 6 | Authentication & RBAC | ⏳ Planned |
| Phase 7 | WebSocket / Live Updates | ⏳ Planned |
| Phase 8 | Analytics & PDF Reports | ⏳ Planned |
| Phase 9 | Audit, Testing & Deployment | ⏳ Planned |

### Phase 1 – Facility & Zone Management

**Status: Core implementation completed**

Implemented modules:

- Organization Management
- Facility Management
- Storage Unit Management
- Zone Management

Implemented functionality:

- Create organization, facility, storage unit, and zone.
- Retrieve all records.
- Retrieve records by ID.
- Retrieve child records using their parent ID.
- Update existing records.
- Validate incoming API requests.
- Maintain database relationships using foreign keys.
- Persist and verify data using PostgreSQL.

REST APIs have been tested using Postman, and database records have been verified.

Detailed documentation:

[Phase 1 – Facility and Zone Management](docs/Phase-1-Facility-and-Zone-Management.md)

---

## ⚙️ Local Development Setup

### Prerequisites

Make sure the following tools are installed:

- Java 21
- Maven
- Docker Desktop
- Git
- IntelliJ IDEA
- Postman

### 1. Clone the Repository

```bash
git clone https://github.com/mokshjain3327-png/ColdChain.git

cd ColdChain
```

### 2. Start PostgreSQL Using Docker

From the project root, run:

```bash
docker compose up -d
```

Verify the running container:

```bash
docker ps
```

The PostgreSQL container should be available on port `5432`.

### 3. Configure Database Credentials

Configure the database connection in:

```text
backend/src/main/resources/application.properties
```

The database password is supplied through the `DB_PASSWORD` environment variable.

Set the environment variable according to your local development configuration before starting the backend.

Do not commit actual database passwords or other secrets to GitHub.

### 4. Run the Backend

Open the backend folder:

```bash
cd backend
```

Run the application using Maven:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The backend runs on:

```text
http://localhost:8080
```

---

## 🔗 Current REST API Endpoints

Base URL:

```text
http://localhost:8080
```

### Organization Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/organizations` | Create organization |
| GET | `/api/organizations` | Get all organizations |
| GET | `/api/organizations/{id}` | Get organization by ID |
| PUT | `/api/organizations/{id}` | Update organization |

### Facility Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/facilities/create` | Create facility |
| GET | `/api/facilities` | Get all facilities |
| GET | `/api/facilities/{id}` | Get facility by ID |
| PUT | `/api/facilities/{id}` | Update facility |

### Storage Unit Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/storage-units/create` | Create storage unit |
| GET | `/api/storage-units` | Get all storage units |
| GET | `/api/storage-units/{id}` | Get storage unit by ID |
| GET | `/api/storage-units/facility/{facilityId}` | Get storage units by facility |
| PUT | `/api/storage-units/{id}` | Update storage unit |

### Zone Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/zones/create` | Create zone |
| GET | `/api/zones` | Get all zones |
| GET | `/api/zones/{id}` | Get zone by ID |
| GET | `/api/zones/storage-unit/{storageUnitId}` | Get zones by storage unit |
| PUT | `/api/zones/{id}` | Update zone |

API testing is currently performed using Postman.

---

## 🔮 Upcoming Features

The next development stages will focus on:

1. **Device Management:** Register ESP32 devices and associate them with storage zones.
2. **Sensor Data Ingestion:** Receive and store temperature and humidity readings.
3. **Door Monitoring:** Capture door open and close events using magnetic reed switches.
4. **Threshold Management:** Configure temperature and humidity limits for each zone.
5. **Alert Management:** Generate, acknowledge, and resolve alerts.
6. **Authentication:** Introduce Admin, Staff, and Auditor roles.
7. **Live Monitoring:** Provide real-time updates to the frontend.
8. **Analytics & Reports:** Display historical trends and generate PDF reports.
9. **Audit & Deployment:** Improve testing, maintain audit records, and prepare deployment.

---

## 📚 Documentation

Detailed development documentation is maintained inside the `docs/` directory.

| Document | Description |
|---|---|
| [Phase 1 – Facility and Zone Management](docs/Phase-1-Facility-and-Zone-Management.md) | Architecture, database design, backend implementation, REST APIs, testing, and resolved development issues |

Additional documentation will be added as development progresses.

---

## 👨‍💻 Project Development

ColdChain is being developed as a final-year project with a focus on practical backend development, IoT integration, database design, and full-stack application development.

The development process emphasizes:

- Modular backend architecture.
- Clear database relationships.
- REST API design.
- Reliable IoT data handling.
- Practical testing and documentation.
- Future scalability.

---

**ColdChain – Connecting Physical Storage Environments with Intelligent Monitoring.**