# Sprint 1 Report: Requirements and Design (Week 1)
**Project:** Anonymous Student Feedback System  
**Group:** Group 3 (EC2493 OOP)  
**Milestone:** Requirements, Domain Modeling & Initial UML  

---

### 1. Planned Tasks
- Company set-up: Group 3 roles, task board, and repository initialization.
- Requirements specification (SRS): Use cases, user stories, functional and non-functional requirements.
- Questionnaire drafting: Review SLIIT feedback form (Version 1.3) and categorize questions into 1-5 rating, multiple choice, Yes/No, and free-text comments.
- Initial UML: Use case and class diagrams for user and question hierarchies.
- Technology decisions: Java 17+, Spring Boot, Thymeleaf, H2 database, OpenPDF, JFreeChart.

### 2. Completed Tasks
- Defined team roles across the 5 subgroups (Project Manager, Domain Engineer, Security Engineer, Analysis Developer, UI Developer, Reporting Engineer, Governance Dev, Notification Dev, QA Lead, Technical Writer).
- Drafted complete Software Requirements Specification (`docs/SRS.md`).
- Designed initial UML class diagram defining abstract `User` (Admin, Dean, LIC) and abstract `Question` (Rating, MultipleChoice, YesNo, FreeText).
- Completed architecture design review with module lecturer.

### 3. Issues and Blockers Encountered
- **Issue:** Establishing true student anonymity while strictly preventing duplicate submissions.
- **Resolution:** Decided on a segregated token architecture with single-use cryptographic access codes.

### 4. Next Steps (Sprint 2)
- Implement core domain entity classes with encapsulation and validation.
- Implement Spring Data JPA repository interfaces and H2 file persistence.
- Develop single-use access code generation and consumption mechanisms.
