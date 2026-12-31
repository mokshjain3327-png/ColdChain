# ColdChain – Phase 1: Facility and Zone Management

**Project:** ColdChain – IoT-Based Temperature and Storage Monitoring Platform  
**Phase:** Phase 1  
**Status:** Core Implementation Completed  
**Backend:** Java 21, Spring Boot, Spring Data JPA, PostgreSQL  
**Database:** PostgreSQL 17  
**API Testing:** Postman

---

# 1. Introduction

ColdChain is an IoT-based temperature and storage monitoring platform designed to monitor temperature conditions and storage environments in facilities such as pharmaceutical warehouses, cold storage centres and distribution facilities.

The main objective is to monitor storage conditions using IoT devices and provide useful information through a web dashboard.

Before implementing IoT device communication and sensor data collection, we need a proper backend structure to represent the physical storage environment.

This is the purpose of Phase 1.

In Phase 1, we implemented the basic storage hierarchy of the ColdChain platform:

**Organization → Facility → Storage Unit → Zone**

This hierarchy will be used in future phases to connect IoT devices with their respective storage locations.

# 2. Objectives of Phase 1

The main objectives were:

1. Create and manage organizations.
2. Create facilities under organizations.
3. Create storage units under facilities.
4. Create zones inside storage units.
5. Establish proper relationships between database tables.
6. Develop REST APIs for CRUD operations.
7. Validate incoming API requests.
8. Store and retrieve data using PostgreSQL.
9. Test APIs using Postman.

# 3. System Architecture

## 3.1 Storage Hierarchy

The following hierarchy was selected:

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
```

### Organization

An organization represents a company or business using ColdChain.

Example:

FrostLine Logistics India

An organization can have multiple facilities.

### Facility

A facility represents a physical location belonging to an organization.

Example:

FrostLine Central Pharma Distribution Centre

A facility belongs to one organization and can contain multiple storage units.

### Storage Unit

A storage unit represents a physical temperature-controlled storage area.

Examples:

- Cold Room
- Freezer
- Refrigerated Room
- Pharmaceutical Refrigerator

A storage unit belongs to one facility and can contain multiple zones.

### Zone

A zone represents a specific temperature-controlled area inside a storage unit.

Example:

Vaccine and Pharma Storage Zone

A zone belongs to one storage unit.

Zones are important because different storage areas may require different temperature conditions. In future phases, temperature thresholds will be configured at the zone level.

# 4. Database Design

PostgreSQL was selected as the relational database because the project contains structured data with clear relationships.

## 4.1 Organizations Table

Stores information about organizations.

| Column | Description |
|---|---|
| id | Unique organization ID |
| name | Organization name |
| created_at | Record creation timestamp |

## 4.2 Facilities Table

Stores physical facilities belonging to organizations.

| Column | Description |
|---|---|
| id | Unique facility ID |
| organization_id | Reference to organization |
| name | Facility name |
| address | Facility address |
| created_at | Record creation timestamp |

`organization_id` is a foreign key referencing `organizations.id`.

## 4.3 Storage Units Table

Stores storage units inside facilities.

| Column | Description |
|---|---|
| id | Unique storage unit ID |
| facility_id | Reference to facility |
| name | Storage unit name |
| unit_type | Type of storage unit |
| created_at | Record creation timestamp |

`facility_id` is a foreign key referencing `facilities.id`.

## 4.4 Zones Table

Stores individual zones inside storage units.

| Column | Description |
|---|---|
| id | Unique zone ID |
| storage_unit_id | Reference to storage unit |
| name | Zone name |
| description | Description of zone |
| created_at | Record creation timestamp |

`storage_unit_id` is a foreign key referencing `storage_units.id`.

## 4.5 Relationship Design

The relationships are:

- One organization can have multiple facilities.
- One facility can have multiple storage units.
- One storage unit can have multiple zones.
- Every facility belongs to one organization.
- Every storage unit belongs to one facility.
- Every zone belongs to one storage unit.

This design supports the initial single-organization demo and can later support multiple organizations.

# 5. Backend Project Structure

The backend follows a feature-based package structure.

```text
com.coldchain.backend
│
├── organization
│   ├── Organization.java
│   ├── OrganizationRepository.java
│   ├── OrganizationService.java
│   ├── OrganizationController.java
│   └── dto
│       ├── OrganizationRequest.java
│       └── OrganizationResponse.java
│
├── facility
│   ├── Facility.java
│   ├── FacilityRepository.java
│   ├── FacilityService.java
│   ├── FacilityController.java
│   └── dto
│       ├── FacilityRequest.java
│       └── FacilityResponse.java
│
├── StorageUnit
│   ├── StorageUnit.java
│   ├── StorageUnitRepository.java
│   ├── StorageUnitService.java
│   ├── StorageUnitController.java
│   ├── enums
│   │   └── StorageUnitType.java
│   └── dto
│       ├── StorageUnitRequest.java
│       └── StorageUnitResponse.java
│
└── Zone
    ├── Zone.java
    ├── ZoneRepository.java
    ├── ZoneService.java
    ├── ZoneController.java
    └── dto
        ├── ZoneRequest.java
        └── ZoneResponse.java
