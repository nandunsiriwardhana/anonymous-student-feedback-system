# SLIIT Faculty of Engineering – Anonymous Student Feedback System

### EC2493 Object Oriented Programming

**Company C – Group 3**

---

## 1. Project Overview

The **Anonymous Student Feedback System** is a Java-based software solution developed for the SLIIT Faculty of Engineering.

The system replaces manual feedback collection with an automated, privacy-preserving digital platform. Students can submit anonymous feedback using mobile or desktop browsers through a feedback link, QR code or single-use access code.

Once feedback collection concludes, the system performs statistical analysis, analyses student comments using keyword-based sentiment classification, generates PDF reports, provides a Dean approval workflow and automatically emails approved reports to the relevant Lecturer in Charge (LIC).

The main objective is to improve the efficiency, reliability and anonymity of the student feedback process.

---

## 2. Key Features

### 2.1 Student Feedback Collection

- Responsive feedback interface for mobile and desktop browsers.
- Single-use access code validation.
- QR code-based feedback access.
- Support for rating, multiple-choice, yes/no and free-text questions.
- Mandatory and optional question validation.
- Anonymous feedback submission.
- Submission confirmation.

### 2.2 Administration

- Manage modules and lecturers.
- Create and manage feedback sessions.
- Generate single-use access codes.
- Generate session QR codes.
- Manage feedback questions.
- Open and close feedback sessions.
- Configure minimum-response thresholds.

### 2.3 Analysis and Reporting

- Calculate count, mean, median, mode and standard deviation.
- Calculate rating distributions.
- Calculate section-level and overall scores.
- Calculate student response rates.
- Extract frequently occurring keywords from comments.
- Classify comments as positive, negative or neutral.
- Generate PDF reports containing statistical information and charts.
- Enforce minimum-response requirements to protect anonymity.

### 2.4 Dean Approval Workflow

- Dean login and role-based access.
- View pending reports.
- Approve or reject reports.
- Record rejection comments.
- Maintain an audit trail of report status changes.

### 2.5 Email Delivery

- Automatically email approved PDF reports to the registered LIC email address.
- Support configurable email retry handling.
- Track email delivery statuses, including SENT, RETRYING and FAILED.
- Prevent email delivery before report approval.

### 2.6 Security

- Role-based access for Administrator, Dean and Lecturer in Charge.
- BCrypt password hashing.
- Anonymous student participation without login.
- Single-use access code validation.

---

## 3. Technology Stack

| Component | Technology |
|---|---|
| Programming Language | Java 17 |
| Framework | Spring Boot 3.3.5 |
| Web Layer | Spring MVC |
| Frontend | Thymeleaf, HTML, CSS, Bootstrap |
| Database | H2 Database |
| Database Access | Spring Data JPA |
| PDF Generation | OpenPDF 1.3.39 |
| Chart Generation | JFreeChart 1.5.4 |
| QR Code Generation | Google ZXing 3.5.3 |
| Password Security | BCrypt |
| Build Tool | Apache Maven |
| Testing | JUnit 5, Spring Boot Test |
| Code Coverage | JaCoCo 0.8.11 |

---

## 4. Project Structure

```text
Anonymous-Student-Feedback-System/
│
├── .mvn/
│   └── wrapper/
│       └── maven-wrapper.properties
│
├── docs/
│   ├── Design_Document.md
│   ├── Group_Project_Report.md
│   ├── SRS.md
│   ├── Test_Document.md
│   ├── User_Manual.md
│   ├── Sample_Evaluation_Report_EC1022.pdf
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
├── mvnw
├── mvnw.cmd
├── pom.xml
├── run.bat
└── README.md
```

---

## 5. Requirements Before Running

The following software is required:

1. Java Development Kit (JDK) 17 or later.
2. An internet connection for downloading Maven and project dependencies.
3. A modern web browser.

Verify the Java installation:

```bash
java -version
```

The project includes the Maven Wrapper, so a separate Maven installation is not required.

---

## 6. How to Run the Application

The Maven Wrapper allows the application to be built and executed across Windows, Linux and macOS without requiring users to install Maven separately.

### 6.1 Windows

Open Command Prompt or PowerShell and navigate to the project root directory.

Build the project:

```bash
mvnw.cmd clean install
```

Run the application:

```bash
mvnw.cmd spring-boot:run
```

Alternatively, Windows users can execute:

```bash
run.bat
```

### 6.2 Linux

Open a terminal and navigate to the project root directory.

Give the Maven Wrapper execution permission:

```bash
chmod +x mvnw
```

Build the project:

```bash
./mvnw clean install
```

Run the application:

```bash
./mvnw spring-boot:run
```

### 6.3 macOS

Open Terminal and navigate to the project root directory.

Give the Maven Wrapper execution permission:

```bash
chmod +x mvnw
```

Build the project:

```bash
./mvnw clean install
```

Run the application:

```bash
./mvnw spring-boot:run
```

### 6.4 Accessing the Application

After the application starts successfully, open a web browser and navigate to:

```text
http://localhost:8080
```

The application will be accessible through the local web server.

---

## 7. Database Configuration

The application uses an H2 file-based relational database.

The default database configuration is:

```properties
spring.datasource.url=jdbc:h2:file:./data/feedbackdb;DB_CLOSE_ON_EXIT=FALSE;AUTO_RECONNECT=TRUE
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
```

The database is automatically initialized and managed through Spring Data JPA.

The H2 database console is available at:

```text
http://localhost:8080/h2-console
```

Database settings can be modified in:

```text
src/main/resources/application.properties
```

The minimum-response threshold and report storage directory are also configurable through the application properties file.

