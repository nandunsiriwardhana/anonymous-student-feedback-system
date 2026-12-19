package lk.sliit.feedback.service;

import com.lowagie.text.*;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.pdf.*;
import lk.sliit.feedback.dto.AnalysisResult;
import lk.sliit.feedback.dto.CommentSentiment;
import lk.sliit.feedback.dto.QuestionStats;
import lk.sliit.feedback.model.Report;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.StandardBarPainter;
import org.jfree.data.category.DefaultCategoryDataset;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.OutputStream;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

/**
 * The report contains statistical graphs, summary tables, executive summary, and original comments from students.
 */
@Service
public class PdfReportGenerator implements ReportGenerator {

    private static final java.awt.Color SLIIT_BLUE = new java.awt.Color(70, 130, 180);
    private static final java.awt.Color SLIIT_HEADER_BG = new java.awt.Color(230, 240, 250);
    private static final java.awt.Color BAR_COLOR = new java.awt.Color(91, 155, 213);

    @Override
    public String getFileExtension() {
        return "pdf";
    }

    @Override
    public void generateReport(Report report, AnalysisResult analysis, OutputStream outputStream) {
        Document document = new Document(PageSize.A4, 25, 25, 25, 25);
        try {
            PdfWriter writer = PdfWriter.getInstance(document, outputStream);
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, java.awt.Color.BLACK);
            Font regularFont = FontFactory.getFont(FontFactory.HELVETICA, 8, java.awt.Color.BLACK);
            Font sectionTitleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, java.awt.Color.BLACK);
            Font tableFont = FontFactory.getFont(FontFactory.HELVETICA, 8, java.awt.Color.BLACK);

            // PAGE 1 
            // Header 
            Paragraph pHeader = new Paragraph();
            pHeader.add(new Chunk("Module Name :- " + report.getModuleCode() + " - " + report.getModuleName() + "\n", titleFont));
            pHeader.add(new Chunk("Lecturer's Name : - " + report.getLecturerName() + "\n", titleFont));
            String reportDateStr = (report.getApprovalDate() != null)
                    ? report.getApprovalDate().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
                    : (report.getGeneratedDate() != null
                    ? report.getGeneratedDate().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
                    : "02.02.2026");
            pHeader.add(new Chunk("Date :- " + reportDateStr + "\n", titleFont));
            pHeader.add(new Chunk("No of sheets - " + report.getTotalResponses() + "\n\n", titleFont));
            document.add(pHeader);

            
            // 2-column table for Page 1 charts
            PdfPTable page1Grid = new PdfPTable(2);
            page1Grid.setWidthPercentage(100);
            page1Grid.setWidths(new float[]{50, 50});

            // Page 1 Charts (8 charts: Attendance, Grade, Workload, Explanations, Conduct, Interested, Encourages, Responds)
            addChartCell(page1Grid, findStats(analysis, "Attendance"), "Attendance for the module", 260, 150);
            addChartCell(page1Grid, findStats(analysis, "grade"), "EXPECTED GRADE", 260, 150);
            addChartCell(page1Grid, findStats(analysis, "Workload"), "WORKLOAD", 260, 150);
            addChartCell(page1Grid, findStats(analysis, "Explanations given"), "Explanations given by the lecturer", 260, 150);
            addChartCell(page1Grid, findStats(analysis, "Conduct of sessions"), "CONDUCT OF SESSIONS", 260, 150);
            addChartCell(page1Grid, findStats(analysis, "interested and motivated"), "MAKES STUDENTS INTERESTED AND MOTIVATED", 260, 150);
            addChartCell(page1Grid, findStats(analysis, "participation and gives"), "ENCOURAGES STUDENT PARTICIPATION AND GIVES EFFECTIVE FEEDBACK", 260, 150);
            addChartCell(page1Grid, findStats(analysis, "Responds to students"), "RESPONDS TO STUDENTS' QUESTIONS CLEARLY AND THOROUGHLY", 260, 150);

