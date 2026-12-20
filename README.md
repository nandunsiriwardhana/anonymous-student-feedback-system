# Ashik F.A. – Individual Contribution

**Student Name:** Ashik F.A.  
**Student ID:** EN25300431  
**Main Group:** C1  
**Subgroup:** G72  
**Project:** Development of an Anonymous Student Feedback System  
**Module:** EC2493 – Object Oriented Programming

## 1. Assigned Responsibility

According to Project Worksheet B (Main Group C1, dated 25 November 2026), 
Ashik F.A. was assigned responsibility for the **ChartGenerator** component of the Anonymous Student Feedback System.

Her assigned tasks included:

- Developing bar charts and pie charts.
- Visualising section average results.
- Representing rating distributions obtained from student feedback.
- Supporting the reporting process through graphical representations of feedback data.

## 2. Work Completed

The submitted `PdfReportGenerator.java` file demonstrates the implementation of PDF report generation and
the integration of graphical representations of feedback results.

The main functionalities implemented include:

### 2.1 PDF Report Generation

The `generateReport()` method is responsible for generating a structured PDF report using the OpenPDF library.

The implementation includes:

- Creating an A4-sized PDF document.
- Displaying module code, module name and lecturer details.
- Including the report generation or approval date.
- Displaying the total number of responses.
- Organising report information across multiple pages.
- Including charts, statistical tables and feedback comments.
- Displaying an executive summary and Dean approval information.

### 2.2 Bar Chart Generation

The `addChartCell()` method is used to generate bar charts using the JFreeChart library.

Its main responsibilities include:

- Retrieving question statistics from the `QuestionStats` object.
- Extracting rating distribution data.
- Creating a dataset using `DefaultCategoryDataset`.
- Generating vertical bar charts using `ChartFactory.createBarChart()`.
- Customising chart appearance, including background, title font, bar colour and axis settings.
- Converting generated charts into images and inserting them into the PDF report.
- Handling unavailable distribution data by displaying an N/A category.

The generated charts represent different feedback areas, including attendance, expected grades, workload,
lecturer explanations, conduct of sessions and student participation.

### 2.3 Yes/No Result Tables

The `createYesNoTable()` method generates tables displaying feedback statements and their corresponding Yes percentages.

The `getYesPercent()` method retrieves the relevant Yes percentage from the question distribution data.

These methods help present feedback results in a clear and organised tabular format.

### 2.4 Student Comment Sections

The PDF report contains separate sections for additional comments about the lecturer and the module.

The implementation retrieves comments from `AnalysisResult` through `CommentSentiment` objects and displays them in numbered tables.

### 2.5 Executive Summary

The report also includes an executive summary containing:

- Overall rating score.
- Response rate.
- Total responses and enrolled student count.
- Top strengths.
- Areas for improvement.
- Report status.
- Dean approval details and remarks, when available.

## 3. Technologies and Programming Concepts Used

The implementation uses the following technologies and concepts:

- **Java:** Main programming language.
- **OpenPDF:** Used to create and format PDF reports.
- **JFreeChart:** Used to generate graphical representations of feedback results.
- **Java Collections:** Used through List and Map to manage statistical and comment data.
- **Object-Oriented Programming:** Used to organise report-generation functionality.
- **Interfaces:** The `PdfReportGenerator` class implements the `ReportGenerator` interface.
- **Exception Handling:** Used to handle errors during PDF generation and chart creation.
- **Spring Framework:** The `@Service` annotation registers the report generator as a service component.

## 4. Contribution to the Overall Project

Ashik's contribution supports the reporting functionality of the Anonymous Student Feedback System.

Her submitted implementation helps transform analysed student feedback into a structured PDF report
containing graphical representations, statistical information, Yes/No result tables, student comments and an executive summary.

This makes the feedback results easier for the relevant academic staff to understand and review.

## 5. Conclusion

Ashik F.A. contributed to the reporting and visualisation functionality of the Anonymous Student Feedback System. 
The submitted `PdfReportGenerator.java` implementation demonstrates
the use of Java, OpenPDF and JFreeChart to generate structured PDF reports
and integrate bar charts based on student feedback data.

**Note:** According to Worksheet B, her assigned responsibility also included pie charts.
However, the supplied `PdfReportGenerator.java` file demonstrates bar-chart generation 
rather than a separate pie-chart implementation. A pie-chart contribution should only be claimed
if the relevant implementation is available in the project.
