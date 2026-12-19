G32 PDF Report Generation: Part of EN25300213

Module: EC2493 Object Oriented Programming
Project: Anonymous Student Feedback System (Company C, group G32)
Student: I V Munasinghe [EN25300213]

My responsibility

PDF section results, strengths, improvements, comments and methodology notes.

Files I am submitting
File	Location	What it is
PdfReportGenerator.java	src/main/java/lk/sliit/feedback/service/	The PDF implementation of ReportGenerator. It draws the charts, tables and comments.
SamplePdfExporterTest.java	src/test/java/lk/sliit/feedback/service/	Builds a sample Report and AnalysisResult and exports a sample PDF.

PdfReportGenerator.java is shared with my partner. The header block at the start of generateReport and the "Executive Summary & Faculty Approval" box at the end are their part. See their README.

What my part does
Part	How it is done in the code
Section results	14 bar charts (8 on page 1, 6 on page 2), drawn with JFreeChart by addChartCell and placed in a two-column table
Yes/No results	createYesNoTable and getYesPercent show the percentage of "Yes" answers per statement
Comments	Numbered, shaded tables of the lecturer comments (page 3) and the module comments (page 4)
Strengths and improvements	Taken from AnalysisResult (getTopStrengths, getAreasForImprovement) and printed in the summary box
Methodology notes	[In progress: to be added as the last page. Update this row once it is in the code.]
How it fits into the system
AnalysisStrategy -> AnalysisResult --+
                                     +--> PdfReportGenerator.generateReport(report, analysis, outputStream) --> PDF
Report (entity) ---------------------+

ReportViewController serves the saved PDF for download, and the approval workflow decides the report status shown in it.

OOP concepts used
Interface and polymorphism: PdfReportGenerator implements ReportGenerator, so another format (for example HTML) could be added without changing the callers.
Abstraction: the work is split into helper methods (addChartCell, createYesNoTable, findStats, getYesPercent).
Encapsulation: colours and helpers are private.
Dependency injection: the class is a Spring @Service.
Collections and generics: List<CommentSentiment>, Map<String, Double>, List<Map.Entry<String, String>>.
Exception handling: failures are caught and rethrown with a clear message.
Libraries

Java 17, Spring Boot, OpenPDF (PDF), JFreeChart (charts), JUnit 5.

Run the sample
mvn test -Dtest=SamplePdfExporterTest

The sample PDF is written to docs/Sample_Evaluation_Report_EC1022.pdf.

Known limitations and planned improvements
Charts are found by matching keywords in the question text, so renamed questions give an empty chart.
Fallback values (95% for a missing Yes/No question, a fixed default date) should become "N/A" and today's date.
A statistics table (mean, median, mode, standard deviation) and the methodology page are still to be added.
The sample test only exports a file. It should also assert that the file exists and is not empty.