```

## 5.1 Entity Layer

Entities represent database tables.

For example:

- Organization entity represents the organizations table.
- Facility entity represents the facilities table.
- StorageUnit entity represents the storage_units table.
- Zone entity represents the zones table.

JPA annotations are used to map Java classes to database tables.

Important annotations used:

- `@Entity` – Marks a class as a database entity.
- `@Table` – Specifies the database table name.
- `@Id` – Defines the primary key.
- `@GeneratedValue` – Generates IDs automatically.
- `@ManyToOne` – Defines a many-to-one relationship.
- `@JoinColumn` – Specifies the foreign key column.
- `@CreationTimestamp` – Automatically records creation time.
- `@Enumerated(EnumType.STRING)` – Stores enum values as readable strings.

## 5.2 Repository Layer

Repositories handle database operations.

We used Spring Data JPA repositories.

Example:

```java
public interface ZoneRepository
        extends JpaRepository<Zone, Long> {

    List<Zone> findAllByStorageUnit_Id(Long storageUnitId);
}
```

`JpaRepository` provides commonly used operations such as:

- save()
- findAll()
- findById()
- deleteById()
- existsById()

Custom query methods can also be created using method names.

For example, `findAllByStorageUnit_Id()` retrieves all zones belonging to a particular storage unit.

## 5.3 Service Layer

The service layer contains business logic.

Responsibilities include:

- Checking whether parent records exist.
- Creating records.
- Updating records.
- Retrieving records.
- Converting entities into response DTOs.

For example, when creating a zone, the service first checks whether the requested storage unit exists.

This prevents creating a zone with an invalid parent reference.

## 5.4 Controller Layer

Controllers expose REST API endpoints.

They receive HTTP requests, call the appropriate service methods and return responses.

We used:

- `@RestController`
- `@RequestMapping`
- `@PostMapping`
- `@GetMapping`
- `@PutMapping`

## 5.5 DTO Layer

DTO stands for Data Transfer Object.

DTOs are used to control the data received from and returned to APIs.

We created separate request and response DTOs.

Benefits:

- Avoid exposing database entities directly.
- Control which fields users can submit.
- Apply validation.
- Keep API responses consistent.

# 6. Storage Unit Type Using Enum

Storage unit types were implemented using Java enums.

```java
public enum StorageUnitType {
    COLD_ROOM,
    FREEZER,
    REFRIGERATED_ROOM,
    PHARMACEUTICAL_REFRIGERATOR
}
```

### Why Enum?

Storage unit types are predefined values.

Using an enum:

- Prevents arbitrary values.
- Makes the code easier to maintain.
- Provides consistent values for frontend dropdowns.
- Reduces spelling mistakes.

The entity uses:

```java
@Enumerated(EnumType.STRING)
```

This stores readable values such as `COLD_ROOM` in PostgreSQL instead of numeric enum positions.

# 7. REST API Implementation

The backend exposes REST APIs to manage the storage hierarchy.

Base URL:

```text
http://localhost:8080
```

## 7.1 Organization APIs

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /api/organizations | Create organization |
| GET | /api/organizations | Get all organizations |
| GET | /api/organizations/{id} | Get organization by ID |
| PUT | /api/organizations/{id} | Update organization |

### Example: Create Organization

POST:

```text
/api/organizations
```

Request:

```json
{
  "name": "FrostLine Logistics India"
}
```

The API creates an organization and returns its generated ID and creation timestamp.

## 7.2 Facility APIs

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /api/facilities/create | Create facility |
| GET | /api/facilities | Get all facilities |
| GET | /api/facilities/{id} | Get facility by ID |
| PUT | /api/facilities/{id} | Update facility |

### Example: Create Facility

POST:

```text
/api/facilities/create
```

Request:

```json
{
  "organizationId": 3,
  "name": "FrostLine Central Pharma Distribution Centre",
  "address": "Hinjewadi Phase 1, Pune, Maharashtra, India"
}
```

The `organizationId` identifies the organization to which the facility belongs.

## 7.3 Storage Unit APIs

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /api/storage-units/create | Create storage unit |
| GET | /api/storage-units | Get all storage units |
| GET | /api/storage-units/{id} | Get storage unit by ID |
| GET | /api/storage-units/facility/{facilityId} | Get storage units by facility |
| PUT | /api/storage-units/{id} | Update storage unit |

### Example: Create Storage Unit

POST:

```text
/api/storage-units/create
```

Request:

```json
{
  "facilityId": 2,
  "name": "Pharma Cold Storage Unit A",
  "unitType": "COLD_ROOM"
}
```

The storage unit is created under the specified facility.

## 7.4 Zone APIs

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /api/zones/create | Create zone |
| GET | /api/zones | Get all zones |
| GET | /api/zones/{id} | Get zone by ID |
| GET | /api/zones/storage-unit/{storageUnitId} | Get zones by storage unit |
| PUT | /api/zones/{id} | Update zone |

### Example: Create Zone

POST:

```text
/api/zones/create
```

Request:

```json
{
  "storageUnitId": 1,
  "name": "Vaccine Storage Zone",
  "description": "Temperature-controlled area for vaccine inventory and pharmaceutical products."
}
```

### Example: Update Zone

PUT:

```text
/api/zones/1
```

Request:

```json
{
  "storageUnitId": 1,
  "name": "Vaccine and Pharma Storage Zone",
  "description": "Temperature-controlled zone for storing vaccines and pharmaceutical inventory."
}
```

The update API modifies the existing zone instead of creating another record.

**Note:** The IDs shown above are the IDs used during the development tests. Actual IDs should be taken from API responses.

# 8. Request Validation

Bean Validation was used to validate incoming requests.

Important annotations:

- `@NotBlank`
- `@NotNull`
- `@Size`

Example from ZoneRequest:

```java
public record ZoneRequest(

    @NotNull(message = "Storage Unit ID is required")
    Long storageUnitId,

    @NotBlank(message = "Zone name is required")
    @Size(max = 150,
          message = "Zone name cannot exceed 150 characters")
    String name,

    @Size(max = 500,
          message = "Description cannot exceed 500 characters")
    String description

) {}
```

### Why validation is important

Without validation, incorrect or incomplete information could enter the database.

Examples:

- Empty zone name.
- Missing storage unit ID.
- Zone name exceeding the allowed length.
- Description exceeding the allowed length.

Validation helps maintain data quality before saving records.

# 9. API Testing Using Postman

Postman was used to test the REST APIs.

The following testing sequence was followed.

## 9.1 Organization Testing

- Create organization.
- Retrieve all organizations.
- Retrieve organization by ID.
- Update organization.
- Test invalid organization input.

## 9.2 Facility Testing

- Create facility using a valid organization ID.
- Retrieve all facilities.
- Retrieve facility by ID.
- Update facility.
- Verify that the facility belongs to the correct organization.

## 9.3 Storage Unit Testing

- Create storage unit using a valid facility ID.
- Retrieve all storage units.
- Retrieve storage unit by ID.
- Retrieve storage units by facility ID.

## 9.4 Zone Testing

- Create zone using a valid storage unit ID.
- Retrieve all zones.
- Retrieve zone by ID.
- Retrieve zones by storage unit ID.
- Update zone.
- Verify updated data in PostgreSQL.

### Verified Zone Record

The following updated record was verified in PostgreSQL:

- Storage Unit ID: 1
- Zone Name: Vaccine and Pharma Storage Zone
- Description: Temperature-controlled zone for storing vaccines and pharmaceutical inventory.

The create, retrieve and update operations were tested successfully.

# 10. Database Verification

Database records were verified using PostgreSQL queries.

### Organizations

```sql
SELECT *
FROM public.organizations;
```

### Facilities

```sql
SELECT *
FROM public.facilities;
```

### Storage Units

```sql
SELECT *
FROM public.storage_units;
```

### Zones

```sql
SELECT
    id,
    storage_unit_id,
    name,
    description,
    created_at