---

## 8. Default Staff Test Accounts

The following demonstration accounts are provided for testing and demonstration purposes.

| Role | Username | Password |
|---|---|---|
| Administrator | `admin` | `admin123` |
| Dean | `dean` | `dean123` |
| Lecturer in Charge | `chulantha` | `lic123` |

**Note:** These are demonstration credentials and should not be used in a production environment.

Staff passwords are stored using BCrypt hashing.

Students do not require an account. They participate by entering a valid single-use access code or accessing the feedback form through the session QR code.

---

## 9. Pre-loaded Sample Dataset

The application includes a sample data initialization component:

```text
SampleDataInitializer.java
```

The sample dataset is designed to support development, testing and project demonstrations.

It includes:

- EC1022 – Electrical Systems.
- Lecturer information.
- Feedback questions.
- Sample anonymous responses.
- Demonstration access codes.

The sample data allows the system's feedback collection, analysis and reporting functionality to be demonstrated without using real student information.

---

## 10. Object-Oriented Programming Concepts

The project demonstrates the following Object-Oriented Programming principles.

### 10.1 Encapsulation

Private fields are used in domain classes, with public getters and setters to control access to object data.

Examples:

- User
- Question
- FeedbackSession
- Report

### 10.2 Inheritance and Abstraction

The abstract `User` class is extended by:

- Administrator
- Dean
- LecturerInCharge

The abstract `Question` class is extended by:

- RatingQuestion
- MultipleChoiceQuestion
- YesNoQuestion
- TextQuestion

### 10.3 Polymorphism

Different question subclasses implement their own answer-validation and numeric-score calculation methods.

This allows the system to handle different question types through a common parent class.

### 10.4 Interfaces

The project uses interfaces to achieve abstraction and reduce coupling.

Examples:

- ReportGenerator
- NotificationService
- AnalysisStrategy

### 10.5 Design Patterns

The project demonstrates several design patterns:

**Factory Pattern**

`QuestionFactory` handles the creation of different question types.

**Strategy Pattern**

`AnalysisStrategy` provides an abstraction for analysis operations, implemented by `StandardAnalysisStrategy`.

**Service Layer / Facade Approach**

Service classes such as `FeedbackService`, `AdminService` and `DeanService` coordinate application operations and separate business logic from controllers.

### 10.6 Collections, Generics and Streams

Java collections, generics and Stream API operations are used for grouping responses, processing feedback data, calculating statistics and analysing comments.

### 10.7 Custom Exception Handling

The application includes custom exceptions such as:

- DuplicateSubmissionException
- InvalidAccessCodeException
- SessionClosedException
- InsufficientResponsesException
- ReportNotApprovedException
- EmailDeliveryException

---

## 11. Automated Testing and Code Coverage

The project uses JUnit 5 and JaCoCo for automated testing and code coverage measurement.

### 11.1 Running Automated Tests

**Windows:**

```bash
mvnw.cmd clean test
```

**Linux and macOS:**

```bash
./mvnw clean test
```

### 11.2 Verified Test Results

The latest successful test execution produced the following results:

| Test Metric | Result |
|---|---:|
| Total tests executed | 16 |
| Successful tests | 16 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |

All 16 automated tests passed successfully.

### 11.3 Code Coverage

JaCoCo is used to measure code coverage.

The latest generated coverage report showed:

| Coverage Metric | Result |
|---|---:|
| Overall instruction coverage | 53% |
| Overall line coverage | Approximately 62% |
| StandardAnalysisStrategy line coverage | 82% |
| SentimentAnalysisService line coverage | 98% |

Both `StandardAnalysisStrategy` and `SentimentAnalysisService` achieved more than 60% line coverage.

Coverage varies across the remaining service classes. The overall project line coverage is approximately 62%.

### 11.4 Generating the Coverage Report

**Windows:**

```bash
mvnw.cmd verify
```

**Linux and macOS:**

```bash
./mvnw verify
```

The HTML coverage report is generated at:

```text
target/site/jacoco/index.html
```

Test execution reports are available at:

```text
target/surefire-reports/
```

Open the JaCoCo HTML report in a web browser to inspect package-level and class-level coverage.

---

## 12. Email Configuration

Email delivery is implemented using Spring Mail.

Email functionality is disabled by default for local demonstration.

The following property controls email delivery:

```properties
feedback.mail.enabled=false
```

To enable email delivery, configure the appropriate SMTP server settings and change the property to:

```properties
feedback.mail.enabled=true
```

The email configuration is located in:

```text
src/main/resources/application.properties
```

A sandbox SMTP service or local fake SMTP server can be used for testing.

**Security Note:** Never commit real SMTP passwords, email credentials or API keys to the GitHub repository.

---

## 13. Project Documentation

Additional project documentation is available in the `docs` directory.

The documentation includes:

1. Software Requirements Specification (SRS).
2. Design Document.
3. Group Project Report.
4. Test Document.
5. User Manual.
6. Sample Evaluation Report.
7. Sprint Reports.

These documents describe the system requirements, architecture, implementation, testing activities and project development process.

---

## 14. Project Information

**Institution:** Sri Lanka Institute of Information Technology (SLIIT)

**Faculty:** Faculty of Engineering

**Module:** EC2493 – Object Oriented Programming

**Project Title:** Development of an Anonymous Student Feedback System

**Company:** Company C

**Group:** Group 3

**Academic Year:** 2026

---

## 15. License and Academic Use

This project was developed as part of the EC2493 Object Oriented Programming semester project at SLIIT.

The implementation is intended for academic purposes, learning and demonstration of Object-Oriented Programming principles and software engineering practices.