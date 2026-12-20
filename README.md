# SLIIT Faculty of Engineering – Anonymous Student Feedback System

### EC2493 Object Oriented Programming – Semester Project (Group 3)

---

## 1. Project Overview

The **Anonymous Student Feedback System** is a software solution designed for the SLIIT Faculty of Engineering. It replaces manual paper-based evaluations with an automated, privacy-preserving digital feedback platform.

The system allows students to submit feedback anonymously using mobile or desktop browsers through QR codes or single-use access codes.

After feedback collection, the system supports descriptive statistical analysis, keyword-based sentiment analysis, PDF report generation, Dean approval or rejection, and email delivery of approved reports to the Lecturer in Charge (LIC).

The application is developed using Java 17, Spring Boot, Thymeleaf, and an embedded H2 relational database.

---

## 2. Key Features

### Student Feedback Collection
- Responsive web interface for desktop and mobile devices.
- Single-use access code authentication.
- QR-code-based access to feedback sessions.
- Official SLIIT questionnaire structure (Version 1.3).
- Support for rating, multiple-choice, Yes/No, and free-text questions.
- Validation of mandatory answers.
- Anonymous feedback submission without requiring student login.

### Administration
- Administrator dashboard.
- Management of feedback sessions.
- Generation of single-use access codes.
- Session monitoring and manual closure.
- QR-code generation for feedback sessions.
- Minimum-response threshold configuration.

### Analysis and Reporting
- Descriptive statistics, including count, mean, median, mode, and standard deviation.
- Rating distribution analysis.
- Keyword-based sentiment classification (Positive, Negative, and Neutral).
- Automated PDF report generation.
- Charts generated using JFreeChart.
- Report storage in a local reports directory.

### Dean Approval Workflow
- Separate Dean dashboard.
- Review of generated feedback reports.
- Report approval and rejection with comments.
- Audit logging of administrative and approval activities.
- Prevention of report delivery before approval.

### Email Delivery
- SMTP-based email configuration.
- Configurable email delivery enable/disable setting.
- Configurable maximum retry attempts.
- Email delivery status tracking.

---

## 3. Technology Stack

| Component | Technology |
|---|---|
| Programming Language | Java 17 |
| Framework | Spring Boot 3.3.5 |
| Web Framework | Spring MVC |
| Frontend | Thymeleaf, HTML, CSS, Bootstrap |
| Database | H2 Relational Database |
| Persistence | Spring Data JPA / Hibernate |
| Email | Spring Mail |
| PDF Generation | OpenPDF |
| Chart Generation | JFreeChart |
| QR Code Generation | Google ZXing |
| Password Encryption | Spring Security BCrypt |
| Build System | Apache Maven |
| Testing | JUnit 5, Mockito |
| Code Coverage | JaCoCo |

---

## 4. System Requirements and Prerequisites

Before building and running the application, ensure that the following software is installed:

- Java Development Kit (JDK) 17 or newer.
- Apache Maven 3.9 or newer.
- Git.
- A modern web browser such as Google Chrome, Safari, Firefox, or Microsoft Edge.

Verify the Java and Maven installations:

```bash
java -version
mvn -version
```

The project is configured to compile using Java 17.

---

## 5. Downloading the Project

Clone the GitHub repository:

```bash
git clone https://github.com/nandunsiriwardhana/anonymous-student-feedback-system.git
```

Navigate to the project directory:

```bash
cd anonymous-student-feedback-system
```

Alternatively, download the repository as a ZIP file from GitHub and extract it.

---

## 6. Building the Application

### macOS and Linux

Open Terminal in the project root directory and execute:

```bash
mvn clean package
```

This command:

1. Removes previously compiled files.
2. Compiles the Java source code.
3. Runs the automated tests.
4. Packages the application into an executable JAR file.

### Windows

The project includes a Maven Wrapper batch file.

Open Command Prompt or PowerShell in the project root directory and execute:

```powershell
.\mvnw.cmd clean package
```

The packaged application will be generated inside the `target/` directory.

---

## 7. Running the Application

### Option A: Using Maven on macOS and Linux

From the project root directory, execute:

```bash
mvn spring-boot:run
```

### Option B: Using Maven Wrapper on Windows

Execute:

```powershell
.\mvnw.cmd spring-boot:run
```

### Option C: Running the Packaged JAR