FROM public.zones;
```

These queries helped confirm that API operations were correctly reflected in PostgreSQL.

# 11. Errors Encountered and Their Solutions

During development, multiple configuration and implementation issues were encountered.

## 11.1 Organization Constructor Error

**Problem:**

The application encountered an issue while creating an Organization object.

**Root cause:**

The Lombok `@Builder` annotation was used, but JPA also requires a no-argument constructor.

**Solution:**

Added:

```java
@NoArgsConstructor
```

along with the required constructor annotations.

**Learning:**

JPA needs a no-argument constructor to instantiate entity objects.

## 11.2 Organization Not Found with ID

**Problem:**

The application returned:

```text
Organization not found with ID: 1
```

**Root cause:**

The requested organization ID was not present in the database being queried.

**Solution:**

Verified the database records and corrected the ID used in the request.

**Learning:**

When creating a child record, always use an existing parent record ID.

## 11.3 PostgreSQL Schema Visibility Issue

**Problem:**

Some database console queries did not show the expected tables or records.

**Root cause:**

The database search path was not pointing to the expected schema.

**Solution:**

Executed:

```sql
SET search_path TO public;
```

The database search path was also configured permanently:

```sql
ALTER DATABASE coldchain_db
SET search_path TO public;
```

**Learning:**

PostgreSQL schemas help organize database objects. The correct schema must be used when querying tables.

## 11.4 PostgreSQL Connection Refused

**Problem:**

Spring Boot could not connect to PostgreSQL on localhost port 5432.

**Root cause:**

The Docker PostgreSQL container was not running.

**Solution:**

Started the container:

```bash
docker start coldchain-postgres
```

Verified its status:

```bash
docker ps
```

**Learning:**

The backend depends on the PostgreSQL service being available before it can start successfully.

## 11.5 Timezone Configuration Error

**Problem:**

PostgreSQL/Flyway reported an invalid timezone value:

```text
Asia/Calcutta
```

**Root cause:**

The timezone value being passed by the Java/database connection environment was not accepted by PostgreSQL.

**Solution:**

The development setup was adjusted to use UTC for database/JDBC operations and to configure the application timezone separately.

The relevant configuration included Hibernate JDBC timezone and Hikari connection initialization settings.

**Learning:**

Timezone configuration matters when storing timestamps, especially in applications involving sensor readings from IoT devices.

For future sensor data, the project will distinguish between the original device timestamp and the backend received timestamp.

# 12. Frontend Integration Perspective

The frontend will be developed using React, Vite and Tailwind CSS.

Phase 1 APIs will support the management screens.

Expected frontend flow:

1. User selects or creates an organization.
2. User creates a facility under the organization.
3. User creates storage units under the facility.
4. User creates zones inside a storage unit.
5. User views and updates existing records.

The frontend can use GET APIs to populate lists and dropdowns.

For example, the storage unit type can be displayed as a dropdown using the predefined enum values.

The frontend does not need direct database access. It communicates with the backend through REST APIs.

# 13. IoT Integration Perspective

Phase 1 creates the foundation for future IoT integration.

In later phases, IoT devices will be registered against zones.

Expected relationship:

```text
Organization
    |
  Facility
    |
 Storage Unit
    |
   Zone
    |
   Device
    |
 Sensor Readings