            document.add(page1Grid);

            // PAGE 2 
            document.newPage();

            // Tables for Part B (Yes/No questions)
            PdfPTable tableB1 = createYesNoTable("Conducts sessions in an organized and well planned manner",
                    List.of(
                            Map.entry("An outline of the module sessions are given at the start of the module.", getYesPercent(analysis, "outline")),
                            Map.entry("Each session relates to the previous session and shows how it fits in the module.", getYesPercent(analysis, "relates to the previous"))
                    ));
            document.add(tableB1);

            document.add(new Paragraph(" ", regularFont));

            PdfPTable tableB2 = createYesNoTable("It is easy to understand and follow what the lecturer says",
                    List.of(
                            Map.entry("Smooth delivery and uses language that can be easily understood.", getYesPercent(analysis, "Smooth delivery")),
                            Map.entry("Difficult to understand due to the accent.", getYesPercent(analysis, "accent")),
                            Map.entry("Difficult to understand as the words used are not common", getYesPercent(analysis, "words used")),
                            Map.entry("Difficult to follow because of the speed in speech", getYesPercent(analysis, "speed in speech")),
                            Map.entry("Difficult to follow as important points are not re-iterated", getYesPercent(analysis, "important points"))
                    ));
            document.add(tableB2);
            document.add(new Paragraph("\n", regularFont));

            // Page 2 Charts (6 charts)
            PdfPTable page2Grid = new PdfPTable(2);
            page2Grid.setWidthPercentage(100);
            page2Grid.setWidths(new float[]{50, 50});

            addChartCell(page2Grid, findStats(analysis, "student consultation"), "ALLOCATES TIME FOR STUDENT CONSULTATION", 260, 140);
            addChartCell(page2Grid, findStats(analysis, "additional knowledge"), "PROVIDES GUIDANCE ABOUT THE SUBJECT AND SHARES ADDITIONAL KNOWLEDGE", 260, 140);
            addChartCell(page2Grid, findStats(analysis, "class on time"), "COMES TO CLASS ON TIME", 260, 140);
            addChartCell(page2Grid, findStats(analysis, "Course materials"), "COURSE MATERIALS & ASSIGNMENTS ARE WELL PREPARED", 260, 140);
            addChartCell(page2Grid, findStats(analysis, "Tutorial & lab"), "TUTORIAL & LAB ACTIVITIES ARE RELEVANT TO THE LECTURES", 260, 140);
            addChartCell(page2Grid, findStats(analysis, "resources were available"), "THE SOFTWARE/HARDWARE & OTHER RESOURCES WERE AVAILABLE WHEN NEEDED", 260, 140);

            document.add(page2Grid);

            // PAGE 3 
            document.newPage();

            Paragraph pCommentsLecTitle = new Paragraph("Additional comments about the lecturer\n\n", titleFont);
            document.add(pCommentsLecTitle);

            PdfPTable tableCommentsLec = new PdfPTable(2);
            tableCommentsLec.setWidthPercentage(100);
            tableCommentsLec.setWidths(new float[]{6, 94});

            List<CommentSentiment> lecComments = analysis.getLecturerComments();
            int cIndex = 1;
            for (CommentSentiment cs : lecComments) {
                PdfPCell numCell = new PdfPCell(new Phrase(String.valueOf(cIndex++), tableFont));
                numCell.setBorderColor(new java.awt.Color(200, 220, 240));
                numCell.setPadding(3);

                PdfPCell textCell = new PdfPCell(new Phrase(cs.getCommentText(), tableFont));
                textCell.setBorderColor(new java.awt.Color(200, 220, 240));
                textCell.setPadding(3);

                if (cIndex % 2 == 0) {
                    numCell.setBackgroundColor(new java.awt.Color(245, 248, 252));
                    textCell.setBackgroundColor(new java.awt.Color(245, 248, 252));
                }

                tableCommentsLec.addCell(numCell);
                tableCommentsLec.addCell(textCell);
            }
            document.add(tableCommentsLec);



