# EN25300001 – Database Design and Configuration

**Project:** Anonymous Student Feedback System  
**Module:** EC2493 – Object Oriented Programming  
**Institution:** SLIIT – Faculty of Engineering  
**Member:** Siriwardhana T.H.N.G.  
**Group:** Company C – Main Group C2 – G10

---

## 1. Contribution Overview

This contribution focuses on the database design, database configuration, persistence-related entity classes and sample data initialization of the Anonymous Student Feedback System.

The database component provides the data structure required to store modules, feedback sessions, questions, anonymous responses, access codes, reports, audit records and email delivery information.

## 2. Responsibilities

The assigned responsibilities include:

- Designing the database schema.
- Implementing database-related entity classes.
- Configuring database connectivity and persistence.
- Preparing sample data for testing and demonstration.
- Supporting integration with the repository and service layers.

## 3. Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate ORM
- H2 Relational Database
- Maven

## 4. Project Structure

```text
src/
└── main/
    ├── java/
    │   └── lk/sliit/feedback/
    │       ├── model/
    │       │   ├── AccessCode.java
    │       │   ├── Answer.java
    │       │   ├── AuditLog.java
    │       │   ├── EmailDeliveryLog.java
    │       │   ├── EmailStatus.java
    │       │   ├── FeedbackResponse.java
    │       │   ├── FeedbackSession.java
    │       │   ├── Module.java
    │       │   ├── Report.java
    │       │   ├── ReportStatus.java
    │       │   └── SessionStatus.java
    │       │
    │       └── service/
    │           └── SampleDataInitializer.java
    │
    └── resources/
        └── application.properties
```

## 5. Database Entity Descriptions

| Entity | Purpose |
|---|---|
| AccessCode | Stores single-use feedback access codes. |
| Answer | Stores individual answers to feedback questions. |
| AuditLog | Records system activities. |
| EmailDeliveryLog | Stores email delivery information. |
| EmailStatus | Represents email delivery statuses. |
| FeedbackResponse | Stores anonymous feedback submissions. |
| FeedbackSession | Represents feedback collection sessions. |
| Module | Stores academic module information. |
| Report | Stores generated feedback report information. |
| ReportStatus | Represents report approval statuses. |
| SessionStatus | Represents feedback session statuses. |

## 6. Database Configuration

The application uses H2 as its relational database and Spring Data JPA with Hibernate for object-relational mapping.

The `application.properties` file contains the database connection URL and persistence-related configuration.

Hibernate manages the creation and updating of database tables based on the entity mappings.

A separate manual JDBC `DatabaseConnection.java` class is not required in this implementation because Spring Boot manages the database connection.

## 7. Sample Data Initialization

The `SampleDataInitializer.java` class initializes the application with sample records.

The sample data supports:

- Module and lecturer information.
- Feedback questions.
- Staff accounts.
- Anonymous feedback responses.
- Demonstration and testing activities.

This allows the system to be tested without manually entering all initial records.

## 8. Integration with Other Components

The database entity classes provide the foundation for the repository layer.

The repository implementations use these entities to perform database operations such as saving and retrieving records.

The service layer uses the repositories to implement application functionality.

Therefore, this contribution supports the integration of the database, repository and service components.

## 9. Conclusion

This contribution establishes the database structure and configuration required by the Anonymous Student Feedback System. It provides the necessary persistence-related classes and sample data to support the overall functionality of the application.
