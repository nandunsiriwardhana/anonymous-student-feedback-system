# Company C Anonymous Student Feedback System
## Database Handover Documentation

### 1. Overview

The database for the Company C Anonymous Student Feedback System is implemented using MySQL.

**Database name:** `companyc_feedback`

The database supports feedback sessions, questions, anonymous responses, access codes, staff accounts, reports, and audit logs.

### 2. Database Tables

The database contains 10 tables.

| Table | Purpose |
|---|---|
| `lecturers` | Stores lecturer information. |
| `modules` | Stores module information and assigned lecturers. |
| `semesters` | Stores semester names and academic years. |
| `feedback_sessions` | Stores feedback session details and settings. |
| `questions` | Stores questions belonging to feedback sessions. |
| `access_codes` | Stores hashed one-time access codes and their usage status. |
| `responses` | Stores submitted feedback answers. |
| `staff_users` | Stores staff account details and roles. |
| `reports` | Stores generated report information and approval status. |
| `audit_logs` | Records actions performed by staff users. |

### 3. Main Database Relationships

- One lecturer can be assigned to multiple modules.
- One module can have multiple feedback sessions.
- One semester can contain multiple feedback sessions.
- One feedback session can contain multiple questions.
- One question can have multiple responses.
- One feedback session can have multiple access codes.
- One feedback session can have multiple reports.
- One staff user can have multiple audit log records.

### 4. Anonymity and Data Protection

Anonymity is an important design requirement of this system.

- The `responses` table does not store student IDs or personal identifiers.
- Access codes are stored as hashes in the `access_codes` table.
- The `responses` table has no direct foreign key relationship with `access_codes`.
- Responses are associated with their session and question, rather than an individual student.
- The database schema does not include IP addresses or user-agent information in response records.

This separation helps prevent feedback responses from being directly linked to individual students through their access codes.

### 5. Important Database Constraints

- Primary keys uniquely identify records.
- Foreign keys maintain relationships between related tables.
- Question display order must be positive and unique within a feedback session.
- A response must reference a valid question belonging to the same feedback session.
- Rating values must be between 1 and 5 when provided.
- Minimum response thresholds must be at least 1.
- Session end dates must not be earlier than session start dates when both dates are provided.

### 6. Database Setup

The project root contains the `schema.sql` file.

To create the database tables:

1. Start the MySQL server.
2. Connect to MySQL using an account with the required database permissions.
3. Execute the `schema.sql` script.

The script creates the `companyc_feedback` database if it does not already exist and creates the required tables.

### 7. Java Database Connectivity

The Java project uses JDBC to connect to MySQL.

Relevant project components:

- `DatabaseConnection.java` – establishes database connections.
- `DatabaseSchema.java` – creates database tables through Java.
- `SampleData.java` – inserts sample lecturer, module, semester, feedback session, questions, and responses.
- `config.properties` – stores local database connection settings.
- `config.properties.example` – provides a template for configuring the database connection.

**Important:** Do not commit `config.properties` or share actual database passwords. Each developer should configure their own local database credentials.

### 8. Sample Data

The `SampleData.java` class inserts sample records for testing.

The existing sample feedback data contains 150 response records:

- 30 responses for Q001.
- 30 responses for Q002.
- 30 responses for Q003.
- 30 responses for Q004.
- 30 responses for Q005.

These are sample answer records, not necessarily 150 distinct student submissions.

The sample data is intended for development and testing, not as actual student feedback.

### 9. Database Verification

The following SQL queries can be used to verify the database.

**Check the number of tables:**

```sql
SHOW TABLES;
```

**Check the total number of responses:**

```sql
SELECT COUNT(*) FROM responses;
```

**Count responses for each question:**

```sql
SELECT question_id, COUNT(*) AS total_answers
FROM responses
WHERE session_id = 'FS001'
GROUP BY question_id
ORDER BY question_id;
```

### 10. Project Files

| File | Description |
|---|---|
| `schema.sql` | SQL script for creating the database tables. |
| `DatabaseSchema.java` | Java implementation of database table creation. |
| `DatabaseConnection.java` | JDBC database connection component. |
| `SampleData.java` | Sample data insertion component. |
| `config.properties.example` | Example database configuration. |
| `CompanyC_Feedback_ER_Diagram.png` | Exported database ER diagram. |
| `Module.java` and `FeedbackSession.java` | Model classes representing modules and feedback sessions. |
| `Repository.java` | Generic repository interface defining common database operations. |
| `ModuleRepository.java` | Handles database operations related to modules. |
| `SessionRepository.java` | Handles database operations related to feedback sessions. |
| `ModuleService.java` | Provides module-related business logic. |
| `SessionService.java` | Provides feedback-session-related business logic. |

### 11. Notes for Team Integration

- Keep the database table and column names consistent across all team members' code.
- Repository classes should use the existing database schema.
- Do not add student-identifying information to feedback response records.
- Confirm any proposed schema changes with the database team before implementation.
- Use synthetic data for development and testing.