```

For example:

An ESP32 device with a DHT22 temperature sensor can be assigned to a particular zone.

When the device sends temperature readings:

1. The backend identifies the registered device.
2. The device's zone is identified.
3. The reading is stored with the correct device and zone reference.
4. Zone-specific thresholds can be checked.
5. Alerts can be generated if the temperature is outside the configured range.

The Phase 1 hierarchy makes this possible without requiring the IoT device to send the complete organization and facility hierarchy with every reading.

# 14. Development Decisions

Some important decisions made during Phase 1:

### 14.1 BIGINT IDs

BIGINT-based generated IDs were selected for internal database relationships.

### 14.2 Feature-Based Package Structure

Separate packages were created for organization, facility, storage unit and zone.

This makes the backend easier to understand and maintain as new modules are added.

### 14.3 DTO-Based API Design

Separate request and response DTOs were used instead of exposing entities directly.

### 14.4 Enum for Storage Unit Type

Predefined storage unit types were implemented using Java enums.

### 14.5 Zone-Level Future Thresholds

Temperature thresholds will be associated with zones because different zones can have different storage requirements.

### 14.6 Future Multi-Organization Support

Although the initial demonstration focuses on one organization and its storage hierarchy, the database design supports multiple organizations.

# 15. Phase 1 Completion Summary

The following functionality has been implemented:

| Feature | Status |
|---|---|
| Organization Management | Completed |
| Facility Management | Completed |
| Storage Unit Management | Completed |
| Zone Management | Completed |
| Database Relationships | Implemented |
| REST API Development | Completed |
| Request Validation | Implemented |
| PostgreSQL Integration | Working |
| Postman Functional Testing | Completed |
| Database Verification | Completed |

Core create, retrieve and update operations were implemented and tested.

Advanced security, comprehensive automated testing, production deployment and additional edge-case testing are outside the completed Phase 1 scope.

# 16. Conclusion

Phase 1 established the basic organizational and physical storage structure of ColdChain.

The backend can now manage organizations, facilities, storage units and zones through REST APIs.

The database relationships provide a foundation for future IoT device registration, sensor data ingestion, threshold monitoring and alert generation.

With Phase 1 completed, development can proceed to **Phase 2: Device Management**, where IoT devices will be registered and associated with their respective storage zones.

---

**ColdChain Project Development**  
**Phase 1 – Facility and Zone Management**  
**Status: Core Implementation Completed**