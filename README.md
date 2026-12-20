# G47 – Admin Controller and Feedback Answer Model

**Student:** Kannangara K.K.N.N.  
**Student ID:** EN24300165  
**Group:** G47  
**Project:** Anonymous Student Feedback System

## 1. Overview

This branch contributes the administrator-facing Spring MVC controller and the persistent model for individual feedback answers. The controller connects administrative web requests to the service and repository layers. The answer model represents individual answers used in feedback submission and subsequent analysis.

## 2. Implemented files

| File | Package | Responsibility |
|---|---|---|
| `AdminController.java` | `lk.sliit.feedback.controller` | Administrative dashboard, session operations, access-code requests, report generation requests and log views. |
| `Answer.java` | `lk.sliit.feedback.model` | JPA entity representing an individual feedback answer. |

## 3. AdminController.java

The controller uses `@Controller` and `@RequestMapping("/admin")`. Each endpoint checks the HTTP session's `userRole` attribute for `ADMIN` and redirects unauthorized requests to `/login`.

| HTTP method and route | Implemented operation |
|---|---|
| GET `/admin` | Retrieves sessions, modules and users for the dashboard. |
| POST `/admin/sessions/create` | Passes module ID, lecturer ID, semester and enrolled student count to `AdminService.createSession()`. |
| GET `/admin/sessions/{id}` | Retrieves session details, access codes and response count. |
| POST `/admin/sessions/{id}/generate-codes` | Requests a batch of single-use access codes through `AdminService.generateAccessCodes()`. |
| POST `/admin/sessions/{id}/close` | Calls `closeSessionAndGenerateReport()` and displays the outcome. |
| GET `/admin/audit-log` | Retrieves audit records through `AuditService.getAllLogs()`. |
| GET `/admin/email-logs` | Retrieves email delivery records through `EmailDeliveryLogRepository.findAll()`. |

The controller uses model attributes to supply data to views and flash attributes to display success and error messages after redirects. It catches `InsufficientResponsesException` separately and displays the actual and required response counts (FR15).

The source identifies FR7, FR8, FR9, FR10, FR15, FR19 and FR22 as related requirements. Full compliance requires integrated testing.

## 4. Answer.java

`Answer` is a Jakarta Persistence entity mapped to the `feedback_answers` table.

| Field | Java type | Mapping / purpose |
|---|---|---|
| `id` | `Long` | Primary key generated using `GenerationType.IDENTITY`. |
| `questionId` | `Long` | Required question identifier. |
| `questionText` | `String` | Required question text, length 1000. |
| `questionType` | `QuestionType` | Required enum stored as a string. |
| `section` | `String` | Required question section. |
| `responseValue` | `String` | Answer value, length 2000; may be null under the declared mapping. |

The class provides a no-argument constructor, a parameterized constructor, and getters and setters for all fields. Response values can represent ratings, percentages, yes/no answers or free-text comments. No student ID or access-code reference is declared in this entity.

## 5. Java and OOP concepts used

| Concept | Application |
|---|---|
| Encapsulation | Private fields in `Answer` and private final dependencies in `AdminController`. |
| Classes and objects | Answer entities and controller objects. |
| Constructor overloading | No-argument and parameterized constructors in `Answer`. |
| Dependency injection | Constructor injection of controller dependencies. |
| Abstraction | Controller delegates operations to services and repositories. |
| Exception handling | `try/catch` blocks and specific handling of `InsufficientResponsesException`. |
| Generics and collections | `List<FeedbackSession>` and `List<AccessCode>`. |
| Enumerations | `QuestionType` and `EnumType.STRING`. |
| MVC and ORM | Spring MVC routing and Jakarta Persistence entity mapping. |

## 6. Handover and integration responsibilities

The following is a recommended dependency-based handover, not a verified individual task allocation.

| Connected member / group | Required next action |
|---|---|
| EN25300161 – Bandaranayake (G47) | Integrate `AdminService` with the controller. Supply `getAllSessions`, `getAllModules`, `getAllUsers`, `createSession`, `getAccessCodesForSession`, `generateAccessCodes` and `closeSessionAndGenerateReport`. Agree on parameter types and return values. |
| G10 – Database and repositories | Supply `FeedbackSessionRepository.findById`, `FeedbackResponseRepository.countBySessionId` and `EmailDeliveryLogRepository.findAll`. Map `feedback_answers` and its relationship to feedback responses consistently. |
| G03 – Question and domain models | Supply compatible `QuestionType`, `Module` and session models; agree on question IDs and section values. |
| G34 – Authentication and audit | Set the trusted session attribute `userRole` after authentication; supply `AuditService.getAllLogs()` and enforce administrative authorization. |
| G74 – Access codes and anonymity | Integrate single-use code generation and consumption; ensure code visibility is restricted to authorized staff and responses cannot be directly linked to students. |
| G54 – Student feedback | Use the `Answer` constructor when collecting submitted answers; coordinate answer validation and persistence with `FeedbackResponse`. |
| G76 / G72 – Statistics and text analysis | Read answer values, question types and sections using the agreed model; handle missing or invalid values appropriately. |
| PDF reporting component | Integrate report generation through `AdminService` and return a compatible `Report` object. |
| G48 – Report approval and email | Process generated reports for Dean approval and provide email delivery logs for the admin view. |
| Admin UI / integration team | Supply the view templates and forms described below. |

## 7. Required view templates

```text
src/main/resources/templates/admin/
├── dashboard.html
├── session-detail.html
├── audit-log.html
└── email-logs.html
```

The dashboard expects `sessions`, `modules` and `users`. The session-detail view expects `session`, `codes` and `responseCount`. The log views expect `logs` and `emailLogs`, respectively. Forms must use the controller's route and parameter names, including `moduleId`, `lecturerId`, `semester`, `enrolledStudents` and `count`.

## 8. Integration checks before merging

- The earlier JDBC schema used `responses` and string identifiers, while these files use a JPA `feedback_answers` entity and `Long` identifiers. G10 and the integration team must agree on the final schema, package structure and identifier types before merging.
- Confirm how `FeedbackResponse` owns and persists its answers; `Answer.java` alone does not declare that relationship or a foreign key to the question entity.
- Verify that `countBySessionId()` counts distinct feedback submissions rather than individual answer rows when applying response thresholds.
- Handle missing session IDs gracefully; `sessionDetails()` currently uses `orElseThrow()` without a local handler.
- Validate enrolled student counts, requested access-code counts and answer values in the appropriate service layer.
- Verify server-side authorization, CSRF protection for POST requests and safe handling of error messages and access-code displays.
- Confirm the actual report approval handover; the controller displays a Dean-approval message but does not itself implement approval or email delivery.
- Avoid duplicate `Answer` or `AdminController` classes across branches.

## 9. Testing requirements

Test administrator and unauthorized access, dashboard rendering, valid and invalid session creation, session details, missing session IDs, access-code generation, session closure above and below the response threshold, audit and email log views, and persistence of answers of each supported question type. Verify that answers contain no direct student or access-code identifier.

## 10. Current contribution status

The two supplied Java files implement the admin controller and answer entity. The administrative business logic, HTML templates, database integration, authentication, PDF generation and approval workflow depend on other components. No build or runtime tests were executed for this documentation, so full integration is not yet verified.
