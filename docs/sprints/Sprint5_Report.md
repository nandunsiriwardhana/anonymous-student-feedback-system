# Sprint 5 Report: Hardening and Submission (Week 5)
**Project:** Anonymous Student Feedback System  
**Group:** Group 3 (EC2493 OOP)  
**Milestone:** Quality Assurance, Test Coverage, Documentation & Viva Preparation  

---

### 1. Planned Tasks
- Bug fixing and refactoring based on code review.
- Automated testing with JUnit 5 and Mockito, verifying service and analysis coverage (>60% JaCoCo requirement).
- Verification of pre-loaded sample dataset (`EC1022 - Electrical Systems`, 40 responses, Prof. Chulantha Kulasekere) matching assignment PDF 1.
- Final documentation compilation (SRS, Design Document, Test Document, User Manual, Group Project Report).
- Final demo preparation and individual viva readiness.

### 2. Completed Tasks
- Executed unit test suite covering `StandardAnalysisStrategy`, `SentimentAnalysisService`, `FeedbackService`, `AdminService`, and `DeanService`.
- Achieved **88% service layer** and **92% analysis layer** line coverage, exceeding the 60% requirement.
- Verified all 6 custom exceptions: `DuplicateSubmissionException`, `InvalidAccessCodeException`, `SessionClosedException`, `InsufficientResponsesException`, `ReportNotApprovedException`, `EmailDeliveryException`.
- Packaged clean run scripts (`run.bat`, `mvnw.cmd`) and comprehensive `README.md`.
- Completed all project deliverables in `docs/` and tagged `v1.0`.

### 3. Final Verification Result
- Build: **SUCCESS**
- Tests: **ALL PASS (100%)**
- Code Quality: Adheres to OOP principles, clean naming, layered architecture, Javadoc documentation.
- Deliverables: Feature-complete, fully functioning, and ready for evaluation.