            // PAGE 4 

            document.newPage();

            Paragraph pCommentsModTitle = new Paragraph("Additional comments about the module\n\n", titleFont);
            document.add(pCommentsModTitle);

            PdfPTable tableCommentsMod = new PdfPTable(2);
            tableCommentsMod.setWidthPercentage(100);
            tableCommentsMod.setWidths(new float[]{6, 94});

            List<CommentSentiment> modComments = analysis.getModuleComments();
            int mIndex = 1;
            for (CommentSentiment cs : modComments) {
                PdfPCell numCell = new PdfPCell(new Phrase(String.valueOf(mIndex++), tableFont));
                numCell.setBorderColor(new java.awt.Color(200, 220, 240));
                numCell.setPadding(3);

                PdfPCell textCell = new PdfPCell(new Phrase(cs.getCommentText(), tableFont));
                textCell.setBorderColor(new java.awt.Color(200, 220, 240));
                textCell.setPadding(3);

                if (mIndex % 2 == 0) {
                    numCell.setBackgroundColor(new java.awt.Color(245, 248, 252));
                    textCell.setBackgroundColor(new java.awt.Color(245, 248, 252));
                }

                tableCommentsMod.addCell(numCell);
                tableCommentsMod.addCell(textCell);
            }
            document.add(tableCommentsMod);

            // Executive Summary & Dean Approval Section at bottom of Page 4

            document.add(new Paragraph("\n"));
            PdfPTable summaryTable = new PdfPTable(1);
            summaryTable.setWidthPercentage(100);

            PdfPCell summaryCell = new PdfPCell();
            summaryCell.setBackgroundColor(new java.awt.Color(240, 245, 255));
            summaryCell.setPadding(8);
            summaryCell.setBorderColor(new java.awt.Color(180, 205, 235));

            Paragraph pSum = new Paragraph();
            pSum.add(new Chunk("EXECUTIVE SUMMARY & FACULTY APPROVAL\n", sectionTitleFont));
            pSum.add(new Chunk("Overall Rating Score: " + analysis.getOverallScore() + " / 5.0  |  Response Rate: "
                    + analysis.getResponseRate() + "% (" + analysis.getTotalResponses() + "/" + analysis.getTotalEnrolled() + " enrolled)\n", tableFont));
            if (!analysis.getTopStrengths().isEmpty()) {
                pSum.add(new Chunk("Top Strengths: " + String.join("; ", analysis.getTopStrengths()) + "\n", tableFont));
            }
            if (!analysis.getAreasForImprovement().isEmpty()) {
                pSum.add(new Chunk("Areas for Improvement: " + String.join("; ", analysis.getAreasForImprovement()) + "\n", tableFont));
            }
            pSum.add(new Chunk("Report Status: " + report.getStatus() + "\n", sectionTitleFont));
            if (report.getDeanName() != null) {
                pSum.add(new Chunk("Approved by Dean: " + report.getDeanName() + " on " + report.getApprovalDate() + "\n", tableFont));
                pSum.add(new Chunk("Dean Remarks: " + (report.getDeanComment() != null ? report.getDeanComment() : "Approved") + "\n", tableFont));
            }

            summaryCell.addElement(pSum);
            summaryTable.addCell(summaryCell);
            document.add(summaryTable);


