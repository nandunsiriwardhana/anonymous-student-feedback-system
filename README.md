# G03 – Domain Model Development

**Student Name:** Fonseka M.L.A.N.  
**Student ID:** EN25300079  
**Group:** G03  
**Project:** Anonymous Student Feedback System  
**Module:** Object-Oriented Programming

## 1. Project Overview

This contribution focuses on developing the core domain model classes for the Anonymous Student Feedback System.

The domain models represent important entities within the system, including academic modules, lecturers, and feedback sessions.

The implementation follows Object-Oriented Programming principles to ensure that the classes are reusable, maintainable, and properly validated.

## 2. Assigned Responsibilities

The following Java classes are included in this contribution:

| Java Class | Responsibility |
|---|---|
| `Module.java` | Represents an academic module and its relevant information. |
| `Lecturer.java` | Represents a lecturer and their associated information. |
| `Session.java` | Represents a feedback session and its relevant details. |

## 3. Implementation Requirements

### 3.1 Module Class

The `Module` class represents an academic module.

Expected functionality:
- Store module identification and module information.
- Validate module attributes.
- Prevent invalid module objects from being created.
- Provide appropriate methods to access module information.

### 3.2 Lecturer Class

The `Lecturer` class represents a lecturer associated with academic modules.

Expected functionality:
- Store lecturer identification and personal or professional information required by the system.
- Validate lecturer information.
- Prevent invalid lecturer objects from being created.
- Provide appropriate methods to access lecturer information.

### 3.3 Session Class

The `Session` class represents a student feedback session.

Expected functionality:
- Store feedback session information.
- Validate session details and dates.
- Ensure that session information follows the required rules.
- Provide methods to access session information and determine its status where applicable.

## 4. Object-Oriented Programming Concepts

The implementation should demonstrate the following OOP concepts:

| OOP Concept | Application |
|---|---|
| Encapsulation | Keeping class attributes private and controlling access through methods. |
| Abstraction | Representing real-world academic entities using simplified Java classes. |
| Constructors | Initializing objects with the required information. |
| Data validation | Checking input values before accepting object creation. |
| Immutability | Preventing unwanted modification of object state after creation. |
| Exception handling | Handling invalid data using appropriate custom exceptions. |

## 5. Validation and Custom Exceptions

Input validation is important to maintain the correctness of domain objects.

The implementation should check for:
- Missing or empty required values.
- Invalid identification values.
- Invalid lecturer information.
- Invalid session dates.
- Other conditions specified in the project requirements.

Custom exceptions should be implemented where appropriate to communicate validation errors clearly.

## 6. Testing Requirements

The following tests should be performed:

1. Create valid Module objects.
2. Attempt to create Module objects with invalid information.
3. Create valid Lecturer objects.
4. Test invalid Lecturer information.
5. Create valid Session objects.
6. Test invalid session dates and other session information.
7. Verify that immutable objects cannot be modified after creation.
8. Verify that custom exceptions are triggered for invalid input.

## 7. Project Structure

The intended source-code structure is:

```text
src/
└── main/
    └── java/
        └── com/
            └── mycompany/
                └── model/
                    ├── Module.java
                    ├── Lecturer.java
                    └── Session.java
```

Custom exception classes may be placed in a separate exception package.

## 8. Integration with Other Groups

These domain model classes will be used by other components of the Anonymous Student Feedback System.

They should be integrated with:
- G10 – Database and Repository Development.
- G34 – User Authentication and Role Management.
- G47/G32 – Administrative and reporting components.
- G54 – Student Feedback Form Development.

Class names, attributes, constructors, and method signatures should be coordinated with the relevant groups to avoid duplicate or incompatible implementations.

## 9. Contribution Summary

The contribution of EN25300079 focuses on developing the Module, Lecturer, and Session domain models with appropriate validation, immutability, and custom exception handling.

These classes provide the object-oriented foundation required by other components of the Anonymous Student Feedback System.

---

**Student:** Fonseka M.L.A.N.  
**Student ID:** EN25300079  
**Group:** G03
