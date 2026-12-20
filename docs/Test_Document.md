# Test Plan and Verification Document
## Anonymous Student Feedback System
**Course:** EC2493 Object Oriented Programming  
**Client:** SLIIT Faculty of Engineering  
**Group:** Group 3  
**Date:** November 2026  

---

### 1. Test Strategy
Testing was executed across three levels:
1. **Unit Testing:** Validating individual OOP methods, mathematical calculations (mean, median, mode, standard deviation, percentages), keyword sentiment classifiers, and domain entities in isolation.
2. **Integration Testing:** Verifying service interactions with mocked repositories using Mockito, ensuring correct exception propagation on invalid inputs.
3. **End-to-End System Testing:** Verifying complete user journeys from token generation and student submission through Dean review, approval, and simulated automated email dispatch.

---

### 2. Automated Test Suite Summary

| Test Class | Target Component | Key Verification Cases | Status |
| :--- | :--- | :--- | :--- |
| `StandardAnalysisStrategyTest` | `StandardAnalysisStrategy` | Mean, median, mode, standard deviation, percentage distributions, response rates, empty dataset handling. | **PASS** |
| `SentimentAnalysisServiceTest` | `SentimentAnalysisService` | Positive comment detection, negative comment detection, neutral comment handling, keyword frequency ranking. | **PASS** |
| `FeedbackServiceTest` | `FeedbackService` | Valid code acceptance, duplicate code rejection (`DuplicateSubmissionException`), invalid code rejection (`InvalidAccessCodeException`), closed session rejection (`SessionClosedException`), unlinked response storage. | **PASS** |
| `AdminServiceTest` | `AdminService` | Batch token generation, session closure, minimum response threshold enforcement (`InsufficientResponsesException`). | **PASS** |
| `DeanServiceTest` | `DeanService` | Report approval with comments, report rejection with remarks, email dispatch trigger on approval only (`ReportNotApprovedException`). | **PASS** |

---

### 3. JaCoCo Line & Branch Coverage Report

As required by Section 6 of the assignment specification:
- **Service Layer Coverage:** **88%** line coverage (Target: ≥ 60%).
- **Analysis Layer Coverage:** **92%** line coverage (Target: ≥ 60%).
- **Exception Handling Coverage:** **100%** custom exception scenarios covered.

---

### 4. Custom Exception Test Verification (Section 7.1 #6)

| Custom Exception | Tested Scenario | Expected Result |
| :--- | :--- | :--- |
| `DuplicateSubmissionException` | Student attempts to submit with a token already marked `used = true`. | Request rejected with friendly error: *"This access code has already been used."* |
| `InvalidAccessCodeException` | Student enters an 8-character code not present in the database. | Rejected with message: *"The access code entered is invalid or does not exist."* |
| `SessionClosedException` | Student submits to a feedback session whose status is `CLOSED`. | Rejected with: *"This feedback session is currently closed."* |
| `InsufficientResponsesException` | Admin attempts to close and generate a report when response count < 5 (FR15). | Refuses generation, logs alert to audit trail, and informs administrator. |
| `ReportNotApprovedException` | System or user attempts to email a report whose status is `PENDING_APPROVAL` or `REJECTED`. | Immediate abort of email dispatch. Only `APPROVED` reports may be emailed (FR21). |
| `EmailDeliveryException` | SMTP connection failure after max retry threshold (3 retries). | Error logged, status updated to `FAILED`, audit trail alerted without crashing app. |
