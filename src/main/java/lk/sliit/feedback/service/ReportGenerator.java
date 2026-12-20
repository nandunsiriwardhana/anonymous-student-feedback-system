package lk.sliit.feedback.service;

import lk.sliit.feedback.dto.AnalysisResult;
import lk.sliit.feedback.model.Report;

import java.io.OutputStream;

/**
 * Interface for Report Generation (Section 7.1 #3 & #4 Polymorphism & Interfaces).
 * Report generators can output PDF, HTML, or other formats.
 */
public interface ReportGenerator {

    /**
     * Generates a complete report file into the provided output stream.
     *
     * @param report Analysis report entity
     * @param analysis Detailed statistical analysis results
     * @param outputStream Target stream for the generated document
     */
    void generateReport(Report report, AnalysisResult analysis, OutputStream outputStream);

    /**
     * Returns the file extension for this report generator (e.g. "pdf", "html").
     */
    String getFileExtension();
}
