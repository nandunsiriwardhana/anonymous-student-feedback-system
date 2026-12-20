# G48 · Approved report email notifications

![Java](https://img.shields.io/badge/Language-Java-31577A)
![Spring Mail](https://img.shields.io/badge/Spring-Mail-3F772C)
![Jakarta Persistence](https://img.shields.io/badge/Jakarta-Persistence-6B489C)

**Anonymous Student Feedback System** · SLIIT Faculty of Engineering  
**Sandaruwan Y.C.** · Company C · Main group C2 · Subgroup G48

This Spring component emails an approved student feedback report to the Lecturer in Charge (LIC). It checks the report status, prepares an HTML summary, attaches the PDF when available and records the outcome of each dispatch.

> **Sandbox mode is on by default.** A simulated dispatch records `SENT` and a success audit event without contacting a mail server. Check the configuration and the application log before interpreting a delivery record.

## How delivery works

The approval workflow calls `NotificationService.sendApprovedReportEmail(report)`. The caller owns the Dean's decision and PDF generation. This component checks that the supplied report has status `APPROVED` before creating a delivery record.

```mermaid
flowchart TD
    A{"Report approved?"} -->|No| B["Reject before logging or sending"]
    A -->|Yes| C["Save PENDING"]
    C --> D{"Mail enabled?"}
    D -->|No| E["Simulate delivery"]
    D -->|Yes| F["Send summary and available PDF"]
    E --> G["Save SENT and audit success"]
    F -->|Success| G
    F -->|Error| H{"Attempts left?"}
    H -->|Yes| I["Save RETRYING and wait 1 second"]
    I --> F
    H -->|No| J["Save FAILED, audit and raise exception"]
```

The subject includes the module code and semester. The body includes the lecturer's name, module details, overall score, response count, response rate and Dean's remarks. A null Dean comment produces “Approved without remarks”.

**Attachment behavior.** The service adds the file only when `getPdfFilePath()` returns a non-null path that exists. If the path is absent or missing, the message can still go out even though the body mentions an attachment. If the PDF is mandatory, validate that it is a readable file before calling the service.

## Integrate with the application

These five files form a component of the parent Spring application. The parent project supplies the build configuration, startup class, shared domain types and infrastructure.

1. Place the sources under `src/main/java/lk/sliit/feedback/` in the packages shown below. Include these packages in Spring component and JPA entity scanning.
2. Use the parent project's JDK and dependency versions. It must provide Spring Mail, Jakarta Mail, Jakarta Persistence with a database provider, and SLF4J.
3. Supply the shared types `Report`, `ReportStatus`, `ReportNotApprovedException`, `EmailDeliveryLogRepository` and `AuditService`. Register the repository, audit service and `JavaMailSender` beans. The constructor requires a mail sender even in sandbox mode. A test sender is sufficient for local checks.
4. Configure the database for the `email_delivery_logs` entity. Enable Spring async processing with `@EnableAsync` if the application should run delivery on a worker thread.
5. Start the parent application with the settings below. From a separate Spring-managed component, inject `NotificationService` and call it once after the approval is saved and the report is ready.

```java
// Inside the approval workflow, using an injected NotificationService
notificationService.sendApprovedReportEmail(approvedReport);
```

With asynchronous execution enabled, the `void` call returns before delivery finishes. Check the saved status and audit log for the outcome. Configure an async exception handler to capture worker exceptions. Repeated calls for the same report create separate delivery records and may send duplicate messages.

### Configuration

The example below uses the defaults from `EmailNotificationService`. Add these properties to the parent application's configuration for a local demonstration.

```properties
feedback.mail.enabled=false
feedback.mail.max-retries=3
feedback.mail.sender-address=feedback-noreply@eng.sliit.lk
```

| Property | Effect |
| --- | --- |
| `feedback.mail.enabled` | `false` logs a simulated send. `true` uses the configured `JavaMailSender`. |
| `feedback.mail.max-retries` | Maximum **total attempts**, including the first send. Set a positive value. The default allows one initial attempt and two retries. |
| `feedback.mail.sender-address` | The From address for live mail. Use an address authorized by the configured mail provider. |

For a live test, configure the parent application's mail sender with its SMTP host, port, authentication and transport settings. Keep credentials outside the repository. Use a test inbox and a non-confidential PDF, then switch `feedback.mail.enabled` to `true`. Confirm receipt by opening the attachment in the inbox.

## Source files and responsibilities

Paths are relative to `src/main/java/lk/sliit/feedback/`.

| File | Responsibility |
| --- | --- |
| `service/NotificationService.java` | Defines the `sendApprovedReportEmail(Report)` contract used by the approval workflow. |
| `service/EmailNotificationService.java` | Implements the approval check, message creation, sandbox mode, retries and audit calls. |
| `model/EmailDeliveryLog.java` | Maps a dispatch to a row in `email_delivery_logs` using Jakarta Persistence. |
| `model/EmailStatus.java` | Defines `PENDING`, `RETRYING`, `SENT` and `FAILED`. |
| `exception/EmailDeliveryException.java` | Signals that the service exhausted its delivery attempts. |

**Object-oriented design.** The interface lets the approval workflow use a different notification implementation during tests. Constructor injection supplies the sender, repository and audit service. The entity encapsulates delivery data in private fields, and the enum limits status values.

## Retry and audit records

Each approved call starts with a new `PENDING` record. The service updates the same record with the report ID, recipient address, status, attempt count, last attempt time and a message. Despite its name, `retryCount` includes the initial attempt. The `errorMessage` field also holds the success message after a successful dispatch.

- **Success** records `SENT` and the audit event `EMAIL_DELIVERY_SUCCESS`. In live mode this means the mail sender returned successfully. Inbox receipt requires separate confirmation.
- **Send failure with attempts left** records `RETRYING`, saves the error and waits one second before trying again.
- **Attempts exhausted** records `FAILED`, logs `EMAIL_DELIVERY_FAILED` and raises `EmailDeliveryException`.
- **Unapproved report** raises `ReportNotApprovedException` before the first database save or mail call.

## Verification

Nine isolated checks passed using the five source files and temporary test doubles for the surrounding application and framework. The checks invoked the service directly with the default three-attempt limit. Each grouped input below was checked separately.

| Scenario | Mail sender calls | Observed result |
| --- | ---: | --- |
| Draft, pending approval or rejected (3 cases) | 0 | Approval exception and no delivery record |
| Approved in sandbox mode | 0 | `PENDING → SENT` and success audit |
| Approved with an existing file | 1 | Attachment name passed to the message helper and `SENT` saved |
| Null path or missing file (2 cases) | 1 each | No attachment requested and `SENT` saved |
| First send fails, second succeeds | 2 | `PENDING → RETRYING → SENT` |
| All attempts fail | 3 | `PENDING → RETRYING → RETRYING → FAILED`, failure audit and delivery exception |

The temporary test harness is separate from this source package. To verify the integration, run the parent application in sandbox mode and submit an approved test report. Look for `[SANDBOX EMAIL]`, a `SENT` row with `retryCount=1` and a success audit entry. Check the rejection case separately using an unapproved report. Live SMTP delivery, PDF contents, Spring async execution and database persistence require integration tests in the parent application.
