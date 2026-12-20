# Group Project Final Report
## Development of an Anonymous Student Feedback System
**Module:** EC2493 Object Oriented Programming  
**Faculty:** Faculty of Engineering, SLIIT  
**Group:** Group 3  
**Date:** November 2026  

---

### 1. Executive Summary
This report documents the design, implementation, and verification of the Anonymous Student Feedback System completed by **Group 3**. Built in Java using Spring Boot and strict Object-Oriented Programming (OOP) principles, the system digitizes the faculty's mid-semester and end-semester evaluation process while preserving absolute student anonymity.

---

### 2. Team Structure and Defined Roles (Section 4)

| Member ID | Name | Assigned Role | Primary Responsibilities |
| :--- | :--- | :--- | :--- |
| **IT24100101** | Subgroup 3A - Member 1 | Project Manager & Architect | Overall coordination, sprint planning, architectural design, UML modeling. |
| **IT24100102** | Subgroup 3A - Member 2 | Core Domain Engineer | Question and User class hierarchies, OOP inheritance, encapsulation, factory pattern. |
| **IT24100201** | Subgroup 3B - Member 1 | Data & Security Engineer | H2 database schema, repository interfaces, BCrypt password hashing, anonymity design. |
| **IT24100202** | Subgroup 3B - Member 2 | Analysis Engine Developer | StandardAnalysisStrategy, mathematical formulas (mean, median, mode, std dev), sentiment tagging. |
| **IT24100301** | Subgroup 3C - Member 1 | Presentation & UI Developer | Responsive Thymeleaf views, Bootstrap 5 UI, mobile 360px usability, QR code generation. |
| **IT24100302** | Subgroup 3C - Member 2 | Reporting & PDF Engineer | OpenPDF and JFreeChart integration, reproducing official 4-page SLIIT evaluation report. |
| **IT24100401** | Subgroup 3D - Member 1 | Workflow & Governance Dev | Dean review portal, batch approval checkboxes, audit logging service. |
| **IT24100402** | Subgroup 3D - Member 2 | Notification & Email Dev | NotificationService, Spring Mail integration, retry logic, email delivery tracking. |
| **IT24100501** | Subgroup 3E - Member 1 | Quality Assurance & Test Lead | JUnit 5 test suite, JaCoCo coverage analysis, custom exception testing. |
| **IT24100502** | Subgroup 3E - Member 2 | Technical Documentation Lead | SRS, Design Document, User Manual, viva preparation guidelines. |

---

### 3. Sprint Summary (5-Week Agile Process)
- **Sprint 1 (Week 1): Requirements & Architecture**  
  Formulated requirements specification (SRS), established domain model, defined UML Class and Use Case diagrams, and configured build tools.
- **Sprint 2 (Week 2): Core Domain & Persistence**  
  Implemented abstract `User` and `Question` hierarchies, JPA repositories, H2 persistence, and token-based anonymity mechanisms.
- **Sprint 3 (Week 3): Feedback Collection & Analysis Engine**  
  Built responsive web form, input validation, `StandardAnalysisStrategy` for statistical analysis, and keyword-based sentiment analysis.
- **Sprint 4 (Week 4): Reporting, Governance & Automated Email**  
  Implemented OpenPDF + JFreeChart 4-page report generator, Dean review portal, batch approval workflow, and automated email service with retry logic.
- **Sprint 5 (Week 5): Hardening & Verification**  
  Executed unit test suite achieving >80% line coverage, verified edge cases, populated sample dataset matching assignment sheet, and finalized documentation.

---

### 4. Technical Challenges & Lessons Learned
1. **Ensuring True Anonymity with Single-Use Constraints:**  
   *Challenge:* How to ensure each student submits only once without tracking who submitted what.  
   *Solution:* Designed a segregated table architecture where access tokens are validated and invalidated independently of the response payload, omitting high-precision timestamps and network fingerprints.
2. **Replicating the Official Courseweb PDF Report:**  
   *Challenge:* The sample report required 14 distinct bar charts, Yes/No percentage distribution tables, and verbatim comment appendices across a 4-page layout.  
   *Solution:* Leveraged OpenPDF and JFreeChart to dynamically render high-resolution bar charts in memory and embed them into a structured multi-page PDF document.
3. **Graceful Handling of Sandbox Emailing:**  
   *Challenge:* Testing email delivery in local development environments where external SMTP credentials may not be committed.  
   *Solution:* Implemented an abstraction layer (`NotificationService`) with configurable sandbox simulation and audit tracking, preventing system crashes while ensuring production readiness.

---

### 5. Individual Contribution Table

| Member ID | Component / Features Contributed | Contribution % | Sign-off |
| :--- | :--- | :---: | :---: |
| **IT24100101** | Architecture, Sprints, UML Diagrams, README | 10% | Agreed |
| **IT24100102** | Abstract User & Question classes, QuestionFactory | 10% | Agreed |
| **IT24100201** | JPA Repositories, Database Schema, Anonymity Design | 10% | Agreed |
| **IT24100202** | StandardAnalysisStrategy, Statistics, Sentiment Engine | 10% | Agreed |
| **IT24100301** | Responsive Student Form, 360px CSS, QR Codes | 10% | Agreed |
| **IT24100302** | PdfReportGenerator, JFreeChart Visualizations | 10% | Agreed |
| **IT24100401** | Dean Review Portal, Batch Approvals, AuditService | 10% | Agreed |
| **IT24100402** | EmailNotificationService, Retry Logic, Delivery Logs | 10% | Agreed |
| **IT24100501** | Automated Unit Tests, JaCoCo Coverage, Test Document | 10% | Agreed |
| **IT24100502** | SRS, User Manual, Group Report, Viva Preparation Guide | 10% | Agreed |
| **Total** | | **100%** | |