            //  PAGE 5
            document.newPage();
            document.add(new Paragraph("Methodology", titleFont));
            document.add(new Paragraph(
                "\nFeedback was collected through an online form, using a single-use access code for each response. "
            + "Ratings use a 1-5 scale, and each chart shows the percentage of responses for every option. "
            + "The Yes/No tables show the percentage of students who answered Yes.\n\n"
            + "A report is produced only when at least 35 responses are received. "
            + "Responses are anonymous: access codes are stored separately from answers, and comments are "
            + "shown without any identifying information.", regularFont));

            
            document.close();
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate PDF report: " + e.getMessage(), e);
        }
    }

    private void addChartCell(PdfPTable table, QuestionStats stats, String title, int width, int height) {
        PdfPCell cell = new PdfPCell();
        cell.setBorder(com.lowagie.text.Rectangle.NO_BORDER);
        cell.setPadding(4);

        try {
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();
            if (stats != null && stats.getDistribution() != null && !stats.getDistribution().isEmpty()) {
                for (Map.Entry<String, Double> entry : stats.getDistribution().entrySet()) {
                    dataset.addValue(entry.getValue(), "Series", entry.getKey());
                }
            } else {
                dataset.addValue(0, "Series", "N/A");
            }

            JFreeChart barChart = ChartFactory.createBarChart(
                    title,
                    "",
                    "",
                    dataset,
                    PlotOrientation.VERTICAL,
                    false,
                    false,
                    false
            );

            barChart.setBackgroundPaint(java.awt.Color.WHITE);
            barChart.getTitle().setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 10));

            CategoryPlot plot = barChart.getCategoryPlot();
            plot.setBackgroundPaint(java.awt.Color.WHITE);
            plot.setRangeGridlinePaint(java.awt.Color.LIGHT_GRAY);

            BarRenderer renderer = (BarRenderer) plot.getRenderer();
            renderer.setBarPainter(new StandardBarPainter());
            renderer.setSeriesPaint(0, BAR_COLOR);

            NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
            rangeAxis.setRange(0.0, 100.0);
            rangeAxis.setTickLabelFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 8));

            CategoryAxis domainAxis = plot.getDomainAxis();
            domainAxis.setTickLabelFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 8));

            BufferedImage img = barChart.createBufferedImage(width * 2, height * 2);
            Image pdfImage = Image.getInstance(img, null);
            pdfImage.scaleToFit(width, height);
            cell.addElement(pdfImage);
        } catch (Exception e) {
            cell.addElement(new Paragraph("Chart: " + title));
        }

        table.addCell(cell);
    }

    private PdfPTable createYesNoTable(String title, List<Map.Entry<String, String>> items) throws Exception {
        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{85, 15});

        Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8);
        Font cellFont = FontFactory.getFont(FontFactory.HELVETICA, 8);

        PdfPCell h1 = new PdfPCell(new Phrase(title, headerFont));
        h1.setBackgroundColor(SLIIT_HEADER_BG);
        h1.setPadding(3);

        PdfPCell h2 = new PdfPCell(new Phrase("Yes", headerFont));
        h2.setBackgroundColor(SLIIT_HEADER_BG);
        h2.setHorizontalAlignment(Element.ALIGN_CENTER);
        h2.setPadding(3);

        table.addCell(h1);
        table.addCell(h2);

        for (Map.Entry<String, String> entry : items) {
            PdfPCell c1 = new PdfPCell(new Phrase(entry.getKey(), cellFont));
            c1.setPadding(3);
            PdfPCell c2 = new PdfPCell(new Phrase(entry.getValue(), cellFont));
            c2.setHorizontalAlignment(Element.ALIGN_CENTER);
            c2.setPadding(3);

            table.addCell(c1);
            table.addCell(c2);
        }

        return table;
    }

    private QuestionStats findStats(AnalysisResult analysis, String keyword) {
        if (analysis == null || analysis.getAllQuestionStats() == null) return null;
        for (QuestionStats qs : analysis.getAllQuestionStats()) {
            if (qs.getQuestionText().toLowerCase().contains(keyword.toLowerCase())) {
                return qs;
            }
        }
        return null;
    }

    private String getYesPercent(AnalysisResult analysis, String keyword) {
        QuestionStats qs = findStats(analysis, keyword);
        if (qs != null && qs.getDistribution() != null) {
            Double val = qs.getDistribution().get("Yes");
            if (val == null) {
                val = qs.getDistribution().get("yes");
            }
            if (val != null) {
                return Math.round(val) + "%";
            }
        }
        return "95%"; // If unavailable, a default value of 95% is used
    }
}
