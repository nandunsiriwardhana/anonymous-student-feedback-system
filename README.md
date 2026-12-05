# Anonymous Student Feedback System

A Java-based Anonymous Student Feedback System developed as a group project for the EC2493 Object-Oriented Programming module at SLIIT.

## 1. Project Overview

The system is designed to collect student feedback anonymously about lecturers and academic modules.

It provides a database structure for managing lecturers, modules, semesters, feedback sessions, questions, access codes, responses, reports, and staff activities.

## 2. Technologies Used

- Java
- Maven
- MySQL 8.4
- JDBC
- NetBeans IDE

## 3. Database Structure

The database name is `companyc_feedback`.

It contains the following 10 tables:

| Table | Purpose |
|---|---|
| `lecturers` | Stores lecturer information |
| `modules` | Stores academic module information |
| `semesters` | Stores semester information |
| `feedback_sessions` | Stores feedback session details |
| `questions` | Stores questions belonging to feedback sessions |
| `access_codes` | Stores hashed student access codes and their usage status |
| `responses` | Stores student feedback answers |
| `staff_users` | Stores staff account information |
| `reports` | Stores generated report information |
| `audit_logs` | Records staff activities |

## 4. Anonymous Feedback Design

The database is structured to support anonymous feedback collection.

- The `responses` table does not contain student IDs.
- The `responses` table does not contain access-code references.
- Access codes are stored separately in the `access_codes` table.
- Access codes are stored as hashes rather than plain