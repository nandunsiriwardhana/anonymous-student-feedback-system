# Sprint 2 Report: Core Domain and Data (Week 2)
**Project:** Anonymous Student Feedback System  
**Group:** Group 3 (EC2493 OOP)  
**Milestone:** Domain Classes, JPA Repositories & Anonymity Mechanism (Sprint 1 Demo)  

---

### 1. Planned Tasks
- Implement abstract `User` class and sub-entities (`Administrator`, `Dean`, `LecturerInCharge`).
- Implement abstract `Question` class and sub-entities (`RatingQuestion`, `MultipleChoiceQuestion`, `YesNoQuestion`, `TextQuestion`).
- Implement Factory Pattern (`QuestionFactory`) for dynamic question instantiation.
- Implement JPA repositories behind clean repository interfaces.
- Configure embedded H2 SQL database schema and password hashing with salt (BCrypt).
- Write initial unit tests for domain classes and anonymity checks.

### 2. Completed Tasks
- Created all domain models enforcing private fields, validated getters/setters, and discriminator columns.
- Implemented `AccessCodeRepository` and `FeedbackResponseRepository` with zero foreign-key linkage.
- Implemented `AppConfig` providing `BCryptPasswordEncoder` bean.
- Created `SampleDataInitializer` with default staff credentials and official SLIIT form questions.
- Conducted Sprint 1 Demo for the lecturer showcasing domain entities and database schema.

### 3. Issues and Blockers Encountered
- **Issue:** Avoiding naming collisions between custom entity `lk.sliit.feedback.model.Module` and standard `java.lang.Module`.
- **Resolution:** Explicitly imported the domain entity across services and controllers.

### 4. Next Steps (Sprint 3)
- Build responsive student feedback form with 360px mobile optimization.
- Implement `FeedbackService` and form submission controller.
- Implement `StandardAnalysisStrategy` and `SentimentAnalysisService`.
