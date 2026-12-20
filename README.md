# G47 – Admin Service and Session Management

## Student Information

- **Name: Bandaranayake T.R.S.M.V.S
- **Registration Number:** EN25300161
- **Group:** G47
- **Component:** Administrative Service and Session Management

## 1. Overview

This component is responsible for managing the administrative operations of the Anonymous Student Feedback System.

My contribution focuses on feedback session creation, session status management, student access code generation, minimum response validation, and report generation.

## 2. Implemented Files

### 2.1 AdminService.java

The `AdminService` class provides the following functionalities:

**Session Creation (`createSession()`)**
- Retrieves the selected module and lecturer.
- Validates whether the selected lecturer is a `LecturerInCharge`.
- Creates a new feedback session.
- Assigns the module, lecturer, semester, and enrolled student count.
- Sets the initial session status to `OPEN`.
- Saves the session and records the operation in the audit log.

**Access Code Generation (`generateAccessCodes()`)**
- Generates eight-character random access codes using `SecureRandom`.
- Avoids ambiguous characters such as `0`, `O`, `1`, and `I`.
- Saves generated access codes in the database.
- Returns the generated codes and records the operation in the audit log.

**Session Closure and Report Generation (`closeSessionAndGenerateReport()`)**
- Retrieves and closes the selected feedback session.
- Counts submitted feedback responses.
- Validates the minimum response threshold.
- Rejects report generation if the required response count is not reached.
- Retrieves feedback responses and active questions.
- Uses `AnalysisStrategy` to analyse feedback responses.
- Creates or updates the report.
- Sets the report status to `PENDING_APPROVAL`.
- Generates and saves the PDF report using `PdfReportGenerator`.
- Records the operation in the audit log.

**Administrative Retrieval Methods**

The class also provides methods to retrieve:
- All feedback sessions.
- All modules.
- All users.
- Access codes associated with a particular session.

### 2.2 AdminServiceTest.java

This file contains unit tests implemented using JUnit 5 and Mockito.

The supplied test cases cover:

- Minimum response threshold validation.
- Rejecting report generation when only three responses are available instead of the required five.
- Generating a batch of ten access codes.
- Verifying that generated access codes are saved.

### 2.3 SessionStatus.java

This enum defines the possible states of a feedback session.

```java
public enum SessionStatus {
    DRAFT,
    OPEN,
    CLOSED
}
```

- `DRAFT` – Session is not yet open.
- `OPEN` – Session accepts feedback submissions.
- `CLOSED` – Feedback submission is closed.

## 3. Technologies and OOP Concepts Used

- Java
- Spring Boot
- Spring `@Service`
- Constructor-based Dependency Injection
- Spring `@Transactional`
- JUnit 5
- Mockito
- Java `SecureRandom`
- Java File Handling
- Enum
- Strategy Pattern

## 4. Implementation Summary

The supplied implementation includes:

- Feedback session creation.
- Session status assignment and closure.
- Batch access-code generation.
- Minimum response threshold validation.
- Feedback analysis invocation.
- PDF report generation workflow.
- Report status assignment for approval.
- Administrative audit logging.
- Unit testing of selected functionalities.

## 5. Implementation Notes

- Newly created sessions are currently assigned the `OPEN` status immediately.
- Time-based session scheduling and automatic opening or closing are not implemented in the supplied files.
- Report generation is initiated through the `closeSessionAndGenerateReport()` service method.
- Automatic scheduled report triggering is not demonstrated in the supplied implementation.
- The PDF generation process is handled through the `PdfReportGenerator` component.
- The report is assigned `PENDING_APPROVAL` status for the subsequent approval process.

## 6. Conclusion

The G47 Admin Service component provides the core administrative functionality required to manage feedback sessions, generate student access codes, validate response requirements, and initiate feedback report generation. It also maintains audit records for important administrative operations.
