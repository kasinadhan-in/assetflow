# ◈ AssetFlow

<p align="center">
  <strong>Asset Management &amp; Lifecycle Tracking</strong><br/>
  A role-based web application for managing organizational assets, employees, assignments, and maintenance in one place.
</p>

<p align="center">
  <img alt="Java 17" src="https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white"/>
  <img alt="Spring Boot" src="https://img.shields.io/badge/Spring%20Boot-4.0.10-6DB33F?logo=springboot&logoColor=white"/>
  <img alt="Thymeleaf" src="https://img.shields.io/badge/View-Thymeleaf-005F0F?logo=thymeleaf&logoColor=white"/>
  <img alt="MySQL" src="https://img.shields.io/badge/Database-MySQL-4479A1?logo=mysql&logoColor=white"/>
  <img alt="Maven" src="https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven&logoColor=white"/>
</p>

---

## Overview

**AssetFlow** is a Spring Boot-based asset management system designed to help an organization keep track of its equipment and resources throughout their day-to-day use. It brings asset records, employee information, assignments, returns, maintenance activity, and inventory reporting into a single web application.

> **Application screenshots:** to be added after the project is run locally.

## Features

| Module | Capabilities |
|---|---|
| 📊 Dashboard | Overview of asset operations |
| 🧾 Asset management | Create, view, update, and search asset records |
| 👥 Employee management | Maintain employee information |
| 🔁 Asset assignments | Assign assets to employees and record returns |
| 🛠️ Maintenance | Track assets under maintenance and their maintenance records |
| 📈 Reports | Asset inventory report with keyword, category, and status filters |
| 🔐 Authentication | Login and role-based access for administrators and employees |

## Technology Stack

- **Language:** Java 17
- **Backend:** Spring Boot 4.0.10, Spring MVC
- **Persistence:** Spring Data JPA, Hibernate
- **Security:** Spring Security
- **Frontend:** Thymeleaf, HTML, CSS
- **Database:** MySQL
- **Build tool:** Maven

## Project Structure

```text
assetflow/
├── AssetFlow/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/assetflow/
│   │   │   │   ├── config/       # Security and initial data setup
│   │   │   │   ├── controller/   # Web request controllers
│   │   │   │   ├── entity/       # JPA entities
│   │   │   │   ├── repository/   # Data access
│   │   │   │   └── service/      # Business logic
│   │   │   └── resources/
│   │   │       ├── static/       # CSS and static assets
│   │   │       └── templates/    # Thymeleaf pages
│   │   └── test/
│   ├── mvnw
│   ├── mvnw.cmd
│   └── pom.xml
└── README.md
```

## Run Locally

### Prerequisites

- JDK 17
- MySQL Server
- Maven (optional; the project includes the Maven Wrapper)

### 1. Clone the repository

```bash
git clone https://github.com/kasinadhan-in/assetflow.git
cd assetflow/AssetFlow
```

### 2. Create the database

In MySQL, create the database:

```sql
CREATE DATABASE assetflow_db;
```

If you have the project's SQL export, import it into `assetflow_db` to load the sample schema/data. Otherwise, the application is configured with Hibernate `ddl-auto=update` to update the schema based on the JPA entities when it starts.

### 3. Configure environment variables

The application reads credentials from environment variables. Set your own local values; do not put passwords in source files.

**Windows PowerShell**
```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
$env:APP_ADMIN_USERNAME="admin"
$env:APP_ADMIN_PASSWORD="choose_a_strong_password"
```

**macOS / Linux**
```bash
export DB_USERNAME=root
export DB_PASSWORD=your_mysql_password
export APP_ADMIN_USERNAME=admin
export APP_ADMIN_PASSWORD=choose_a_strong_password
```

The initial administrator is created only if the configured username does not already exist. The username defaults to `admin`; provide `APP_ADMIN_PASSWORD` before the first run.

### 4. Start the application

**Windows**
```powershell
.\mvnw.cmd spring-boot:run
```

**macOS / Linux**
```bash
./mvnw spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080) after the application starts.

## Configuration Reference

| Variable | Purpose |
|---|---|
| `DB_USERNAME` | MySQL username (defaults to `root`) |
| `DB_PASSWORD` | MySQL password |
| `APP_ADMIN_USERNAME` | Initial administrator username (defaults to `admin`) |
| `APP_ADMIN_PASSWORD` | Initial administrator password |

## Security Notes

- Never commit real database or administrator passwords.
- Use a strong, unique administrator password.
- Keep local environment files out of version control.

---

<p align="center">
  <strong>AssetFlow</strong><br/>
  <sub>Bringing clarity and control to asset operations.</sub>
</p>
