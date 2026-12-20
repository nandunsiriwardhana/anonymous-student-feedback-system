# Software Design Document
## Anonymous Student Feedback System
**Course:** EC2493 Object Oriented Programming  
**Client:** SLIIT Faculty of Engineering  
**Group:** Group 3  
**Date:** November 2026  

---

### 1. System Architecture
The application follows the classic **Layered Architecture (3-Tier)**:
1. **Presentation Layer (Web Layer):** Spring MVC Controllers (`StudentFeedbackController`, `AdminController`, `DeanController`, `LicController`, `AuthController`) serving responsive Thymeleaf HTML5 views styled with Bootstrap 5.
2. **Business / Service Layer:** Implements domain logic, statistical analysis algorithms, report generation, and email handling behind abstract interfaces (`AnalysisStrategy`, `ReportGenerator`, `NotificationService`, `FeedbackService`, `AdminService`, `DeanService`).
3. **Data Access / Persistence Layer:** Spring Data JPA Repositories (`UserRepository`, `FeedbackSessionRepository`, `AccessCodeRepository`, `FeedbackResponseRepository`, `ReportRepository`, `AuditLogRepository`) querying an embedded H2 SQL database.

```mermaid
graph TD
    Client[Web Browser / Mobile 360px+] --> Controller[Spring MVC Controllers]
    Controller --> Service[Business & Service Layer]
    Service --> Repo[Repository Interfaces]
    Repo --> DB[(H2 Relational Database)]
    Service --> PDF[PdfReportGenerator & JFreeChart]
    Service --> Mail[EmailNotificationService]
```

---

### 2. Object-Oriented Principles & Class Hierarchy

#### 2.1 Encapsulation
All entity classes (`User`, `Question`, `FeedbackSession`, `Report`, `FeedbackResponse`) protect their state using `private` instance variables, accessed strictly through validated getters and setters.

#### 2.2 Abstraction & Inheritance
- **User Hierarchy:**
  ```mermaid
  classDiagram
      class User {
          <<abstract>>
          -Long id
          -String username
          -String passwordHash
          -String fullName
          -String email
          +getRoleName()* String
      }
      class Administrator {
          +getRoleName() String
      }
      class Dean {
          -String faculty
          +getRoleName() String
      }
      class LecturerInCharge {
          -String department
          +getRoleName() String
      }
      User <|-- Administrator
      User <|-- Dean
      User <|-- LecturerInCharge
  ```

- **Question Hierarchy:**
  ```mermaid
  classDiagram
      class Question {
          <<abstract>>
          -Long id
          -String questionText
          -String section
          -int orderNum
          -boolean mandatory
          +getType()* QuestionType
          +isValidAnswer(String)* boolean
          +calculateNumericScore(String)* double
      }
      class RatingQuestion {
          -List~String~ optionLabels
          +getType() QuestionType
          +isValidAnswer(String) boolean
          +calculateNumericScore(String) double
      }
      class MultipleChoiceQuestion {
          -List~String~ choices
          +getType() QuestionType
          +isValidAnswer(String) boolean
          +calculateNumericScore(String) double
      }
      class YesNoQuestion {
          +getType() QuestionType
          +isValidAnswer(String) boolean
          +calculateNumericScore(String) double
      }
      class TextQuestion {
          +getType() QuestionType
          +isValidAnswer(String) boolean
          +calculateNumericScore(String) double
      }
      Question <|-- RatingQuestion
      Question <|-- MultipleChoiceQuestion
      Question <|-- YesNoQuestion
      Question <|-- TextQuestion
  ```

#### 2.3 Polymorphism
- Each `Question` subclass polymorphic evaluates whether submitted answers are valid (`isValidAnswer`) and converts categorical/scale values into quantitative numeric metrics (`calculateNumericScore`).
- The `ReportGenerator` interface permits polymorphic rendering of reports (e.g. `PdfReportGenerator` rendering standard OpenPDF/JFreeChart reports, extensible to HTML/Excel generators).

---

### 3. Applied Design Patterns

1. **Factory Pattern (`QuestionFactory`):**
   - Decouples the client controllers from concrete question instantiation. Given an enumerated `QuestionType`, the factory instantiates the appropriate subclass (`RatingQuestion`, `MultipleChoiceQuestion`, `YesNoQuestion`, `TextQuestion`).
2. **Strategy Pattern (`AnalysisStrategy`):**
   - Encapsulates statistical algorithms behind the `AnalysisStrategy` interface. `StandardAnalysisStrategy` calculates descriptive statistics (mean, median, mode, standard deviation, distribution percentages, response rates), allowing future plug-in of weighted scoring strategies without touching controller code.
3. **Facade / Service Layer Pattern:**
   - `FeedbackService`, `AdminService`, and `DeanService` act as unified facades that orchestrate complex multi-repository transactions, audit logging, and asynchronous notifications.

---

### 4. Anonymity Design Analysis (Section 8)

The system resolves the critical trade-off between preventing duplicate submissions and preserving total student anonymity through four structural guarantees:

1. **Token Segregation:** Single-use access codes reside in the `access_codes` table. Feedback responses reside in the `feedback_responses` table. The two tables share **zero foreign keys, cross-references, or relational links**.
2. **Immediate Consumption:** When a student submits the questionnaire, the access code is marked `used = true` in `access_codes`. Concurrently, answers are stored in `feedback_responses` without any reference to which token was used.
3. **No Timing Correlation Attacks:** The `feedback_responses` table records only the submission date (`LocalDate`), omitting hours, minutes, seconds, and milliseconds, preventing time-based intersection attacks.
4. **Zero Device Fingerprinting:** The system strictly prohibits recording IP addresses, browser User-Agent strings, or HTTP session IDs alongside student submissions.
5. **Configurable Threshold Protection (FR15):** If fewer than 5 responses are received when a session closes, the system refuses to compile a report, preventing dean or lecturers from deanonymizing students in small groups.

---

### 5. Report Workflow State Transition Diagram

```mermaid
stateDiagram-v2
    [*] --> DRAFT : Session Created
    DRAFT --> OPEN : Admin Opens Session
    OPEN --> PENDING_APPROVAL : Admin Closes Session & Generates Report
    PENDING_APPROVAL --> APPROVED : Dean Approves (with comments)
    PENDING_APPROVAL --> REJECTED : Dean Rejects (with comments)
    REJECTED --> PENDING_APPROVAL : Admin Resubmits
    APPROVED --> [*] : Automatically Emailed to LIC
```
