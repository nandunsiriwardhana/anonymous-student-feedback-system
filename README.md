# SLIIT Faculty of Engineering - Anonymous Student Feedback System
### EC2493 Object Oriented Programming - Semester Project (Group 3)

---

## 1. Project Overview

The **Anonymous Student Feedback System** is a software solution designed for the SLIIT Faculty of Engineering. It replaces manual paper-based evaluations with an automated, privacy-preserving digital pipeline.

The system allows students to submit feedback anonymously using mobile or desktop browsers via QR codes or single-use access codes. Once feedback collection concludes, the system computes descriptive statistics (count, mean, median, mode, standard deviation, and rating distributions), performs keyword-based sentiment analysis on student comments, compiles an official PDF report matching the SLIIT courseweb format, routes the report to the **Dean of Faculty** for approval/rejection with written remarks, and automatically dispatches the approved PDF report to the **Lecturer in Charge (LIC)** via email.

---

## 2. Key Features & Requirements Compliance

- **FR1–FR6 (Student Feedback Collection):** Responsive UI (optimized for 360px+ mobile screens), single-use access code authentication, official SLIIT questionnaire (Version 1.3), immediate token consumption, and zero storage of personal identifiers.
- **FR7–FR10 (Administration):** Comprehensive dashboard to manage modules, lecturers, feedback sessions, generate cryptographic access tokens, preview session QR codes, and manually close sessions.
- **FR11–FR14 (Analysis & Reporting):** In-depth statistical analysis per question (Mean, Median, Mode, Std Dev, Distributions), response rate calculation, comment sentiment analysis (Positive, Negative, Neutral) with keyword frequencies, and automated 4-page PDF report generation with JFreeChart visualizations matching the official SLIIT format.
- **FR15 (Anonymity Threshold):** Configurable minimum-response threshold (default 5). If responses are below threshold, report generation is refused and the administrator is alerted.
- **FR16–FR19 (Dean Approval Workflow):** Role-based access for Dean to review pending reports with batch approval checkboxes, formal approval/rejection with comments, and an immutable audit trail.
- **FR20–FR22 (Email Delivery & Tracking):** Automatic dispatch of approved PDF reports to the LIC's registered email with configurable retry handling and delivery status tracking (SENT, RETRYING, FAILED).
- **FR23–FR24 (Security & Roles):** Role-based access control (Admin, Dean, LIC); student participation requires no account login; staff passwords stored securely with BCrypt salted hashing.

---

## 3. Technology Stack

- **Language:** Java 17+ (Fully compatible with OpenJDK 17, 21, and 25)
- **Framework:** Spring Boot 3.3.5 (Spring MVC, Spring Data JPA, Spring Mail)
- **View Layer:** Thymeleaf Template Engine + Bootstrap 5 + FontAwesome
- **Database:** Embedded H2 Relational Database (`./data/feedbackdb`, file-based persistence)
- **PDF & Charting:** OpenPDF (1.3.39) + JFreeChart (1.5.4)
- **QR Code Generation:** Google ZXing (3.5.3)
- **Build System:** Apache Maven with Maven Wrapper (`mvnw.cmd`)

---

## 4. How to Run the Application

### Option A: Using the One-Click Run Script (Recommended on Windows)
Simply double-click:
```bat
run.bat
```

### Option B: Using Maven Wrapper via Command Prompt / PowerShell
In the project root directory, run:
```powershell
.\mvnw.cmd spring-boot:run
```

Once started, open your web browser and navigate to:
```
http://localhost:8080
```

---

## 5. Default Staff Test Accounts (FR24)

All staff passwords are saved as salted BCrypt hashes in the database. For easy demonstration and testing, convenient quick-fill buttons are provided on the login page:

| Role | Username | Password | Full Name | Associated Module / Scope |
| :--- | :--- | :--- | :--- | :--- |
| **Administrator** | `admin` | `admin123` | Faculty Administrator | System Management & Sessions |
| **Dean of Faculty** | `dean` | `dean123` | Prof. Jagath Peiris | Faculty Review & Approval |
| **Lecturer (LIC)** | `chulantha` | `lic123` | Prof. Chulantha Kulasekere | EC1022 - Electrical Systems |

*Note: Students do not log in. They participate by entering a single-use access code or scanning a session QR code.*

---

## 6. Pre-Loaded Sample Dataset (EC1022 - Electrical Systems)

Upon initial startup, `SampleDataInitializer` automatically configures:
1. **Module:** `EC1022 - Electrical Systems` (3 Credits)
2. **Lecturer in Charge:** `Prof. Chulantha Kulasekere`
3. **Official Question Set:** All 23 questions from SLIIT Feedback Form Version 1.3 (Demographics, Part A 1-5 Ratings, Part B Yes/No, Qualitative comments, Module evaluations).
4. **40 Anonymous Responses:** Pre-populated with the exact response distributions and verbatim student comments seen in the assignment sample report (e.g. *"Content delivery is clear and precise"*, *"He is a good lecturer"*, *"👀"*, etc.).
5. **5 Active Unused Tokens:** Active access codes available in the database for live demonstration of student submission during the viva.

---

## 7. Mandatory OOP Implementation & Viva Guide (Section 7.1)

Be prepared to explain how the following Object-Oriented principles and design patterns are implemented:

1. **Encapsulation:**
   - Private fields across all domain models (`User`, `Question`, `FeedbackSession`, `Report`) with public getters and validated setters.
2. **Inheritance & Abstraction:**
   - `abstract class User` extended by `Administrator`, `Dean`, and `LecturerInCharge`.
   - `abstract class Question` extended by `RatingQuestion`, `MultipleChoiceQuestion`, `YesNoQuestion`, and `TextQuestion`.
3. **Polymorphism:**
   - Each question subclass implements its own validation (`isValidAnswer`) and score calculation (`calculateNumericScore`).
   - `ReportGenerator` interface implemented by `PdfReportGenerator` (extensible to HTML/Excel exporters).
4. **Design Patterns (At least 3 applied genuinely):**
   - **Factory Pattern:** `QuestionFactory` encapsulates instantiation of different question types.
   - **Strategy Pattern:** `AnalysisStrategy` interface implemented by `StandardAnalysisStrategy` for statistical calculations.
   - **Service / Facade Pattern:** `FeedbackService`, `AdminService`, and `DeanService` decouple controllers from persistence logic.
5. **Collections, Generics & Streams:**
   - Extensive usage of `java.util.stream.Collectors` for grouping answers by question, mapping distributions, calculating averages, standard deviations, and sorting keywords.
6. **Custom Exception Handling:**
   - `DuplicateSubmissionException`, `InvalidAccessCodeException`, `SessionClosedException`, `InsufficientResponsesException`, `ReportNotApprovedException`, and `EmailDeliveryException`.

---

## 8. Running Automated Unit Tests

To run the automated test suite and generate JaCoCo coverage reports:
```powershell
.\mvnw.cmd test
```

Test results will be available in `target/surefire-reports/`.
Coverage reports will be generated in `target/site/jacoco/index.html`.
