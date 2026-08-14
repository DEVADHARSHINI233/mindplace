# MindPlace AI – AI-Powered Interactive Memory Place for Personalized Learning

**MindPlace AI** is a complete, full-stack web application designed for final-year Computer Science Engineering students. It transforms passive text study materials into interactive, 2D visual memory places based on the ancient **Method of Loci** memory technique.

---

## 1. Problem Statement
Students struggle to retain vast amounts of academic information due to passive reading (textbooks, PDFs, flashcards). Current learning systems lack spatial mapping, visual context, personalization, and intelligent spaced repetition. MindPlace AI addresses this by converting academic topics into structured 2D virtual rooms containing interactive object anchors (e.g. Stacks represented as Books), increasing retention through visual association.

---

## 2. Technology Stack
To satisfy viva evaluation constraints and keep the setup fully explainable for a beginner Java developer:
*   **Frontend**: HTML5, CSS3, JavaScript (Vanilla ES6), Thymeleaf (Spring HTML Integration)
*   **Backend**: Java 17, Spring Boot 3.3.2, Spring MVC, Spring Data JPA, Hibernate ORM
*   **Database**: MySQL Server 8.0
*   **Build Tool**: Maven

*No complex frameworks like React, Angular, Python, or Node.js are used, ensuring a clean, easy-to-defend codebase.*

---

## 3. System Architecture

```
                       [ Student Browser ]
                                |
               HTML5 / CSS3 / JavaScript (Thymeleaf)
                                |  (HTTP Request/AJAX)
                                v
                    [ Spring Boot Controller ]
                                |
                        [ Service Layer ] <-----> [ AI API / Gemini or OpenAI ]
                                |                     (Preloaded Offline Fallbacks)
                     [ Repository Layer (JPA) ]
                                |
                        [ MySQL Database ]
```

---

## 4. Modules
1.  **Authentication**: Simple session-based registration and login using custom Spring `HandlerInterceptor` and SHA-256 password hashing.
2.  **Dashboard**: User stats (places created, streak, average quiz score, concepts learned) and interactive place cards.
3.  **Place Generator**: Accepts a topic or file upload. Integrates optionally with LLM APIs (Gemini/OpenAI) or triggers a preloaded database for core topics (Operating Systems, DBMS, Java, Computer Networks, and Data Structures).
4.  **2D Memory Place**: Visually represents rooms. Selecting rooms loads definitions, real-world examples, and customized mnemonics (Tricks) via asynchronous AJAX.
5.  **Quiz Module**: Shuffles and delivers multiple-choice questions per concept, grading and storing attempts.
6.  **Progress Tracking**: Logs completion timelines and aggregates accuracy scores.
7.  **Spaced Repetition Plan**: Categorizes concepts into *Needs Revision* (<60%), *Improving* (60-80%), and *Mastered* (>=80%) based on quiz performance.

---

## 5. Database Schema (MySQL)

We use a database named `mindplace_db`. Below is the entity relationship:

1.  **users**: User details and hashed credentials.
2.  **places**: Belongs to a user, tracks topic name and completion percentage.
3.  **rooms**: Segmented zones within a place.
4.  **concepts**: Academic definitions, difficulty levels, memory anchor descriptions, and trick text.
5.  **questions**: Multiple-choice items linked to concepts.
6.  **quiz_attempts**: Records scores, timestamps, and percentages.
7.  **learning_progress**: Tracks if a specific user has marked a concept as learned.
8.  **revision_schedules**: Spaced repetition status values (`NEEDS_REVISION`, `IMPROVING`, `MASTERED`).

---

## 6. Installation & Setup Instructions

### Prerequisites
1.  **Java JDK 17** or above installed.
2.  **Maven** installed.
3.  **MySQL Server 8.0** running.

### MySQL Configuration
1.  Open your MySQL Command Line or Workbench:
    ```sql
    CREATE DATABASE mindplace_db;
    ```
2.  By default, the application connects using username `root` and password `root`. If your MySQL credentials differ, open [application.properties](file:///backend/src/main/resources/application.properties) and update:
    ```properties
    spring.datasource.username=YOUR_MYSQL_USERNAME
    spring.datasource.password=YOUR_MYSQL_PASSWORD
    ```

### Spring Boot Configuration & AI Integration (Optional)
The system works out of the box in **Offline Demo Mode**. If you wish to enable custom AI generations, set one of the following environment variables:
*   Windows (Command Prompt):
    ```cmd
    set GEMINI_API_KEY=your_gemini_api_key_here
    ```
*   Windows (PowerShell):
    ```powershell
    $env:GEMINI_API_KEY="your_gemini_api_key_here"
    ```
*(Or use `OPENAI_API_KEY` to connect via OpenAI).*

---

## 7. How to Run
1.  Open your terminal in the `mindplace-ai` folder.
2.  Navigate to the `backend/` directory:
    ```bash
    cd backend
    ```
3.  Build the Maven project:
    ```bash
    mvn clean package
    ```
4.  Start the Spring Boot application:
    ```bash
    mvn spring-boot:run
    ```
5.  Access the web application at:
    `http://localhost:8080/`

---

## 8. Demo Instructions (For Viva Evaluators)
1.  On the Landing Page, click **Explore Demo**.
2.  The evaluator is instantly logged into a Guest session and redirected to the **Data Structures Memory Place**.
3.  Click on the room blocks (Stack Room, Queue Room) to slide open definition panels, view memory anchors (e.g. 📚 Books), and study tricks.
4.  Click **Take Quiz** to test recall. Submit your answers.
5.  Go to the **Revision** and **Progress** pages to see how weak concepts are flagged and progress bars update.

---

## 9. Future Enhancements
*   3D Memory Place visualization using Three.js.
*   Spaced Repetition email reminders using cron schedulers.
*   Spoken mnemonic generation using Text-to-Speech (TTS) APIs.
