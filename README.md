# G47 – Admin Controller and Admin Service

**Anonymous Student Feedback System**  
EC2493 Object Oriented Programming · SLIIT

| Student | Student ID and branch | Company | Main group | Subgroup |
| --- | --- | --- | --- | --- |
| Kannangara K.K.N.N. | `EN24300165` | C | C2 | G47 |

## Branch scope

This branch contains two Java classes for the administrator dashboard. An administrator can create a feedback session for an existing module and Lecturer in Charge (LIC), generate access codes, monitor response counts and request a PDF report by closing the session manually.

| File | Role in the application |
| --- | --- |
| [AdminController.java](./AdminController.java) | Handles requests under `/admin`, checks the administrator role, supplies data to the dashboard and displays the outcome of each action. |
| [AdminService.java](./AdminService.java) | Creates sessions, generates access codes, checks the minimum response count and coordinates analysis and PDF generation. |

The dashboard and session management tasks in G47 share the service layer. These two files require the rest of the Spring Boot project to run.

## How a feedback session works

1. **Create a session.** The administrator selects a module and an LIC, then enters the semester and enrolment count. `createSession()` looks up both records, checks that the selected user is a `LecturerInCharge` and saves the session as `OPEN`.
2. **Generate access codes.** `generateAccessCodes()` uses `SecureRandom` to generate eight-character codes and saves each code against the session. The student feedback service handles validation and single-use enforcement.
3. **Review participation.** `sessionDetails()` retrieves the session, its access codes and the number of submitted responses.
4. **Close the session manually.** `closeSession()` calls `closeSessionAndGenerateReport()`. The service compares the response count with the session’s minimum threshold before starting analysis.

| Response count | Outcome |
| --- | --- |
| Below the minimum | The service raises `InsufficientResponsesException`. The controller displays the actual and required counts. No PDF is generated. |
| At or above the minimum | The service passes the responses and active questions to `AnalysisStrategy`, calls `PdfReportGenerator` and saves the report with status `PENDING_APPROVAL` for the Dean. |

For example, a session with a minimum of five responses needs one more submission when the count is four. At exactly five responses, the report can be generated.

## Administrator routes

Each handler checks whether the HTTP session’s `userRole` is `ADMIN`. Other users are redirected to `/login`.

| Method | Route | Controller method | Purpose |
| --- | --- | --- | --- |
| GET | `/admin` | `dashboard()` | Load sessions, modules and users. |
| POST | `/admin/sessions/create` | `createSession()` | Accept `moduleId`, `lecturerId`, `semester` and `enrolledStudents`. |
| GET | `/admin/sessions/{id}` | `sessionDetails()` | Show session details, codes and response count. |
| POST | `/admin/sessions/{id}/generate-codes` | `generateCodes()` | Request a batch of codes using `count`. |
| POST | `/admin/sessions/{id}/close` | `closeSession()` | Request manual closure and report generation. |
| GET | `/admin/audit-log` | `viewAuditLog()` | Show recorded administrative actions. |
| GET | `/admin/email-logs` | `viewEmailLogs()` | Show email delivery records. |

## Java and OOP concepts

- **Encapsulation** — Both classes keep their dependencies in private fields. The controller keeps its role check in the private `checkAdmin()` method.
- **Abstraction and polymorphism** — The service calls `analyze()` through the `AnalysisStrategy` interface. Spring supplies the implementation at runtime.
- **Constructor injection** — Spring passes the required services and repositories to each constructor. Tests can supply mock dependencies through the same constructors.
- **Collections and generics** — Methods return typed lists such as `List<FeedbackSession>`, `List<AccessCode>` and `List<String>`.
- **Exception handling** — The controller handles an insufficient response count separately so the administrator can see why the report was refused.

## Integration with the full project

The files are at the root of this branch. Their package declarations correspond to the following paths in the Java 17 Maven project.

| Class | Destination in the full project |
| --- | --- |
| `AdminController` | `src/main/java/lk/sliit/feedback/controller/AdminController.java` |
| `AdminService` | `src/main/java/lk/sliit/feedback/service/AdminService.java` |

The controller uses four Thymeleaf templates under `src/main/resources/templates/admin/` — `dashboard.html`, `session-detail.html`, `audit-log.html` and `email-logs.html`. The full project supplies the domain classes, repositories, authentication, audit service, analysis strategy and PDF generator.

The service writes PDFs to the directory configured by `feedback.report.storage-dir`, which defaults to `./reports`. The filename follows `Report_<moduleCode>_<sessionId>.pdf`.

### Scope limits

- Session creation uses existing module and LIC records. These classes do not provide forms or endpoints for editing modules, LICs or question sets.
- New sessions open immediately. The controller accepts no opening or closing dates, and neither class schedules automatic closure.
- The report workflow in these files ends at `PENDING_APPROVAL`. Separate components handle Dean approval and email delivery.

### Checks after integration

- [ ] Verify that a non-admin request to `/admin` redirects to `/login`.
- [ ] Create a session and confirm that the selected module, LIC, semester and enrolment count are correct.
- [ ] Generate ten codes and verify that they appear under the selected session.
- [ ] Test manual closure below and exactly at the response threshold using separate sessions. Check the message, persisted session status and PDF output in each case.
- [ ] Confirm that the audit and email log pages display their respective records.
