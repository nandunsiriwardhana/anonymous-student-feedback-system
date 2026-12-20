# G47 – Feedback Session Management
## Anonymous Student Feedback System
**EC2493 – Object Oriented Programming | SLIIT**

| Student | Student ID and Branch | Company | Main Group | Subgroup |
|---|---|---|---|---|
| Bandaranayake T.R.S.M.V.S. | EN25300161 | C | C2 | G47 |

---

## 1. Overview

The G47 – Feedback Session Management branch is responsible for managing the main stages of the feedback session process in the Anonymous Student Feedback System. It consists of three main functions: managing feedback sessions, generating student access codes, and coordinating session closure with report generation.

The system checks whether a feedback session is available to accept student responses by considering its current status and any configured start and end dates. It also generates unique access codes for students and allows administrators to close sessions and initiate report generation.

**Scheduling Status**

In the current implementation, newly created sessions are opened immediately. Although optional start and end dates can be configured, the system does not automatically change the session status or generate reports when the end date passes. The date restrictions are checked when the system evaluates whether a session is open.

## 2. Files Included in This Branch

The G47 branch consists of the following three main Java files.

| File Name | Responsibility |
|---|---|
| `AdminService.java` | Manages session creation, access code generation, manual session closure and report generation. |
| `FeedbackSession.java` | Stores session information and determines whether a session can accept feedback responses. |
| `SessionStatus.java` | Defines the possible states of a feedback session: `DRAFT`, `OPEN` and `CLOSED`. |

## 3. Session Management Workflow

### 3.1 Create a Feedback Session

The `createSession()` method in `AdminService` is responsible for creating a new feedback session.

First, the method retrieves the selected module from the module repository. It also verifies that the selected user is a valid `LecturerInCharge`. After validating these details, the service sets the semester and student enrolment count.

The initial session status is changed from `DRAFT` to `OPEN`, allowing students to submit feedback. Finally, the session is saved in the database, and the action is recorded in the audit log.

**Main operations:**

1. Retrieve the selected module.
2. Validate the Lecturer in Charge (LIC).
3. Set the semester and enrolment count.
4. Change the session status to `OPEN`.
5. Save the session in the database.
6. Record the action in the audit log.

### 3.2 Check the Feedback Availability Period

The `isOpen()` method in `FeedbackSession` determines whether a feedback session can accept student responses.

The method first checks the current session status. If the status is not `OPEN`, the session cannot accept feedback. If the status is `OPEN`, the method compares the current date with the configured start and end dates.

Both the start date and end date are inclusive. Therefore, students can submit feedback on both boundary dates.

**Session availability conditions**

| Session Status | Date Condition | Accepts Feedback? |
|---|---|---|
| `DRAFT` | Any date | No |
| `CLOSED` | Any date | No |
| `OPEN` | Before the start date | No |
| `OPEN` | On the start date | Yes |
| `OPEN` | Between the start and end dates | Yes |
| `OPEN` | On the end date | Yes |
| `OPEN` | After the end date | No |
| `OPEN` | No dates configured | Yes |

**Example:**

Assume that a feedback session is configured to operate from 10 December to 15 December.

- From 10 December to 15 December, the session accepts feedback.
- On 15 December, feedback submissions are still accepted.
- From 16 December onwards, the session does not accept feedback.

Even if the stored session status remains `OPEN`, the `isOpen()` method returns `false` after the configured end date. Importantly, calling this method does not automatically update the stored session status to `CLOSED`.

### 3.3 Generate Student Access Codes

The `generateAccessCodes(sessionId, count)` method in `AdminService` generates access codes for students to submit anonymous feedback.

The method uses Java's `SecureRandom` class to generate eight-character access codes. Each generated code is associated with the relevant feedback session and saved in the database.

After generating the requested number of codes, the method returns them as a `List<String>`.

**Main operations:**

1. Receive the session ID and required number of codes.
2. Generate eight-character access codes using `SecureRandom`.
3. Associate each code with the relevant feedback session.
4. Save the generated codes in the database.
5. Return the generated codes as a list.

In the complete application, the student feedback service validates each access code during feedback submission. Once a code has been successfully used, it is marked as used to prevent it from being reused.

### 3.4 Close the Session and Generate a Report

The `closeSessionAndGenerateReport()` method coordinates manual session closure and report generation.

When the administrator selects the **Close Session & Generate Report** option from the dashboard, the dashboard controller calls this service method.

Before generating the report, the service checks whether the number of submitted feedback responses satisfies the minimum response requirement configured for the session.

