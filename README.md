G54 – Feedback Service Implementation and Integration Guide

Student Name: Aman H.K.
Student ID: EN25300566
Group: G54
Project: Anonymous Student Feedback System
Main File: FeedbackService.java

1. Project Overview

This contribution implements the service layer responsible for processing student feedback submissions in the Anonymous Student Feedback System.

The main objective is to validate student access codes, verify feedback session availability, prevent duplicate submissions, collect answers, and store feedback without directly associating responses with individual students.

The implementation follows a service-oriented approach using Spring Framework annotations and repository components.

2. Implemented File

FeedbackService.java

Package:

lk.sliit.feedback.service

The FeedbackService class is annotated with:

@Service
public class FeedbackService

This allows Spring to recognize it as a service component.

The class coordinates the following repositories and services:

Component	Responsibility
FeedbackSessionRepository	Retrieves feedback sessions.
AccessCodeRepository	Finds and updates access codes.
QuestionRepository	Retrieves active feedback questions.
FeedbackResponseRepository	Stores anonymous feedback responses.
AuditService	Records feedback submission activity.

3. Implemented Functionality

3.1 Access Code Validation

Implemented through:

public FeedbackSession validateAccessCode(String codeString)

The method:

1. Checks whether the access code is empty or null.
2. Searches for the access code using AccessCodeRepository.
3. Checks whether the code has already been used.
4. Retrieves the associated feedback session.
5. Checks whether the session is open.
6. Returns the valid feedback session.

Custom exceptions used:

* InvalidAccessCodeException
* DuplicateSubmissionException
* SessionClosedException

3.2 Anonymous Feedback Submission

Implemented through:

@Transactional
public void submitFeedback(
    String codeString,
    Map<String, String> answersMap
)

The submission process:

1. Validates the access code.
2. Prevents duplicate submissions.
3. Retrieves the associated feedback session.
4. Checks whether the session is open.
5. Marks the access code as used.
6. Retrieves active questions.
7. Creates answer objects from submitted values.
8. Creates a FeedbackResponse associated with the session.
9. Saves the response using FeedbackResponseRepository.
10. Records an audit event without identifying the student.

The @Transactional annotation ensures that the database operations within the method participate in a transaction. If an operation fails and the transaction is rolled back, the related changes should not be partially committed.

3.3 Retrieving Active Questions

Implemented through:

public List<Question> getActiveQuestions()

This method retrieves active questions ordered by their display order.

It allows the feedback form to display the questions available for submission.

4. Anonymous Feedback Design

Anonymity is an important feature of this implementation.

The access code is consumed separately from the response storage operation.

The response is created using:

FeedbackResponse response =
    new FeedbackResponse(session.getId());

The response is not constructed with an access-code reference or student ID.

The implementation also records an audit event using the generic actor label:

auditService.logAction(
    "ANONYMOUS_STUDENT",
    "FEEDBACK_SUBMITTED",
    "Anonymous response recorded for Session ..."
);

This avoids directly identifying the student in this audit event.

5. Object-Oriented Programming Concepts Used

Concept	Where it is used
Encapsulation	Repository and service dependencies are declared private final.
Abstraction	Repository interfaces hide the underlying data-access implementation.
Dependency injection	Dependencies are supplied through the constructor.
Composition	FeedbackService works with multiple repository and service objects.
Exception handling	Custom exceptions communicate invalid codes, duplicate submissions and closed sessions.
Collections	Map<String, String> stores submitted answers and List<Question> stores active questions.
Generics	Generic types are used in collections such as List<Question>.

6. Integration Requirements for Other Groups

The following groups must coordinate with this implementation.

G74 – Access Code and Anonymity Management

Related responsibilities: Access-code generation, validation, single-use consumption and anonymous response storage.

Required integration:

* Provide an AccessCodeRepository compatible with the methods used by FeedbackService.
* Implement findByCode() and save().
* Ensure access-code usage status is updated correctly.
* Coordinate code hashing and lookup conventions.
* Ensure access-code records are stored separately from feedback responses.
* Prevent two simultaneous submissions from consuming the same code.

Important: The current service looks up codes using findByCode(codeString.trim()). If G74 stores only hashes, both components must agree on how lookup and verification will work.

G03 – Question and Domain Model Development

Required integration:

* Provide a compatible Question model.
* Support methods such as getId(), getQuestionText(), getType(), and getSection().
* Coordinate the FeedbackSession model and its methods.
* Ensure that Answer and FeedbackResponse are compatible with the question model.
* Ensure that question activation and display ordering are supported.

G10 – Database and Repository Development

Required integration:

* Provide compatible FeedbackSessionRepository.
* Provide QuestionRepository.
* Provide FeedbackResponseRepository.
* Ensure that repository method names and return types match the service implementation.
* Maintain the database structure required for anonymous response storage.
* Ensure that access-code references are not introduced into feedback response records.

G34 – Authentication and Audit Management

Required integration:

* Provide or coordinate the AuditService.
* Support the logAction() method used by FeedbackService.
* Ensure that audit logging does not introduce student-identifying information into anonymous submission records.

G32 – Administration and Session Management

Required integration:

* Ensure feedback sessions can be created and managed.
* Ensure session opening and closing status is reflected in the FeedbackSession model.
* Coordinate the isOpen() method and session status rules.

G54 – Student Feedback Form Development

The feedback form must:

* Call getActiveQuestions() to retrieve questions.
* Display the returned questions.
* Collect answers using the expected question identifiers.
* Submit answers in the expected Map<String, String> format.
* Call validateAccessCode() before presenting the feedback form.
* Call submitFeedback() when the student submits the completed form.
* Display suitable error messages for invalid codes, duplicate submissions and closed sessions.

7. Integration Dependencies

The following flow describes how the service connects with the other components:

Student Feedback Form (G54)
          |
          v
     FeedbackService
          |
          |---- AccessCodeRepository (G74/G10 coordination)
          |
          |---- FeedbackSessionRepository (G10)
          |
          |---- QuestionRepository (G10/G03 coordination)
          |
          |---- FeedbackResponseRepository (G10/G74 coordination)
          |
          |---- AuditService (G34)
          |
          v
       MySQL Database

8. Testing Requirements

The implementation should be tested for the following situations:

1. Valid, unused access code.
2. Empty access code.
3. Invalid access code.
4. Previously used access code.
5. Closed feedback session.
6. Valid feedback submission.
7. Submission containing empty answers.
8. Multiple submission attempts using the same access code.
9. Database failure during submission and transaction rollback.
10. Verification that saved responses contain no direct student or access-code reference.

Concurrency testing should also verify that the same access code cannot be consumed by two simultaneous submissions.

9. Known Integration Considerations

Before final integration, the following points should be reviewed:

* The access-code lookup strategy must be compatible with the hashing implementation.
* Session validation should be consistent between code validation and final submission.
* Question retrieval should be restricted to questions belonging to the relevant session, rather than unintentionally using every active question.
* The database should enforce safe single-use access-code consumption under concurrent submissions.
* The audit logging implementation should preserve anonymity.
* The Spring application must have compatible dependency and transaction configuration.

10. Contribution Summary

EN25300566 – Aman H.K. has implemented the FeedbackService.java service component.

The implementation provides:

* Access-code validation.
* Duplicate-submission prevention.
* Feedback-session availability checks.
* Active question retrieval.
* Anonymous answer collection.
* Feedback response storage.
* Audit event recording.
* Transactional submission processing.

This service acts as the connection between the student feedback interface, access-code management, question management, response storage and audit logging.

⸻

Student: Aman H.K.
Student ID: EN25300566
Group: G54
Main Contribution: Feedback Service Implementation
