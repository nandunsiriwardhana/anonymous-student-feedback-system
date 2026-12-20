# Sprint 3 Report: Feedback Collection and Analysis (Week 3)
**Project:** Anonymous Student Feedback System  
**Group:** Group 3 (EC2493 OOP)  
**Milestone:** Responsive Collection Flow & Statistical Analysis Engine (Sprint 2 Demo)  

---

### 1. Planned Tasks
- Build mobile-responsive feedback questionnaire UI (Bootstrap 5) with validation.
- Implement single-use access code entry and QR code generation endpoint (`/feedback/qr/{id}`).
- Develop descriptive statistics engine: Count, Mean, Median, Mode, Standard Deviation, and Percentage Distributions.
- Build keyword-based sentiment analysis engine (`SentimentAnalysisService`) for free-text comments.
- Implement custom exceptions: `DuplicateSubmissionException`, `InvalidAccessCodeException`, `SessionClosedException`.

### 2. Completed Tasks
- Developed `enter-code.html`, `form.html`, and `success.html` templates.
- Enforced single-submission rule: upon feedback submission, access code is marked `used = true` and response is recorded in an unlinked table with date only (no time/IP).
- Implemented `StandardAnalysisStrategy` implementing `AnalysisStrategy` interface (Strategy Pattern).
- Implemented Java stream pipelines calculating mean, median, mode, standard deviation, and section averages.
- Built keyword extraction and positive/negative/neutral sentiment classifier.
- Conducted Sprint 2 Demo demonstrating live questionnaire submission and calculation of metrics.

### 3. Issues and Blockers Encountered
- **Issue:** Ranking top strengths and areas for improvement reliably when several questions have identical scores.
- **Resolution:** Sorted by mean score and filtered strictly to scored rating questions.

### 4. Next Steps (Sprint 4)
- Integrate OpenPDF and JFreeChart to compile the official 4-page courseweb PDF report.
- Implement Dean review portal with approval checkboxes and comments.
- Implement `EmailNotificationService` with retry logic and audit logging.
