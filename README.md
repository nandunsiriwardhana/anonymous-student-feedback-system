G54 – Anonymous Student Feedback Service

1. Student Information

- Student: Umayangika K.G.M.S
- Registration Number: EN25300523
- Group: G54
- Component: Student Feedback Form Development
- Main File: "FeedbackService.java"

2. Overview

This branch contains the service-layer implementation responsible for processing anonymous student feedback submissions.

The main purpose of this component is to validate student access codes, prevent duplicate submissions, verify that feedback sessions are open, collect answers, and store feedback responses without directly associating them with the access code.

3. Implemented Features

3.1 Access Code Validation

The "validateAccessCode()" method validates the access code entered by a student.

It performs the following operations:

- Checks whether the access code is null or empty.
- Searches for the access code using "AccessCodeRepository".
- Checks whether the code has already been used.
- Retrieves the associated feedback session.
- Checks whether the session is currently open.
- Returns the valid feedback session.

The method handles invalid codes, previously used codes, and closed sessions through custom exceptions.

3.2 Anonymous Feedback Submission

The "submitFeedback()" method processes submitted student answers.

The implementation:

- Retrieves the access code.
- Checks whether the code has already been used.
- Retrieves the associated feedback session.
- Verifies that the session is open.
- Marks the access code as used.
- Records the time at which the code was consumed.
- Creates a new "FeedbackResponse" using the session ID.
- Retrieves active questions.
- Matches submitted answers with question IDs.
- Creates "Answer" objects for non-empty responses.
- Saves the feedback response using "FeedbackResponseRepository".

The method uses "@Transactional" to group the submission operations into a database transaction.

3.3 Anonymous Response Storage

The implementation separates the access-code record from the feedback-response record.

The "FeedbackResponse" is created using the session ID rather than storing the access code itself.

The code comments specify that the response should not contain:

- An access-code reference.
- An IP address.
- A timestamp with time.

The audit operation records a generic actor label and the session/module context rather than a student's identity.

3.4 Active Question Retrieval

The "getActiveQuestions()" method retrieves active questions ordered by their question order.

It uses:

questionRepository.findByActiveOrderByOrderNumAsc(true);

This allows the feedback form to display the active questions in the intended order.

4. Technologies and Concepts Used

- Java
- Spring Boot
- Spring "@Service"
- Spring "@Transactional"
- Constructor-based dependency injection
- Java Collections ("List" and "Map")
- Custom exception handling
- Repository pattern
- Object creation and encapsulation
- Anonymous response processing

5. Dependencies Required for Integration

The following components are required by this service.

Group / Component| Required contribution
G10 – Database and Repository Development| Provide "FeedbackSessionRepository", "AccessCodeRepository", "QuestionRepository", and "FeedbackResponseRepository".
G74 – Submission Code and Anonymity Management| Ensure access-code generation, storage, single-use validation, and duplicate prevention are compatible.
G03 – Question and Domain Classes| Provide compatible "Question", "Answer", "FeedbackResponse", and "FeedbackSession" classes.
G34 – Authentication and Audit Management| Provide the "AuditService" implementation.
G54 – Student Feedback Form Development| Integrate this service with the student-facing controller and feedback form.
G32 – Session Management (Worksheet B C2)| Ensure session status and session-opening/closing rules work with the service.

6. Required Repository Methods

The service expects the following repository methods:

accessCodeRepository.findByCode(codeString);
accessCodeRepository.save(code);

sessionRepository.findById(sessionId);

questionRepository.findByActiveOrderByOrderNumAsc(true);

responseRepository.save(response);

The repository implementations must provide compatible method signatures and return types.

7. Testing and Integration Requirements

The following scenarios should be tested:

1. Submitting an empty access code.
2. Submitting an invalid access code.
3. Using an already-consumed access code.
4. Accessing a closed feedback session.
5. Submitting valid feedback.
6. Confirming that the access code is marked as used.
7. Confirming that the response is saved.
8. Confirming that the saved response does not contain an access-code reference.
9. Retrieving active questions in the correct order.
10. Verifying that failed submissions do not leave the access code consumed without a corresponding response.

8. Important Integration Notes

- "submitFeedback()" calls "codeString.trim()" without first checking for null or blank input. Input validation should be added or guaranteed by the calling controller.
- The service assumes that "answersMap" is not null.
- Access-code lookup currently uses "findByCode()" with the plain submitted code. This must be coordinated with G74 if access codes are stored as hashes.
- The service retrieves all active questions rather than filtering questions by a particular session. Confirm that this matches the final question-management design.
- Single-use protection should be tested under concurrent submissions. A database-level atomic update or locking strategy may be needed to prevent two simultaneous requests from consuming the same code.
- Mandatory-question validation is not performed inside this service. The calling controller currently needs to enforce mandatory answers, or validation should be added to the service.
- The "Answer", "FeedbackResponse", and "FeedbackSession" constructors and methods must match the implementation expected by this service.

9. Current Branch Scope

The supplied "FeedbackService.java" implements:

- Access-code validation.
- Duplicate-submission checks.
- Feedback-session status validation.
- Single-use access-code consumption.
- Anonymous feedback response creation.
- Answer collection and storage.
- Active question retrieval.
- Audit logging of feedback submission.

The supplied file does not establish that the student-facing HTML pages, controller, repository implementations, or complete database integration are finished.

10. Integration Goal

The final integrated system should allow students to submit feedback using a valid single-use access code. The system should verify the session status, prevent duplicate submissions, store answers separately from access-code records, and maintain the intended anonymity of student responses.
