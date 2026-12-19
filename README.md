G32 PDF Report Generation: EN25300296

The `ReportGenerator` interface, and the report cover page details and executive summary.


Files I am submitting

File	What it is
`ReportGenerator.java`	The interface every report format implements
`Report.java`	The report entity: module, lecturer, semester, response counts, status, Dean details, PDF path
`ReportViewController.java`	Endpoints to download the saved PDF and to preview a report


The cover details (header block at the start of `generateReport`) and the "Executive Summary & Faculty Approval" box (at the end of `generateReport`) are in `PdfReportGenerator.java`, which is submitted with EN25300213's files because the section results and comments are in the same class. 


Cover details	Module code and name, lecturer, date and number of responses, read from `Report`
Executive summary	Overall score, response rate, top strengths, areas for improvement, report status, Dean name and remarks


OOP concepts used
Interface and abstraction: `ReportGenerator` hides the output format. `PdfReportGenerator` is one implementation.
Polymorphism: callers use the interface, so other formats can be added.
Encapsulation: `Report` has private fields with getters and setters.
Enumeration: `ReportStatus` models the report life cycle.
Dependency injection: `ReportViewController` receives its repositories and `AnalysisStrategy` through the constructor.
`@Entity` and `@Table(name = "reports")` map `Report` to a database table.


Libraries

Java 17, Spring Boot, Spring Data JPA, OpenPDF, JUnit 5.


