package lk.sliit.feedback.service;

import lk.sliit.feedback.dto.AnalysisResult;
import lk.sliit.feedback.model.Report;

import java.io.OutputStream;

/**
 * Interface for Report Generation 
 */

public interface ReportGenerator {

   /*
 * Generates the complete report file using the report information,
 * statistical analysis results, and the provided output stream.
 */

    void generateReport(Report report, AnalysisResult analysis, OutputStream outputStream);

    /**
     * Returns the file extension for this report generator
     */

    String getFileExtension();
}
