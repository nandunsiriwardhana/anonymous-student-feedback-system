# User Manual
## Anonymous Student Feedback System
**Course:** EC2493 Object Oriented Programming  
**Client:** SLIIT Faculty of Engineering  
**Group:** Group 3  
**Date:** November 2026  

---

### 1. Student Guide: Submitting Anonymous Feedback

#### Step 1: Open the Feedback Portal
- On your phone or laptop browser, navigate to: `http://localhost:8080/feedback`
- Alternatively, scan the session QR code displayed by your lecturer in lecture or lab.

#### Step 2: Enter Access Code
- Enter the 8-character single-use access code given to you (e.g. `A3K9M7P2`).
- Click **"Continue to Questionnaire"**.

#### Step 3: Complete the Evaluation Form
- Fill in the required fields:
  1. **General Information:** Attendance bracket, expected grade, and workload.
  2. **Lecturer Evaluation (Part A):** Select the appropriate rating (1 to 5) for explanations, organization, motivation, consultation, etc.
  3. **Lecturer Evaluation (Part B):** Circle/select **Yes** or **No** for delivery clarity, speech speed, accent, etc.
  4. **Module Evaluation:** Rate course materials, tutorial & lab relevance, and resource availability.
  5. **Qualitative Comments (Optional):** Provide free-text constructive feedback in the lecturer and module comment boxes.

#### Step 4: Submit Feedback
- Click **"Submit Anonymous Evaluation"**.
- You will see the confirmation screen: *"Thank You! Your feedback has been anonymously submitted."*
- Your token is now consumed and cannot be submitted again.

---

### 2. Administrator Guide

#### Step 1: Login
- Go to `http://localhost:8080/login`.
- Click **"Administrator"** quick-fill button or enter username `admin`, password `admin123`.

#### Step 2: Create a Feedback Session
- From the Admin Dashboard, click **"+ Create Feedback Session"**.
- Select the Module (e.g. `EC1022 - Electrical Systems`), the Lecturer in Charge (LIC), and enter the semester and enrolment count.

#### Step 3: Generate Access Codes and QR Code
- Click **"Manage"** on the session row.
- Click **"Generate Access Codes"** to create a batch of single-use codes for the class.
- Click **"View Session QR Code"** to display the QR code for in-class scanning.

#### Step 4: Close Session & Generate Report
- Once the feedback period concludes, click **"Close Session & Generate Report"**.
- If total responses exceed the threshold (default: 5), the system automatically compiles statistics and generates the official PDF report with status `PENDING_APPROVAL`.
- If responses are below threshold, report generation is refused to protect student anonymity (FR15).

#### Step 5: Audit Log & Email Tracking
- Access **"Audit Log"** from the top navigation to view the tamper-resistant activity log.
- Access **"Email Status"** to inspect automated email delivery logs and retry statuses.

---

### 3. Dean of Faculty Guide

#### Step 1: Login
- Go to `http://localhost:8080/login`.
- Click **"Dean of Faculty"** quick-fill button or enter username `dean`, password `dean123`.

#### Step 2: Review Module Evaluation Reports
- The Dean Dashboard lists all generated reports with checkboxes beside each pending report.
- Click **"Review"** to inspect in-depth metrics: response rates, overall scores (out of 5.0), top strengths, areas for improvement, and student comment sentiment summaries.
- Click **"PDF"** to view or download the compiled 4-page official evaluation document.

#### Step 3: Approve or Reject
- **To Approve:** Enter optional remarks (e.g. *"Approved. Commendable student feedback."*) and click **"Formally Approve & Email LIC"**.
  - The system updates report status to `APPROVED`.
  - The official PDF is stamped with the Dean's name and approval date.
  - The report is **automatically dispatched to the Lecturer in Charge's registered email address**.
- **To Reject:** Enter mandatory reasons for rejection and click **"Reject & Return to Admin"**.
  - The report is returned to the Administrator for corrective action.
- **Batch Approval:** Select multiple checkboxes on the dashboard and click **"Approve Selected"** to approve in bulk.

---

### 4. Lecturer in Charge (LIC) Guide

#### Step 1: Login
- Enter username `chulantha`, password `lic123` (or click quick-fill button).

#### Step 2: View Approved Reports
- The Lecturer Portal displays a read-only list of Dean-approved reports for your assigned modules.
- Click **"Download PDF"** to access the complete evaluation report.