After successfully building the project, execute:

```bash
java -jar target/anonymous-feedback-system-1.0.0.jar
```

Once the application has started, open a web browser and navigate to:

**http://localhost:8080**

The application runs using Spring Boot's embedded web server.

---

## 8. Application Configuration

Application settings are maintained in:

`src/main/resources/application.properties`

The default configuration is shown below.

| Property | Default Value | Description |
|---|---|---|
| `spring.application.name` | `anonymous-feedback-system` | Application name |
| `server.port` | `8080` | Web server port |
| `spring.datasource.url` | `jdbc:h2:file:./data/feedbackdb` | H2 database location |
| `spring.datasource.username` | `sa` | Database username |
| `spring.datasource.password` | Blank | Database password |
| `feedback.anonymity.minimum-response-threshold` | `5` | Minimum responses required for report generation |
| `feedback.report.storage-dir` | `./reports` | Generated PDF report storage directory |
| `feedback.mail.enabled` | `false` | Enables or disables email delivery |
| `feedback.mail.max-retries` | `3` | Maximum email retry attempts |

### 8.1 Database Configuration

The application uses an embedded H2 relational database with file-based persistence.

Default database JDBC URL:

```properties
spring.datasource.url=jdbc:h2:file:./data/feedbackdb;DB_CLOSE_ON_EXIT=FALSE;AUTO_RECONNECT=TRUE
```

Default database credentials:

```properties
spring.datasource.username=sa
spring.datasource.password=
```

The database files are stored in the local `data/` directory.

The H2 database console is enabled and can be accessed through:

**http://localhost:8080/h2-console**

Use the JDBC URL and credentials specified above to connect.

### 8.2 Minimum Response Threshold

The minimum number of responses required before report generation is controlled by:

```properties
feedback.anonymity.minimum-response-threshold=5
```

The default threshold is five responses.

### 8.3 PDF Report Storage

Generated reports are stored in:

```properties
feedback.report.storage-dir=./reports
```

The application uses this directory for locally generated PDF reports.

### 8.4 Email Configuration

The application supports SMTP email delivery through a sandbox service such as Mailtrap.

The default SMTP configuration is:

```properties
spring.mail.host=smtp.mailtrap.io
spring.mail.port=2525
spring.mail.username=test-user
spring.mail.password=test-pass

feedback.mail.enabled=false
feedback.mail.max-retries=3
```

**Important:** Email delivery is disabled by default. The supplied SMTP username and password are placeholders and are not valid production credentials.

To test email delivery:

1. Create an account with an SMTP sandbox provider such as Mailtrap.
2. Obtain the sandbox SMTP host, port, username, and password.
3. Update the corresponding SMTP properties in `application.properties`.
4. Enable email delivery:

```properties
feedback.mail.enabled=true
```

5. Restart the application and test the email workflow.

Never commit real SMTP credentials, production passwords, or other confidential information to the GitHub repository.

---

## 9. Default Staff Test Accounts

The `SampleDataInitializer` initializes demonstration staff accounts for application testing.

The following accounts are configured:

| Role | Username | Password | Full Name |
|---|---|---|---|
| Administrator | `admin` | `admin123` | Faculty Administrator |
| Dean of Faculty | `dean` | `dean123` | Prof. Jagath Peiris |
| Lecturer in Charge (LIC) | `chulantha` | `lic123` | Prof. Chulantha Kulasekere |

Staff passwords are encoded using Spring Security's `BCryptPasswordEncoder` before being stored in the database.

**Security note:** These accounts are for academic demonstration and testing only. They must not be used in a production environment. Change or remove demonstration credentials before any real deployment.

Students do not require staff accounts. They participate by entering a valid single-use access code or scanning a session QR code.

---

## 10. Pre-Loaded Sample Dataset

The application includes a sample dataset for:

**Module:** EC1022 – Electrical Systems

The `SampleDataInitializer` is responsible for initializing demonstration data, including:

1. Module information for EC1022 – Electrical Systems.
2. Lecturer in Charge information.
3. Questionnaire data based on the SLIIT Feedback Form Version 1.3.
4. Demonstration feedback responses.
5. Staff demonstration accounts.
6. Access codes for testing the student feedback workflow.

The demonstration dataset contains 40 anonymous responses, exceeding the assignment requirement of at least 30 sample responses for one module.

