# 🧠 MindPlace AI

### **AI-Powered Interactive Memory Palace for Personalized Learning**

> Transform any study topic into a visual memory palace and make learning more engaging, structured, and memorable.

[![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge\&logo=openjdk)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen?style=for-the-badge\&logo=springboot)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.x-blue?style=for-the-badge\&logo=mysql)](https://www.mysql.com/)
[![HTML5](https://img.shields.io/badge/HTML5-E34F26?style=for-the-badge\&logo=html5\&logoColor=white)](https://developer.mozilla.org/en-US/docs/Web/HTML)
[![CSS3](https://img.shields.io/badge/CSS3-1572B6?style=for-the-badge\&logo=css3\&logoColor=white)](https://developer.mozilla.org/en-US/docs/Web/CSS)
[![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=for-the-badge\&logo=javascript\&logoColor=black)](https://developer.mozilla.org/en-US/docs/Web/JavaScript)
[![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge\&logo=docker\&logoColor=white)](https://www.docker.com/)
[![Render](https://img.shields.io/badge/Deployed%20on-Render-46E3B7?style=for-the-badge)](https://render.com/)

---

## 🚀 Live Demo

### 🌐 Try MindPlace AI

👉 **[Visit the Live Application] https://mindplace.onrender.com **

> Experience the AI-powered Memory Palace learning system directly through the deployed application.

**Deployment:** Render  
**Database:** Aiven MySQL  
**Backend:** Java + Spring Boot  
**Frontend:** HTML + CSS + JavaScript

## 📌 Table of Contents

* [🎯 About the Project](#-about-the-project)
* [💡 Problem Statement](#-problem-statement)
* [✨ Key Features](#-key-features)
* [🔄 How MindPlace AI Works](#-how-mindplace-ai-works)
* [🏗️ System Architecture](#️-system-architecture)
* [🛠️ Technology Stack](#️-technology-stack)
* [📁 Project Structure](#-project-structure)
* [🚀 Getting Started](#-getting-started)
* [⚙️ Configuration](#️-configuration)
* [🐳 Docker Deployment](#-docker-deployment)
* [☁️ Production Deployment](#️-production-deployment)
* [🗄️ Database](#️-database)
* [🔐 Security](#-security)
* [📸 Screenshots](#-screenshots)
* [🗺️ Future Enhancements](#️-future-enhancements)
* [👩‍💻 Developer](#-developer)
* [📄 License](#-license)

---

## 🎯 About the Project

**MindPlace AI** is an AI-powered learning application designed to help students understand and remember academic concepts using the **Memory Palace technique**.

Instead of studying information only through traditional text-based notes, users can enter a subject or topic and generate an interactive learning experience organized around meaningful visual concepts.

The goal is to make learning:

* 🧠 More memorable
* 🎯 More focused
* 📚 Easier to revise
* 🖼️ More visual
* ⚡ More interactive

MindPlace AI combines a web-based user interface with a Spring Boot backend and MySQL database to provide a complete learning platform.

---

## 💡 Problem Statement

Students often struggle to remember large amounts of theoretical information when preparing for examinations.

Traditional study methods mainly depend on:

* Reading lengthy notes
* Repeated revision
* Memorizing definitions
* Static diagrams
* Searching for information from multiple sources

These approaches can make learning repetitive and difficult to retain.

### 💡 Our Solution

MindPlace AI provides a more engaging approach:

```text
       STUDENT
          │
          ▼
   Enter Study Topic
          │
          ▼
      MindPlace AI
          │
          ▼
   Analyze the Topic
          │
          ▼
 Generate Learning Content
          │
          ▼
 Visual / Memory-Based
    Learning Experience
          │
          ▼
       REVISION
```

---

# ✨ Key Features

## 🧠 1. AI-Powered Learning

Users can enter an academic topic and generate learning content designed around that topic.

Example:

```text
Input:
Operating System

Output:
Memory Palace / Learning Content
        │
        ├── Process Management
        ├── CPU Scheduling
        ├── Memory Management
        ├── File Management
        └── Deadlocks
```

---

## 🏛️ 2. Interactive Memory Palace

The application organizes concepts into a memory-palace-style structure.

Each learning location can represent an important concept, making it easier for students to associate information with memorable visual elements.

```text
                    MEMORY PALACE
                         │
          ┌──────────────┼──────────────┐
          ▼              ▼              ▼
     Location 1      Location 2      Location 3
          │              │              │
      Concept A       Concept B       Concept C
```

---

## 📚 3. Topic-Based Learning

Students can provide different academic subjects and topics.

Examples:

```text
Data Structures
Operating Systems
DBMS
Computer Networks
Java
OOP
Algorithms
```

The system generates learning content based on the selected topic.

---

## 📝 4. Study-Friendly Content

The generated learning experience is designed to help students understand concepts rather than simply display raw information.

Content can be organized into:

* Concepts
* Explanations
* Examples
* Important points
* Visual associations
* Revision material

---

## 🗃️ 5. Persistent Data Storage

MindPlace AI uses MySQL to store application data.

The database provides persistent storage for information such as:

* User information
* Learning content
* Generated memory-palace data
* Application records

---

## 🌐 6. Full-Stack Web Application

MindPlace AI combines:

```text
Frontend
HTML + CSS + JavaScript
        │
        ▼
Backend
Spring Boot
        │
        ▼
Database
MySQL
```

This provides a complete end-to-end web application.

---

## 🐳 7. Dockerized Application

The backend includes a production-ready multi-stage Dockerfile.

The Docker build consists of:

```text
Stage 1
Maven + Java 17
       │
       ▼
Build Spring Boot JAR
       │
       ▼
Stage 2
Java 17 JRE
       │
       ▼
Run Application
```

This keeps the production container lightweight while separating the build environment from the runtime environment.

---

## ☁️ 8. Cloud Deployment

The application is configured for production deployment using:

```text
GitHub
   │
   ▼
Render
   │
   ▼
Docker Container
   │
   ▼
Spring Boot
   │
   ▼
Aiven MySQL
```

The application dynamically uses the `PORT` environment variable provided by the hosting platform.

---

# 🔄 How MindPlace AI Works

The complete workflow is:

```text
┌──────────────────────────────┐
│       👩‍🎓 Student            │
│                              │
│  Enters a subject/topic      │
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│       🌐 Frontend            │
│                              │
│ HTML + CSS + JavaScript      │
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│       ⚙️ Spring Boot         │
│                              │
│ Request Processing           │
│ Business Logic               │
│ API Handling                 │
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│       🤖 AI Processing       │
│                              │
│ Topic-based content          │
│ generation / processing      │
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│        🗄️ MySQL              │
│                              │
│ Persistent application data  │
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│       🧠 Mind Palace         │
│                              │
│ Interactive learning output  │
└──────────────────────────────┘
```

---

# 🏗️ System Architecture

MindPlace AI follows a layered full-stack architecture.

```text
                    ┌─────────────────────┐
                    │       USER          │
                    │      Student        │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │      FRONTEND       │
                    │                     │
                    │ HTML                │
                    │ CSS                 │
                    │ JavaScript          │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │     SPRING BOOT     │
                    │                     │
                    │ Controllers         │
                    │ Services            │
                    │ Repositories        │
                    │ Entities             │
                    └──────────┬──────────┘
                               │
                     ┌─────────┴─────────┐
                     │                   │
                     ▼                   ▼
          ┌──────────────────┐  ┌──────────────────┐
          │   AI SERVICE     │  │      MySQL       │
          │                  │  │                  │
          │ AI Processing    │  │ Persistent Data  │
          └──────────────────┘  └──────────────────┘
                     │
                     ▼
          ┌──────────────────────┐
          │  MEMORY PALACE       │
          │  LEARNING OUTPUT     │
          └──────────────────────┘
```

---

# 🛠️ Technology Stack

## Frontend

| Technology | Purpose                   |
| ---------- | ------------------------- |
| HTML5      | Page structure            |
| CSS3       | Styling and responsive UI |
| JavaScript | Client-side interaction   |

## Backend

| Technology      | Purpose                         |
| --------------- | ------------------------------- |
| Java 17         | Backend programming language    |
| Spring Boot     | Backend framework               |
| Spring Data JPA | Database interaction            |
| Hibernate       | ORM                             |
| Maven           | Dependency management and build |

## Database

| Technology | Purpose             |
| ---------- | ------------------- |
| MySQL      | Relational database |
| Aiven      | Cloud-hosted MySQL  |

## AI

| Technology | Purpose                                |
| ---------- | -------------------------------------- |
| AI API     | AI-powered learning/content generation |

> Configure the AI provider through environment variables rather than committing API credentials to GitHub.

## DevOps & Deployment

| Technology | Purpose               |
| ---------- | --------------------- |
| Git        | Version control       |
| GitHub     | Source code hosting   |
| Docker     | Containerization      |
| Render     | Production deployment |
| Aiven      | Cloud database        |

---

# 📁 Project Structure

```text
MindPlace/
│
├── backend/
│   │
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/
│   │   │   │       └── mindplace/
│   │   │   │           │
│   │   │   │           ├── MindPlaceApplication.java
│   │   │   │           │
│   │   │   │           ├── controller/
│   │   │   │           │
│   │   │   │           ├── service/
│   │   │   │           │
│   │   │   │           ├── repository/
│   │   │   │           │
│   │   │   │           ├── entity/
│   │   │   │           │
│   │   │   │           └── ...
│   │   │   │
│   │   │   └── resources/
│   │   │       │
│   │   │       ├── application.properties
│   │   │       └── static/
│   │   │
│   │   └── test/
│   │
│   ├── pom.xml
│   └── Dockerfile
│
├── README.md
└── ...
```

> The exact package names and files may vary depending on the current implementation.

---

# 🚀 Getting Started

## Prerequisites

Before running MindPlace AI locally, install:

* Java 17 or later
* Maven
* MySQL
* Git
* A modern web browser

Optional:

* Docker Desktop
* An AI API key if required by the configured AI service

---

# 📥 Installation

## 1. Clone the Repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

Move into the project directory:

```bash
cd MindPlace
```

---

## 2. Configure MySQL

Create a MySQL database:

```sql
CREATE DATABASE mindplace_db;
```

The application can create/update tables automatically through Hibernate when configured with:

```properties
spring.jpa.hibernate.ddl-auto=update
```

---

## 3. Configure Application Properties

The application uses environment variables for production database configuration.

Example:

```properties
server.port=${PORT:8080}

spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/mindplace_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC}

spring.datasource.username=${DB_USERNAME:root}

spring.datasource.password=${DB_PASSWORD:root123}

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
```

For local development, you can use your local MySQL credentials.

---

# ⚙️ Configuration

## Environment Variables

MindPlace AI supports environment-based configuration.

| Variable         |           Required | Description                              |
| ---------------- | -----------------: | ---------------------------------------- |
| `PORT`           |                 No | Port provided by the deployment platform |
| `DB_URL`         | Yes for production | MySQL JDBC connection URL                |
| `DB_USERNAME`    | Yes for production | MySQL username                           |
| `DB_PASSWORD`    | Yes for production | MySQL password                           |
| `GEMINI_API_KEY` |            If used | Gemini API key                           |
| `OPENAI_API_KEY` |            If used | OpenAI API key                           |

### Example Production Configuration

```text
DB_URL=jdbc:mysql://YOUR_HOST:YOUR_PORT/YOUR_DATABASE?ssl-mode=REQUIRED
DB_USERNAME=YOUR_USERNAME
DB_PASSWORD=YOUR_PASSWORD
GEMINI_API_KEY=YOUR_API_KEY
```

⚠️ **Never commit real passwords or API keys to GitHub.**

---

# ▶️ Running Locally

Navigate to the backend directory:

```bash
cd backend
```

Build the application:

```bash
mvn clean package
```

Run the application:

```bash
mvn spring-boot:run
```

Or run the generated JAR:

```bash
java -jar target/*.jar
```

The application will normally be available at:

```text
http://localhost:8080
```

---

# 🐳 Docker Deployment

MindPlace AI includes a multi-stage Dockerfile.

## Docker Architecture

```text
┌──────────────────────────────────┐
│         BUILD STAGE              │
│                                  │
│ Maven + OpenJDK 17               │
│                                  │
│ pom.xml + source code            │
│             │                    │
│             ▼                    │
│       mvn clean package          │
└────────────────┬─────────────────┘
                 │
                 ▼
          Spring Boot JAR
                 │
                 ▼
┌──────────────────────────────────┐
│         RUNTIME STAGE            │
│                                  │
│ Eclipse Temurin JRE 17           │
│                                  │
│       app.jar                    │
│             │                    │
│             ▼                    │
│       Spring Boot Server         │
└──────────────────────────────────┘
```

## Build the Docker Image

From the `backend` directory:

```bash
docker build -t mindplace .
```

## Run the Container

```bash
docker run -p 8080:8080 mindplace
```

For production, provide environment variables securely:

```bash
docker run \
  -p 8080:8080 \
  -e DB_URL="your_database_url" \
  -e DB_USERNAME="your_username" \
  -e DB_PASSWORD="your_password" \
  mindplace
```

---

# ☁️ Production Deployment

MindPlace AI is configured for deployment using **Render + Docker + Aiven MySQL**.

## Production Architecture

```text
                         INTERNET
                            │
                            ▼
                   ┌─────────────────┐
                   │     RENDER      │
                   │                 │
                   │ Docker Web      │
                   │ Service         │
                   └────────┬────────┘
                            │
                            ▼
                   ┌─────────────────┐
                   │  SPRING BOOT    │
                   │                 │
                   │ Java 17         │
                   │ Spring Boot     │
                   └────────┬────────┘
                            │
                            │ JDBC
                            ▼
                   ┌─────────────────┐
                   │      AIVEN      │
                   │                 │
                   │     MySQL       │
                   └─────────────────┘
```

## Deployment Configuration

Render uses:

```text
Environment: Docker
Root Directory: backend
Docker Build Context Directory: backend/
Dockerfile Path: backend/Dockerfile
Branch: main
```

The application dynamically binds to Render's assigned port using:

```properties
server.port=${PORT:8080}
```

---

# 🗄️ Database

MindPlace AI uses **MySQL** as its relational database.

### Local Database

```text
Host: localhost
Port: 3306
Database: mindplace_db
```

### Production Database

The production database is hosted using **Aiven MySQL**.

The connection is configured through environment variables:

```text
DB_URL
DB_USERNAME
DB_PASSWORD
```

### Hibernate

The project uses Hibernate/JPA for object-relational mapping.

```properties
spring.jpa.hibernate.ddl-auto=update
```

This allows Hibernate to automatically create or update database tables based on the application's entity classes.

---

# 🔐 Security

MindPlace AI follows environment-based configuration for sensitive information.

### Security Practices

* 🔒 API keys are stored as environment variables
* 🔒 Database credentials are not hardcoded for production
* 🔒 Secrets should never be committed to GitHub
* 🔒 Production database uses SSL
* 🔒 Docker runtime does not contain hardcoded credentials
* 🔒 `.env` and secret configuration files should be excluded using `.gitignore`

### Example `.gitignore`

```gitignore
.env
*.env
target/
*.log
.idea/
.vscode/
```

---

# 📸 Screenshots

Add screenshots of your application here.

### 🏠 Home Page
<img width="1920" height="1020" alt="image" src="https://github.com/user-attachments/assets/c539d331-b267-46d0-967c-8e7e8c41077e" />

### 🧠 Memory Palace
<img width="1920" height="1020" alt="image" src="https://github.com/user-attachments/assets/e3771747-b424-48d5-a04e-4debdcde9d5d" />

### 📚 Quiz page
<img width="1920" height="1020" alt="image" src="https://github.com/user-attachments/assets/0e361fd2-1aff-4f73-a740-2597f29f22fe" />



# 🧪 Testing

Before deploying, verify the following:

```text
✓ Application starts successfully
✓ Database connection works
✓ User interface loads correctly
✓ Topic input works
✓ Learning content generation works
✓ Memory palace generation works
✓ Data is stored correctly
✓ Application works after restart
✓ Production environment variables are configured
```

---

# 🛠️ Troubleshooting

## Database Connection Error

If you see:

```text
Driver com.mysql.cj.jdbc.Driver claims to not accept jdbcUrl
```

make sure your production database URL starts with:

```text
jdbc:mysql://
```

and **not**:

```text
mysql://
```

Correct:

```text
jdbc:mysql://HOST:PORT/DATABASE
```

---

## Application Does Not Start on Render

Check:

1. Render deployment logs
2. Dockerfile path
3. Docker build context
4. Environment variables
5. Database credentials
6. Database connectivity
7. Render-assigned `PORT`

---

## Port Configuration

The application supports Render's dynamic port:

```properties
server.port=${PORT:8080}
```

This means:

* Production → uses Render's `PORT`
* Local development → defaults to `8080`

---

# 📈 Performance & Scalability

The current architecture is suitable for academic projects, demonstrations, and small-scale deployments.

Future production improvements can include:

* Connection pool optimization
* Caching
* Asynchronous AI processing
* Database indexing
* Rate limiting
* Centralized logging
* Monitoring and metrics
* Horizontal scaling
* CDN integration for static resources

---

# 🗺️ Future Enhancements

MindPlace AI can be extended with several advanced learning features.

### Phase 1 — Learning Improvements

* [ ] Personalized learning paths
* [ ] Difficulty selection
* [ ] Topic recommendations
* [ ] Revision reminders
* [ ] Bookmark important concepts

### Phase 2 — Interactive Learning

* [ ] AI-generated quizzes
* [ ] Flashcards
* [ ] Multiple-choice questions
* [ ] Progress tracking
* [ ] Score analytics

### Phase 3 — Advanced AI

* [ ] Personalized AI tutor
* [ ] Context-aware explanations
* [ ] Automatic summarization
* [ ] PDF-based learning
* [ ] Question answering from study materials

### Phase 4 — Visualization

* [ ] Richer memory-palace environments
* [ ] Interactive 3D learning spaces
* [ ] Visual concept maps
* [ ] Customizable learning locations
* [ ] Gamification

### Phase 5 — Platform Expansion

* [ ] Student dashboards
* [ ] Teacher/admin dashboards
* [ ] Learning analytics
* [ ] Achievement system
* [ ] Mobile application

---

# 🎓 Academic Value

MindPlace AI demonstrates practical implementation of several important software engineering concepts:

### Backend Development

* Java
* Spring Boot
* REST APIs
* MVC architecture
* Service layer
* Repository pattern

### Database

* MySQL
* SQL
* JPA
* Hibernate
* Entity relationships

### Frontend

* HTML
* CSS
* JavaScript
* API integration
* Dynamic user interfaces

### DevOps

* Git
* GitHub
* Docker
* Cloud deployment
* Environment variables

### Software Engineering

* Layered architecture
* Separation of concerns
* Configuration management
* Production deployment
* Database persistence

---

# 📊 Project Highlights

| Area             | Implementation               |
| ---------------- | ---------------------------- |
| Application Type | AI-Powered Learning Platform |
| Architecture     | Full Stack                   |
| Frontend         | HTML, CSS, JavaScript        |
| Backend          | Java + Spring Boot           |
| Database         | MySQL                        |
| ORM              | JPA + Hibernate              |
| Containerization | Docker                       |
| Source Control   | Git + GitHub                 |
| Cloud Backend    | Render                       |
| Cloud Database   | Aiven                        |
| Runtime          | Java 17                      |

---


# 🤝 Contributing

Contributions, suggestions, and improvements are welcome.

### Steps

```bash
# Fork the repository

# Clone your fork
git clone <YOUR_FORK_URL>

# Create a new branch
git checkout -b feature/new-feature

# Make your changes

# Commit
git add .
git commit -m "Add new feature"

# Push
git push origin feature/new-feature
```

Then open a Pull Request.

---

# 📄 License

This project is available for educational and academic purposes.

If you choose to distribute this project, add an appropriate license such as the MIT License to the repository.

---

#  Acknowledgments

Special thanks to the technologies and platforms used to build and deploy MindPlace AI:

* Java
* Spring Boot
* MySQL
* Hibernate
* Docker
* GitHub
* Render
* Aiven
* AI API services

---

# ⭐ Support the Project

If you find **MindPlace AI** useful or interesting:

⭐ Star the repository
🍴 Fork the project
🐛 Report issues
💡 Suggest improvements

---

## 🧠 MindPlace AI

> **Learn differently. Remember better.**

**An AI-powered memory palace designed to make learning more visual, interactive, and memorable.**
