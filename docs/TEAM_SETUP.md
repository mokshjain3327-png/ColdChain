# ColdChain – Team Setup Guide

This guide explains how to set up the ColdChain development environment on a new laptop.

Follow the steps in order.

---

## 1. Project Technology Stack

| Technology | Version / Purpose |
|---|---|
| Java | JDK 21 |
| Spring Boot | 4.2.1 |
| Maven | Maven Wrapper 3.10.2 |
| PostgreSQL | 17 |
| Docker Desktop | Latest stable |
| IntelliJ IDEA | Community Edition |
| DBeaver | Community Edition |
| Git | Latest stable |

## 2. Install Required Software

Install the following:

1. Git – https://git-scm.com/downloads
2. JDK 21 – https://adoptium.net/temurin/releases/?version=21
3. Docker Desktop – https://www.docker.com/products/docker-desktop/
4. IntelliJ IDEA Community – https://www.jetbrains.com/idea/download/
5. DBeaver Community – https://dbeaver.io/download/

After installation, restart the laptop if required.

Verify Java and Git:

```powershell
java -version
git --version
docker --version
docker compose version
```

Java should report version 21.

## 3. Get Access to the GitHub Repository

The ColdChain repository is private.

The project owner must add your GitHub username as a collaborator.

Accept the GitHub invitation before cloning.

Repository:

https://github.com/mokshjain3327-png/ColdChain

## 4. Clone the Project

Open PowerShell:

```powershell
cd D:\Projects

git clone https://github.com/mokshjain3327-png/ColdChain.git

cd ColdChain
```

The project structure:

```text
ColdChain/
│
├── backend/
├── frontend/
├── infrastructure/
├── docs/
│
├── .gitignore
└── README.md
```

## 5. Configure PostgreSQL Using Docker

Navigate to:

```powershell
cd infrastructure
```

Create a file named `.env` inside the infrastructure folder.

Add:

```env
DB_PASSWORD=coldchain_dev_password
```

This file is local and must NOT be committed to GitHub.

Start PostgreSQL:

```powershell
docker compose up -d
```

Check the running container:

```powershell
docker ps
```

Expected container name:

```text
coldchain-postgres
```

PostgreSQL configuration:

| Setting | Value |
|---|---|
| Database | coldchain_db |
| Username | coldchain_user |
| Password | coldchain_dev_password |
| Port | 5432 |
| PostgreSQL version | 17 |

Each developer has their own local PostgreSQL database.

## 6. Configure Spring Boot in IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Select Open.
3. Choose the `ColdChain/backend` folder.
4. Wait for Maven dependencies to download.
5. Configure Project SDK as Java 21.

### Configure Run Configuration

Open:

Run → Edit Configurations → BackendApplication

Set Environment Variables:

```text
DB_PASSWORD=coldchain_dev_password
```

Set VM Options:

```text
-Duser.timezone=Asia/Kolkata
```

Save the configuration.

## 7. Start the Backend

Make sure Docker Desktop is running and PostgreSQL is started.

Run `BackendApplication` from IntelliJ.

Alternatively, from the backend folder:

```powershell
.\mvnw.cmd spring-boot:run
```

The backend runs on:

```text
http://localhost:8080
```

Check the health endpoint:

```text
http://localhost:8080/actuator/health
```

Expected response:

```json
{
  "status": "UP"
}
```

## 8. Configure DBeaver

Open DBeaver Community.

Create a new PostgreSQL connection.

Enter:

| Setting | Value |
|---|---|
| Host | localhost |
| Port | 5432 |
| Database | coldchain_db |
| Username | coldchain_user |
| Password | coldchain_dev_password |

Click Test Connection.

If PostgreSQL drivers are requested, download them.

After a successful connection, click Finish.

You can browse the database through:

Databases → coldchain_db → Schemas → public → Tables

## 9. Starting and Stopping the Project

### Start

Start Docker Desktop.

Open PowerShell:

```powershell
cd D:\Projects\ColdChain\infrastructure

docker compose up -d
```

Then run `BackendApplication` in IntelliJ.

### Stop

Stop the Spring Boot application using IntelliJ's Stop button.

To stop PostgreSQL:

```powershell
cd D:\Projects\ColdChain\infrastructure

docker compose stop
```

This stops the container without deleting database data.

Do NOT use `docker compose down -v` unless intentionally deleting the database volume.

## 10. Common Issues

### Issue: PostgreSQL connection refused

Check whether Docker Desktop is running and the PostgreSQL container is healthy.

```powershell
docker ps
```

### Issue: Database password authentication failed

Check the `.env` password and IntelliJ Run Configuration environment variable.

### Issue: Port 5432 already in use

Check whether another PostgreSQL service is running on Windows.

### Issue: Asia/Calcutta timezone error

Ensure the IntelliJ VM option is:

```text
-Duser.timezone=Asia/Kolkata
```

### Issue: Backend port 8080 already in use

Check whether another backend instance is running.

## 11. Git Workflow

Before starting development:

```powershell
git pull origin main
```

Create a feature branch:

```powershell
git checkout -b feature/feature-name
```

After completing and testing the feature:

```powershell
git add .
git commit -m "feat: describe feature"
git push -u origin feature/feature-name
```

Create a Pull Request on GitHub and merge after review.

Do not directly commit unfinished feature work to main.

## 12. Important Rules

- Never commit `.env` files.
- Never commit passwords or secrets.
- Use Java 21.
- Use the Maven Wrapper provided in the repository.
- Do not delete the PostgreSQL Docker volume.
- Pull the latest main branch before starting new work.
- Use feature branches for development.
- Test backend changes before creating a Pull Request.

---

**ColdChain Development Team**

Backend: Spring Boot + PostgreSQL  
Frontend: React  
IoT: ESP32 + DHT22 + Magnetic Reed Switch