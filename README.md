# Anonymous Student Feedback System

A Java-based Anonymous Student Feedback System developed as a group project for the Object-Oriented Programming module at the Sri Lanka Institute of Information Technology (SLIIT).

## 1. Project Overview

The system is designed to collect student feedback anonymously about lecturers and academic modules.

It provides a foundation for managing:

- Lecturers and academic modules
- Semesters and feedback sessions
- Feedback questions
- Anonymous student responses
- One-time access codes
- Staff accounts and roles
- Statistical reports and audit records

The project is being developed collaboratively by multiple groups. Each group is responsible for a separate system component.

## 2. Technologies Used

| Technology | Version / Purpose |
|---|---|
| Java | 26 (configured Maven compiler release) |
| Maven | Project build and dependency management |
| MySQL | 8.4 |
| JDBC | Database connectivity |
| MySQL Connector/J | 9.2.0 |
| NetBeans IDE | Development environment |

## 3. Repository Structure

```text
CompanyCFeedbackSystem/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/mycompany/
│       │       ├── companycfeedbacksystem/
│       │       ├── model/
│       │       ├── repository/
│       │       ├── service/
│       │       └── database/
│       │
│       └── resources/
│           ├── config.properties.example
│           └── config.properties
│
├── schema.sql
├── DATABASE_HANDOVER.md
├── CompanyC_Feedback_ER_Diagram.png
├── pom.xml
└── README.md
```

Note: `config.properties` is a local configuration file and should not be committed to GitHub.

## 4. Database Structure

Database name: `companyc_feedback`

The database contains the following 10 tables:

| Table | Purpose |
|---|---|
| `lecturers` | Stores lecturer information |
| `modules` | Stores academic module information |
| `semesters` | Stores semester details |
| `feedback_sessions` | Stores feedback session information |
| `questions` | Stores questions belonging to feedback sessions |
| `access_codes` | Stores hashed access codes and usage status |
| `responses` | Stores submitted feedback answers |
| `staff_users` | Stores staff account information and roles |
| `reports` | Stores generated report information |
| `audit_logs` | Records staff activities |

For database relationships and constraints, refer to:

- `schema.sql`
- `DATABASE_HANDOVER.md`
- `CompanyC_Feedback_ER_Diagram.png`

## 5. Anonymous Feedback Design

Anonymity is an important design requirement.

The database is designed with the following principles:

- The `responses` table does not store student IDs.
- The `responses` table does not store access-code references.
- Access codes are stored separately in the `access_codes` table.
- Access codes are stored as hashes.
- Responses are associated with feedback sessions and questions rather than individual students.

This separation helps prevent submitted feedback from being directly linked to individual students through their access codes.

## 6. Setting Up the Project

### Prerequisites

Install the following software:

1. JDK 26 or a compatible JDK supporting the configured Java release.
2. Apache Maven.
3. MySQL Server 8.4.
4. NetBeans IDE (recommended).

### Step 1: Clone the repository

Open Terminal and execute:

```bash
git clone https://github.com/nandunsiriwardhana/anonymous-student-feedback-system.git
```

Open the cloned project in NetBeans as a Maven project.

### Step 2: Create the database

Start your MySQL server.

From the project root directory, execute:

```bash
mysql -u root -p < schema.sql
```

Enter your MySQL root password when prompted.

This script creates the `companyc_feedback` database and its tables.

Alternatively, execute `schema.sql` using a MySQL client such as DBeaver.

### Step 3: Configure database credentials

Navigate to:

```text
src/main/resources/
```

Copy the example configuration file:

```bash
cp src/main/resources/config.properties.example src/main/resources/config.properties
```

Open `config.properties` and update your local MySQL credentials:

```properties
db.url=jdbc:mysql://localhost:3306/companyc_feedback
db.username=YOUR_MYSQL_USERNAME
db.password=YOUR_MYSQL_PASSWORD
```

Each developer must configure their own local database credentials.

**Important:** Never commit or share your actual `config.properties` file or database password.

### Step 4: Build the project

From the project root directory, execute:

```bash
mvn clean install
```

Maven will download the required dependencies and compile the project.

### Step 5: Run the application

Open the project in NetBeans.

Locate the main class:

```text
com.mycompany.companycfeedbacksystem.CompanyCFeedbackSystem
```

Run the main class to initialize the database components and sample data.

## 7. G10 Database and Repository Components

G10 is responsible for Database and Repository Development.

The implemented components include:

| Component | Responsibility |
|---|---|
| `DatabaseConnection.java` | Establishes JDBC connections |
| `DatabaseSchema.java` | Creates database tables |
| `SampleData.java` | Inserts sample development data |
| `Repository.java` | Defines common repository operations |
| `ModuleRepository.java` | Handles module database operations |
| `SessionRepository.java` | Handles feedback session database operations |
| `ModuleService.java` | Provides module-related service operations |
| `SessionService.java` | Provides feedback-session-related service operations |
| `Module.java` | Represents an academic module |
| `FeedbackSession.java` | Represents a feedback session |

The repository layer provides methods such as:

- `save()`
- `findById()`

The repositories use JDBC, prepared statements, and `Optional` for handling database operations and missing records.

## 8. Sample Data

The `SampleData.java` class inserts sample records for development and testing.

The existing sample feedback data includes 150 response records:

| Question | Sample responses |
|---|---:|
| Q001 | 30 |
| Q002 | 30 |
| Q003 | 30 |
| Q004 | 30 |
| Q005 | 30 |
| **Total** | **150** |

These records are synthetic development data, not actual student feedback. They do not necessarily represent 150 distinct student submissions.

## 9. Integration Guidelines for Other Groups

All groups should follow these guidelines when integrating their components:

1. Use the existing database schema and table names.
2. Keep database column names consistent.
3. Use the existing model and repository classes where applicable.
4. Coordinate proposed database changes with G10 before modifying the schema.
5. Do not introduce student-identifying information into feedback response records.
6. Use synthetic data during development and testing.
7. Test new components against the shared database structure.

Refer to `DATABASE_HANDOVER.md` for detailed database documentation.

## 10. Testing and Verification

The following SQL commands can be used to verify the database.

Check available tables:

```sql
USE companyc_feedback;
SHOW TABLES;
```

Check the total number of responses:

```sql
SELECT COUNT(*) FROM responses;
```

Count responses for each question in a session:

```sql
SELECT question_id, COUNT(*) AS total_answers
FROM responses
WHERE session_id = 'FS001'
GROUP BY question_id
ORDER BY question_id;
```

The project also includes manual repository test programs:

- `RepositoryTest.java`
- `SessionRepositoryTest.java`

## 11. GitHub Repository

Project source code and documentation:

https://github.com/nandunsiriwardhana/anonymous-student-feedback-system

All group members should use this repository as the shared project foundation.

---

**Project:** Anonymous Student Feedback System
**Institution:** Sri Lanka Institute of Information Technology (SLIIT)
**Module:** Object-Oriented Programming
**Database and Repository Development:** G10
