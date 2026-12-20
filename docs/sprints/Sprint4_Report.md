# Sprint 4 Report: Reports, Approval and Email (Week 4)
**Project:** Anonymous Student Feedback System  
**Group:** Group 3 (EC2493 OOP)  
**Milestone:** Feature-Complete System: PDF Reporting, Dean Governance & Email (Sprint 3 Demo)  

---

### 1. Planned Tasks
- Implement `PdfReportGenerator` generating the 4-page SLIIT evaluation report with 14 JFreeChart bar charts and distribution tables.
- Implement Dean review portal (`/dean`) featuring batch approval checkboxes (Section 3 requirement).
- Implement approval/rejection lifecycle (`PENDING_APPROVAL` → `APPROVED` / `REJECTED`) with Dean comments.
- Implement `EmailNotificationService` dispatching approved PDF to LIC with retry policy (FR20, FR21, FR22).
- Enforce minimum response threshold of 5 (FR15) via `InsufficientResponsesException`.
- Implement immutable `AuditService` logging all status transitions.

### 2. Completed Tasks
- Fully implemented `PdfReportGenerator` using OpenPDF and JFreeChart to render Page 1 charts, Page 2 tables/charts, and Pages 3 & 4 comments appendices.
- Built `DeanController` and `report-review.html` with formal endorsement and rejection forms.
- Built `LicController` allowing lecturers read-only access to their approved reports.
- Implemented `EmailNotificationService` ensuring reports are **never** emailed prior to Dean approval (`ReportNotApprovedException`).
- Added email delivery logging table tracking `SENT`, `RETRYING`, and `FAILED` states.
- System achieved **feature completeness** by the end of Week 4 as mandated by Section 10.

### 3. Issues and Blockers Encountered
- **Issue:** Email failures if real SMTP credentials are missing during local offline testing.
- **Resolution:** Added `feedback.mail.enabled` configuration toggle and sandbox simulation logging, ensuring zero crashes while keeping code 100% production-ready.

### 4. Next Steps (Sprint 5)
- Code hardening, bug fixing, and test coverage verification via JaCoCo.
- Final documentation, user manual, and viva preparation.