For example, if the minimum required response count is five, the system checks whether at least five responses have been received.

**Response validation and expected outcomes**

| Number of Responses | Expected Outcome |
|---|---|
| 4 responses | `InsufficientResponsesException` is thrown. No PDF report is generated. |
| 5 responses | Analysis and PDF generation proceed. |
| More than 5 responses | Analysis and PDF generation proceed. |

If the number of responses is below the required minimum, the service throws an `InsufficientResponsesException`. This exception contains the actual response count and the required minimum count, allowing the administrator to understand why report generation was refused.

If the minimum requirement is satisfied, the service performs the following operations:

1. Closes the feedback session.
2. Calls the analysis strategy to analyse the collected responses.
3. Generates the PDF report.
4. Saves the generated report with the status `PENDING_APPROVAL`.
5. Makes the report available for the Dean's approval process.

**Important distinction between session and report status**

The session status and report status represent two different stages of the system.

For example, a feedback session can have the status `CLOSED` while its generated report has the status `PENDING_APPROVAL`.

The report approval process and email delivery are handled by separate components of the application.

## 4. Object-Oriented Programming Concepts Used

The G47 branch demonstrates several important Object-Oriented Programming concepts through its service and model classes.

### 4.1 Encapsulation

Encapsulation is implemented in the `FeedbackSession` class by keeping its attributes private.

The class controls access to its internal data through appropriate methods. For example, the `isOpen()` method contains the logic required to determine whether a feedback session can accept responses.

This keeps the session validation rules within the model class rather than allowing other classes to directly manage the internal session data.

### 4.2 Abstraction and Polymorphism

Abstraction and polymorphism are demonstrated through the `AnalysisStrategy` interface.

The `AdminService` class calls the `analyze()` method using the interface instead of depending directly on a particular analysis implementation.

Spring provides the appropriate implementation at runtime through dependency injection. This allows different analysis implementations to be used without changing the main service logic.

### 4.3 Constructor Injection

Constructor injection is used in `AdminService` to provide the required dependencies.

The service receives its repositories, analysis strategy, PDF generator and audit service through its constructor.

This approach reduces tight coupling between classes and makes the application easier to maintain and test.

### 4.4 Exception Handling

The `InsufficientResponsesException` class provides a structured way to handle situations where the minimum response requirement is not satisfied.

Instead of generating an incomplete report, the service throws an exception containing:

- The actual number of responses received.
- The minimum number of responses required.

The controller can use this information to display an appropriate error message to the administrator.

## 5. Integration with the Main Application

The three files in the G47 branch are designed to work within the complete Java 17 Spring Boot application.

The files should be placed under the following package structure:

```text
src/main/java/lk/sliit/feedback/
│
├── service/
│   └── AdminService.java
│
└── model/
    ├── FeedbackSession.java
    └── SessionStatus.java
```

The dashboard and session management functionalities use the same shared `AdminService` implementation. Therefore, only one copy of `AdminService.java` should be maintained in the project.

The branch also depends on other application components, including repositories, analysis strategies, PDF generation services, audit logging and exception handling classes.

## 6. Testing and Verification

The following test cases should be performed within the complete Spring Boot application to verify the functionality of the G47 branch.

| No. | Test Scenario | Expected Result |
|---|---|---|
| 1 | Check a session before its configured start date. | Feedback submissions are rejected. |
| 2 | Check a session on its start date. | Feedback submissions are accepted. |
| 3 | Check a session on its end date. | Feedback submissions are accepted. |
| 4 | Check a session after its end date. | Feedback submissions are rejected. |
| 5 | Attempt to submit feedback to a `DRAFT` session. | Submission is rejected. |
| 6 | Attempt to submit feedback to a `CLOSED` session. | Submission is rejected. |
| 7 | Generate ten access codes for one session. | Ten access codes are generated and saved. |
| 8 | Attempt to reuse an already-used access code. | The code is rejected. |
| 9 | Close a session containing four responses when the minimum is five. | An exception is thrown and no PDF is generated. |
| 10 | Close a session containing five responses when the minimum is five. | The session is closed and a report is generated. |

### 6.1 Transaction Handling Consideration

An additional check is required when testing session closure with an insufficient number of responses.

The `closeSessionAndGenerateReport()` method runs inside a transaction. Therefore, if `InsufficientResponsesException` is thrown, the transaction may roll back any changes made before the exception, depending on the transaction configuration and exception handling rules.

For this reason, the saved session status should be checked after an unsuccessful report generation attempt to confirm whether the session remains `OPEN` or has been changed to `CLOSED`.