The sample data allows the analysis and PDF reporting features to be demonstrated without manually collecting all responses.

---

## 11. Object-Oriented Programming Implementation

The project demonstrates the major Object-Oriented Programming principles and design patterns required by the EC2493 module.

### 11.1 Encapsulation

Domain model classes use private fields and controlled access through constructors, getters, and validated setters where appropriate.

Examples:

- `User`
- `Question`
- `FeedbackSession`
- `Report`

Encapsulation protects the internal state of objects and ensures that data is accessed and modified through controlled methods.

### 11.2 Inheritance and Abstraction

The system uses abstract classes to represent common properties and behavior.

**User hierarchy:**

```text
User
├── Administrator
├── Dean
└── LecturerInCharge
```

**Question hierarchy:**

```text
Question
├── RatingQuestion
├── MultipleChoiceQuestion
├── YesNoQuestion
└── TextQuestion
```

This avoids unnecessary code duplication and allows specialized behavior in subclasses.

### 11.3 Polymorphism

Polymorphism is demonstrated through the use of common parent types and interfaces.

Different question subclasses provide their own validation and answer-handling behavior.

The `ReportGenerator` interface separates report-generation behavior from its implementation.

### 11.4 Design Patterns

The following design patterns are used:

**Factory Pattern**

`QuestionFactory` is responsible for creating different question types through a centralized creation mechanism.

**Strategy Pattern**

The `AnalysisStrategy` interface defines the analysis behavior, while `StandardAnalysisStrategy` provides the statistical analysis implementation.

**Service Layer / Facade-style Organization**

Services such as:

- `FeedbackService`
- `AdminService`
- `DeanService`

separate business logic from web controllers and persistence operations.

### 11.5 Collections, Generics and Streams

Java collections, generics, and Stream API operations are used to process feedback responses, group answers, calculate statistical values, and organize analysis results.

### 11.6 Custom Exception Handling

The application defines custom exceptions for important error conditions, including:

- `DuplicateSubmissionException`
- `InvalidAccessCodeException`
- `SessionClosedException`
- `InsufficientResponsesException`
- `ReportNotApprovedException`
- `EmailDeliveryException`

These exceptions help handle application errors in a controlled and meaningful way.

---

## 12. Running Automated Tests

The project includes automated unit tests using JUnit 5 and Mockito.

To run all automated tests on macOS or Linux:

```bash
mvn clean test
```

On Windows:

```powershell
.\mvnw.cmd clean test
```

To build the project and execute the test suite:

```bash
mvn clean package
```

Test reports are generated in:

```text
target/surefire-reports/
```

JaCoCo code coverage reports are generated in:

```text
target/site/jacoco/index.html
```

Open the JaCoCo HTML report in a web browser to inspect code coverage.

---

## 13. Project Directory Structure

The main project structure is organized as follows:

```text
anonymous-student-feedback-system/
│
├── docs/
│   ├── Design_Document.md
│   ├── Group_Project_Report.md
│   ├── SRS.md
│   ├── Test_Document.md
│   ├── User_Manual.md
│   └── sprints/
│       ├── Sprint1_Report.md
│       ├── Sprint2_Report.md
│       ├── Sprint3_Report.md
│       ├── Sprint4_Report.md
│       └── Sprint5_Report.md
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── lk/sliit/feedback/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── dto/
│   │   │       ├── exception/
│   │   │       ├── model/
│   │   │       ├── repository/
│   │   │       └── service/
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│           └── lk/sliit/feedback/service/
│
├── .gitignore
├── README.md
├── pom.xml
├── mvnw.cmd
└── run.bat
```

---

## 14. GitHub Repository

The complete source code and project documentation are maintained in the following GitHub repository:

**Repository:**

https://github.com/nandunsiriwardhana/anonymous-student-feedback-system

The `main` branch contains the integrated project source code, documentation, configuration files, and automated tests.

---

## 15. Academic Project Information

**Institution:** Sri Lanka Institute of Information Technology (SLIIT)

**Faculty:** Faculty of Engineering

**Module:** EC2493 – Object Oriented Programming

**Project:** Anonymous Student Feedback System

**Group:** Group 3 – Company C1 and Company C2

**Academic Year:** 2026

**Questionnaire Reference:** SLIIT Feedback Form Version 1.3

---

*Developed as part of the EC2493 Object Oriented Programming Semester Project.*