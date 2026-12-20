# Software Requirements Specification (SRS)
## Anonymous Student Feedback System
**Course:** EC2493 Object Oriented Programming  
**Client:** SLIIT Faculty of Engineering  
**Group:** Group 3  
**Date:** November 2026  

---

### 1. Introduction
#### 1.1 Purpose
This document specifies the software requirements for the digital Anonymous Student Feedback System developed for the SLIIT Faculty of Engineering. It replaces paper-based surveys with a privacy-preserving web application.

#### 1.2 Scope
The system facilitates:
- Collection of anonymous feedback via mobile and desktop browsers using single-use access tokens and QR codes.
- Immediate consumption and segregation of access codes to guarantee that no student identity or machine fingerprint can ever be linked to answers.
- Statistical analysis of rating distributions, mean, median, mode, standard deviation, section-level scores, and free-text sentiment summaries.
- PDF quality report compilation matching the SLIIT curriculum evaluation format.
- Multi-tier governance through the Dean's approval workflow.
- Automated email dispatch of approved reports to Lecturers in Charge (LICs).

---

### 2. Overall Description
#### 2.1 System Actors & Use Cases
1. **Student:** Accesses session via link/QR code, answers questions (1-5 ratings, Yes/No, demographics, comments), submits anonymously.
2. **Administrator:** Creates and manages course modules, lecturers, and feedback sessions; generates access codes; monitors audit logs and email delivery statuses.
3. **Dean of Faculty:** Reviews pending evaluation reports in a dedicated review portal; approves or rejects reports with written comments; performs batch approvals.
4. **Lecturer in Charge (LIC):** Receives approved PDF evaluation reports via automated email; has read-only portal access to view their own approved module reports.

#### 2.2 Assumptions & Dependencies
- Feedback forms must run on any modern web browser and be usable on screens down to 360px width.
- The system must persist data in an embedded relational SQL database (H2).
- Email delivery must support sandbox SMTP services (e.g. Mailtrap) or mock simulation without failing if external network access is restricted.

---

### 3. Functional Requirements

| ID | Requirement Description |
| :--- | :--- |
| **FR1** | Mobile and desktop browser responsiveness down to 360px viewport. |
| **FR2** | Access through single-use access code or QR code linked to module + lecturer + semester. |
| **FR3** | Question types include 1-5 rating scales, multiple choice, Yes/No, and free-text comments. |
| **FR4** | Validation of mandatory questions with clear error indicators. |
| **FR5** | Enforcement of single submission per access code. |
| **FR6** | Submission confirmation without displaying or storing personal information. |
| **FR7** | Administrative management of modules, lecturers, semesters, and session dates. |
| **FR8** | Management of question items and assignment to evaluation sessions. |
| **FR9** | Administrative generation of single-use access codes and session QR codes; manual session closure. |
| **FR10** | Multi-tenancy support across multiple simultaneous modules and lecturers. |
| **FR11** | Automatic calculation per question: count, mean, median, mode, standard deviation, and rating percentage distributions. |
| **FR12** | Section-level scores, overall score (out of 5.0), and response rate calculation against enrolled student count. |
| **FR13** | Sentiment analysis (Positive, Negative, Neutral) and keyword frequency extraction from qualitative comments. |
| **FR14** | Automated generation of 4-page PDF quality reports matching the SLIIT format with JFreeChart visualizations. |
| **FR15** | Enforcement of minimum-response threshold (default: 5) to protect student anonymity. |
| **FR16** | Report workflow state management: `DRAFT` → `PENDING_APPROVAL` → `APPROVED` or `REJECTED`. |
| **FR17** | Role-based Dean review portal with checkbox-based report listing and approval/rejection comments. |
| **FR18** | Routing of rejected reports back to administrator with Dean's written remarks. |
| **FR19** | Immutable audit log recording all administrative and approval state changes without student data. |
| **FR20** | Automated email dispatch of approved PDF reports to the LIC. |
| **FR21** | Configurable email retry policy; strict prohibition of emailing reports prior to Dean approval. |
| **FR22** | Logging of email delivery statuses (`SENT`, `PENDING`, `RETRYING`, `FAILED`). |
| **FR23** | Role-based authentication for Administrator, Dean, and LIC; no login requirement for students. |
| **FR24** | Secure storage of staff passwords using salted cryptographic hashes (BCrypt). |

---

### 4. Non-Functional Requirements
- **Anonymity:** No user ID, student ID, IP address, device fingerprint, or high-precision timestamp is ever saved with a student response.
- **Usability:** Student survey completion time under 10 minutes on a 360px mobile screen.
- **Reliability:** Custom exceptions and robust error logging prevent application crashes upon malformed input.
- **Maintainability:** Layered package structure (`model`, `repository`, `service`, `controller`, `dto`, `exception`), strict OOP design, and Javadoc on public methods.
- **Testability:** Unit test coverage exceeding 60% across service and analysis layers.
- **Configurability:** Externalized configuration in `application.properties` for database paths, SMTP settings, and anonymity thresholds.
