G47 – Feedback Session Management
Anonymous Student Feedback System  
EC2493 Object Oriented Programming · SLIIT
Student	Student ID and branch	Company	Main group	Subgroup
Bandaranayake T.R.S.M.V.S.	`EN25300161`	C	C2	G47
Overview
This branch covers three parts of the feedback process. It checks whether a session accepts responses, generates access codes and starts report generation when an administrator closes a session.
Scheduling status — The current version opens new sessions immediately. It can check optional start and end dates, but it does not automatically close a session or generate a report when the end date passes.
Files in this branch
File	Responsibility
AdminService.java	Shared G47 service that creates sessions, generates access codes and coordinates manual closure and reporting.
FeedbackSession.java	Stores the module, Lecturer in Charge (LIC), semester, enrolment, dates, status and minimum response count. Its `isOpen()` method checks whether the session accepts feedback.
SessionStatus.java	Defines the three possible session states — `DRAFT`, `OPEN` and `CLOSED`.
Session workflow
1. Create a session
`AdminService.createSession()` looks up the selected module and verifies that the selected user is a `LecturerInCharge`. It sets the semester and enrolment count, changes the initial status from `DRAFT` to `OPEN`, saves the session and records the action in the audit log.
2. Check the feedback window
`FeedbackSession.isOpen()` checks the stored status first. If the status is `OPEN`, it compares the current date with any dates set on the session. Both boundary dates are included.
Status	Date condition	Accepts feedback?
`DRAFT` or `CLOSED`	Any date	No
`OPEN`	Before the start date or after the end date	No
`OPEN`	On or between the specified dates	Yes
`OPEN`	No dates set	Yes
For example, a session open from 10 to 15 December accepts feedback on 15 December. On 16 December, `isOpen()` returns `false` even if the stored status is still `OPEN`. Calling this method leaves the status unchanged.
3. Generate access codes
`generateAccessCodes(sessionId, count)` uses `SecureRandom` to create eight-character codes, saves each code against the session and returns a `List<String>`. The student feedback service in the full application checks each code and marks it as used during submission.
4. Close the session and request a report
When the administrator selects Close Session & Generate Report, the dashboard controller calls `closeSessionAndGenerateReport()`. The service checks the response count against the session’s minimum before running the analysis.
Example with a minimum of five responses	Expected outcome
Four responses	The service raises `InsufficientResponsesException`. The administrator sees the actual and required counts. No PDF is generated.
Five or more responses	The service calls the analysis strategy and PDF generator, then saves the report as `PENDING_APPROVAL` for the Dean.
The report status and session status serve different purposes. A session can be `CLOSED` while its report is still awaiting approval. Separate components handle approval and email delivery.
Java and OOP concepts
Encapsulation — `FeedbackSession` keeps its fields private and groups the rules for accepting feedback in `isOpen()`.
Abstraction and polymorphism — `AdminService` calls `analyze()` through the `AnalysisStrategy` interface. Spring supplies the implementation at runtime.
Constructor injection — The service receives its repositories, analysis strategy, PDF generator and audit service through its constructor.
Exception handling — `InsufficientResponsesException` carries the actual and required response counts so the controller can explain why the report was refused.
Integration and testing
These three files depend on the full Java 17 Spring Boot project. Under `src/main/java/lk/sliit/feedback/`, place `AdminService.java` in `service/` and the other two files in `model/`. The dashboard and session management features share one copy of `AdminService`.
Checks to run in the full project
[ ] Check a session before, on and after its start and end dates.
[ ] Confirm that draft and closed sessions reject submissions.
[ ] Generate ten codes for one session and verify that a used code cannot be reused.
[ ] Test manual closure with four and five responses in separate sessions configured with a minimum of five.
[ ] Check the saved session status after a below-threshold attempt. The exception can roll back the status change because the method runs inside a transaction.
