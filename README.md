G54 – Student Feedback Form Development

## Student Information

Student:Madusanka E.K.D.
Registration Number:EN25300142
Group:G54
Component:Student Feedback Form Development
Files:
  - `HomeController.java`
  - `StudentFeedbackController.java`

## 1. Overview

This branch contains the Spring MVC controllers for the student-facing feedback interface of the Anonymous Student Feedback System.

The main responsibility is to allow students to access a feedback form using a single-use access code, answer the available questions, and submit feedback without providing personal identifying information.

## 2. Implemented Features

### 2.1 HomeController

The `HomeController` handles requests to the application's root URL.

- Maps the `/` URL using `@GetMapping`.
- Returns the `index` view to display the home page.

### 2.2 StudentFeedbackController

The `StudentFeedbackController` handles student feedback-related requests under the `/feedback` URL.

**Access-code entry**
- Displays the access-code entry page.
- Accepts an optional access code from a QR-code link.
- Redirects to the feedback form when a code is provided.

**Feedback form display**
- Validates the access code through `FeedbackService`.
- Checks whether the code is valid, unused, and associated with an open session.
- Retrieves active questions.
- Passes the session, access code, and questions to the feedback form view.

**Mandatory question validation**
- Checks whether mandatory questions have been answered.
- Displays an error message if a mandatory answer is missing.
- Returns the student to the feedback form.

**Feedback submission**
- Sends the access code and submitted answers to `FeedbackService`.
- Redirects the student to the success page after successful submission.
- Displays an error message when an exception occurs.

**Success page**
- Displays the feedback submission confirmation page.

**QR-code generation**
- Uses the ZXing library to generate QR-code images in PNG format.
- Provides a QR-code endpoint under `/feedback/qr/{sessionId}`.

## 3. Technologies and Concepts Used

- Java
- Spring Boot / Spring MVC
- Controller annotations: `@Controller`, `@GetMapping`, `@PostMapping`, and `@RequestMapping`
- Dependency injection through constructor injection
- Model attributes for passing data to views
- Exception handling
- Java collections (`List` and `Map`)
- ZXing library for QR-code generation

## 4. Files and Components Required for Integration

The following components are used by this branch or are required for the complete student feedback workflow.

| Connected group / component | Required contribution |
|---|---|
| **G10 – Database and Repository Development** | Provide the database-backed repositories and compatible session, question, and response models. |
| **G74 – Submission Code and Anonymity Management** | Provide single-use access-code generation, validation, consumption, and duplicate-submission prevention. |
| **G03 – Question and Domain Classes** | Provide compatible question classes and validation methods. |
| **G54 – FeedbackService** | Provide the service methods used by the controllers, including `validateAccessCode()`, `getActiveQuestions()`, and `submitFeedback()`. |
| **G32 – Session Management (Worksheet B C2)** | Ensure session status and opening/closing rules are compatible with the feedback workflow. |

## 5. Required View Templates

The controller refers to the following Thymeleaf or Spring MVC view templates:

```text
templates/
├── index.html
└── student/
    ├── enter-code.html
    ├── form.html
    └── success.html
```

These templates must be available for the corresponding controller methods to render the pages successfully.

## 6. Integration Notes and Items to Verify

- The `FeedbackService` must provide all three methods called by `StudentFeedbackController`.
- The `Question` class must provide `isMandatory()`, `getId()`, and `getQuestionText()`.
- The `FeedbackSession` class must be compatible with the session object returned by `FeedbackService`.
- The QR-code generation method currently uses a default `http://localhost:8080/feedback` URL when no URL is supplied. This should be changed to the deployed application URL when the system is hosted.
- The QR-code method accepts a `sessionId`, but the current implementation does not use it to construct the target URL. Session-specific QR links should be agreed with the access-code/session management team.
- The QR-code endpoint should be checked to ensure that only trusted application URLs can be supplied through its optional `url` parameter.
- The feedback form must submit answers using parameter names such as `q_1`, `q_2`, and so on, matching the question IDs.
- The service and database layers must ensure that a used access code cannot submit feedback again.

## 7. Testing Required

The following scenarios should be tested after integration:

1. Opening the home page.
2. Opening the access-code entry page.
3. Entering a valid access code.
4. Entering an invalid access code.
5. Attempting to reuse an already-used access code.
6. Attempting to access
