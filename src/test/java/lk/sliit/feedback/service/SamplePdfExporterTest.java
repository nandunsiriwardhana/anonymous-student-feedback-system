package lk.sliit.feedback.service;

import lk.sliit.feedback.dto.AnalysisResult;
import lk.sliit.feedback.dto.CommentSentiment;
import lk.sliit.feedback.dto.QuestionStats;
import lk.sliit.feedback.model.Report;
import lk.sliit.feedback.model.ReportStatus;
import lk.sliit.feedback.model.question.QuestionType;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

class SamplePdfExporterTest {

    @Test
    void exportSamplePdfReport() throws Exception {
        PdfReportGenerator generator = new PdfReportGenerator();

        Report report = new Report();
        report.setId(1L);
        report.setModuleCode("EC1022");
        report.setModuleName("Electrical Systems");
        report.setLecturerName("Prof. Chulantha Kulasekere");
        report.setLecturerEmail("chulantha.k@sliit.lk");
        report.setSemester("2026 Semester 1");
        report.setTotalEnrolled(40);
        report.setTotalResponses(40);
        report.setResponseRate(100.0);
        report.setOverallScore(4.58);
        report.setStatus(ReportStatus.APPROVED);
        report.setDeanName("Prof. Jagath Peiris");
        report.setDeanComment("Approved. Commendable feedback on course delivery.");
        report.setApprovalDate(LocalDate.of(2026, 2, 2));

        AnalysisResult analysis = new AnalysisResult();
        analysis.setModuleCode(report.getModuleCode());
        analysis.setModuleName(report.getModuleName());
        analysis.setLecturerName(report.getLecturerName());
        analysis.setTotalResponses(40);
        analysis.setTotalEnrolled(40);
        analysis.setResponseRate(100.0);
        analysis.setOverallScore(4.58);

        // Attendance
        QuestionStats att = new QuestionStats(1L, "Attendance for the module", "GENERAL", QuestionType.MULTIPLE_CHOICE);
        att.setDistribution(new LinkedHashMap<>(Map.of("90%", 68.0, "70-89%", 30.0, "50-79%", 3.0, "20-49%", 0.0, "<20%", 0.0)));
        analysis.getAllQuestionStats().add(att);

        // Grade
        QuestionStats gr = new QuestionStats(2L, "EXPECTED GRADE", "GENERAL", QuestionType.MULTIPLE_CHOICE);
        gr.setDistribution(new LinkedHashMap<>(Map.of("A", 70.0, "B", 25.0, "C", 5.0, "D", 0.0, "F", 0.0)));
        analysis.getAllQuestionStats().add(gr);

        // Workload
        QuestionStats wl = new QuestionStats(3L, "WORKLOAD", "GENERAL", QuestionType.MULTIPLE_CHOICE);
        wl.setDistribution(new LinkedHashMap<>(Map.of("Too light", 5.0, "Appropriate", 70.0, "Too heavy", 25.0)));
        analysis.getAllQuestionStats().add(wl);

        // Explanations
        QuestionStats exp = new QuestionStats(4L, "Explanations given by the lecturer", "LECTURER_PART_A", QuestionType.RATING);
        exp.setDistribution(new LinkedHashMap<>(Map.of("1", 73.0, "2", 10.0, "3", 13.0, "4", 3.0, "5", 3.0)));
        analysis.getAllQuestionStats().add(exp);

        // Conduct
        QuestionStats cond = new QuestionStats(5L, "CONDUCT OF SESSIONS", "LECTURER_PART_A", QuestionType.RATING);
        cond.setDistribution(new LinkedHashMap<>(Map.of("1", 68.0, "2", 10.0, "3", 18.0, "4", 5.0, "5", 0.0)));
        analysis.getAllQuestionStats().add(cond);

        // Interested
        QuestionStats intr = new QuestionStats(6L, "MAKES STUDENTS INTERESTED AND MOTIVATED", "LECTURER_PART_A", QuestionType.RATING);
        intr.setDistribution(new LinkedHashMap<>(Map.of("1", 50.0, "2", 25.0, "3", 15.0, "4", 5.0, "5", 5.0)));
        analysis.getAllQuestionStats().add(intr);

        // Encourages
        QuestionStats enc = new QuestionStats(7L, "ENCOURAGES STUDENT PARTICIPATION AND GIVES EFFECTIVE FEEDBACK", "LECTURER_PART_A", QuestionType.RATING);
        enc.setDistribution(new LinkedHashMap<>(Map.of("1", 63.0, "2", 25.0, "3", 3.0, "4", 5.0, "5", 5.0)));
        analysis.getAllQuestionStats().add(enc);

        // Responds
        QuestionStats resp = new QuestionStats(8L, "RESPONDS TO STUDENTS' QUESTIONS CLEARLY AND THOROUGHLY", "LECTURER_PART_A", QuestionType.RATING);
        resp.setDistribution(new LinkedHashMap<>(Map.of("1", 78.0, "2", 23.0, "3", 0.0, "4", 0.0, "5", 0.0)));
        analysis.getAllQuestionStats().add(resp);

        // Allocates time
        QuestionStats time = new QuestionStats(9L, "ALLOCATES TIME FOR STUDENT CONSULTATION", "LECTURER_PART_A", QuestionType.RATING);
        time.setDistribution(new LinkedHashMap<>(Map.of("1", 78.0, "2", 8.0, "3", 8.0, "4", 8.0, "5", 0.0)));
        analysis.getAllQuestionStats().add(time);

        // Provides guidance
        QuestionStats guid = new QuestionStats(10L, "PROVIDES GUIDANCE ABOUT THE SUBJECT AND SHARES ADDITIONAL KNOWLEDGE", "LECTURER_PART_A", QuestionType.RATING);
        guid.setDistribution(new LinkedHashMap<>(Map.of("1", 68.0, "2", 20.0, "3", 8.0, "4", 3.0, "5", 3.0)));
        analysis.getAllQuestionStats().add(guid);

        // Class on time
        QuestionStats cls = new QuestionStats(11L, "COMES TO CLASS ON TIME", "LECTURER_PART_A", QuestionType.RATING);
        cls.setDistribution(new LinkedHashMap<>(Map.of("1", 83.0, "2", 15.0, "3", 3.0, "4", 0.0, "5", 0.0)));
        analysis.getAllQuestionStats().add(cls);

        // Yes/No
        QuestionStats y1 = new QuestionStats(12L, "outline of module", "LECTURER_PART_B", QuestionType.YES_NO);
        y1.setDistribution(new LinkedHashMap<>(Map.of("Yes", 95.0, "No", 5.0)));
        analysis.getAllQuestionStats().add(y1);

        QuestionStats y2 = new QuestionStats(13L, "relates to the previous", "LECTURER_PART_B", QuestionType.YES_NO);
        y2.setDistribution(new LinkedHashMap<>(Map.of("Yes", 98.0, "No", 2.0)));
        analysis.getAllQuestionStats().add(y2);

        QuestionStats y3 = new QuestionStats(14L, "Smooth delivery", "LECTURER_PART_B", QuestionType.YES_NO);
        y3.setDistribution(new LinkedHashMap<>(Map.of("Yes", 93.0, "No", 7.0)));
        analysis.getAllQuestionStats().add(y3);

        QuestionStats y4 = new QuestionStats(15L, "accent", "LECTURER_PART_B", QuestionType.YES_NO);
        y4.setDistribution(new LinkedHashMap<>(Map.of("Yes", 20.0, "No", 80.0)));
        analysis.getAllQuestionStats().add(y4);

        QuestionStats y5 = new QuestionStats(16L, "words used", "LECTURER_PART_B", QuestionType.YES_NO);
        y5.setDistribution(new LinkedHashMap<>(Map.of("Yes", 15.0, "No", 85.0)));
        analysis.getAllQuestionStats().add(y5);

        QuestionStats y6 = new QuestionStats(17L, "speed in speech", "LECTURER_PART_B", QuestionType.YES_NO);
        y6.setDistribution(new LinkedHashMap<>(Map.of("Yes", 25.0, "No", 75.0)));
        analysis.getAllQuestionStats().add(y6);

        QuestionStats y7 = new QuestionStats(18L, "important points", "LECTURER_PART_B", QuestionType.YES_NO);
        y7.setDistribution(new LinkedHashMap<>(Map.of("Yes", 25.0, "No", 75.0)));
        analysis.getAllQuestionStats().add(y7);

        // Module
        QuestionStats m1 = new QuestionStats(19L, "Course materials & assignments are well prepared", "MODULE_RATINGS", QuestionType.RATING);
        m1.setDistribution(new LinkedHashMap<>(Map.of("1", 83.0, "2", 10.0, "3", 3.0, "4", 3.0, "5", 3.0)));
        analysis.getAllQuestionStats().add(m1);

        QuestionStats m2 = new QuestionStats(20L, "Tutorial & lab activities are relevant to the lectures", "MODULE_RATINGS", QuestionType.RATING);
        m2.setDistribution(new LinkedHashMap<>(Map.of("1", 83.0, "2", 10.0, "3", 8.0, "4", 0.0, "5", 0.0)));
        analysis.getAllQuestionStats().add(m2);

        QuestionStats m3 = new QuestionStats(21L, "resources were available", "MODULE_RATINGS", QuestionType.RATING);
        m3.setDistribution(new LinkedHashMap<>(Map.of("1", 78.0, "2", 20.0, "3", 0.0, "4", 3.0, "5", 0.0)));
        analysis.getAllQuestionStats().add(m3);

        // Verbatim Comments from PDF 1
        String[] lecComments = {
                "Content delivery is clear and precise", "He is a good lecturer", "He is a good lecturer",
                "Lecturer lectures in understandable way", "Lecture’s lectures are understandable", "Lectures always understandable",
                "Good", "Good", "Good",
                "It was a great experience learning under Prof. Chulantha, he made the learning experience seamless and enjoyable.",
                "No comments", "No comment",
                "Gives useful extra infomation that will help us when we go to the industry apart from the lecture materials",
                "No", "wants tutorials", "You made me to like this module", "Professor’s lecturing method always great.",
                "Very good", "Good", "Good", "No", "No", "Good", "Good", "Good", "Good",
                "Sometimes it's hard to understand because of the speed of teaching when it comes to important points",
                "👀", "Not wanted to rush the syllabus which makes it easy to grasp info",
                "He doesn’t care about student’s stress", "Good man",
                "The lecturer who shares about his experience with his past stories", "Satisfactory", "Explain well"
        };
        for (String c : lecComments) {
            analysis.getLecturerComments().add(new CommentSentiment(c, "POSITIVE", List.of()));
        }

        String[] modComments = {
                "Reduce theoretical content and include more time for practical", "Very helpfull", "This is good module",
                "Useful module", "Useful module", "I got motivated from this module", "Good", "Good", "Good",
                "It was a wonderful experience", "No comments", "No comment", "Easy to understand with real life examples",
                "Ok", "no issue", "Dc analysis is better. But in ac thing the theory is bit hard to understood",
                "Electrical systems is the basic module for electrical and electronics department", "Interesting",
                "Good", "Good", "Good", "No", "Good", "good", "Good", "Good",
                "Wait is heavy considering it's a three credit module, so we don't have time to work on 4 credit module like engineering design and communication and algebra",
                "😬", "Should be an interesting module but the short time makes it hard", "No",
                "The module is so interesting to study well to improve my language with new aspects", "Satisfactory", "Interesting module"
        };
        for (String c : modComments) {
            analysis.getModuleComments().add(new CommentSentiment(c, "POSITIVE", List.of()));
        }

        analysis.setTopStrengths(List.of(
                "Course materials & assignments are well prepared (Avg: 4.83/5.0)",
                "Tutorial & lab activities are relevant to the lectures (Avg: 4.83/5.0)",
                "Comes to class on time (Avg: 4.83/5.0)"
        ));
        analysis.setAreasForImprovement(List.of(
                "Makes students interested and motivated (Avg: 4.25/5.0)",
                "Encourages student participation and gives effective feedback (Avg: 4.5/5.0)",
                "Conduct of sessions in an organized and well planned manner (Avg: 4.5/5.0)"
        ));

        File docsDir = new File("docs");
        if (!docsDir.exists()) docsDir.mkdirs();
        File pdfOut = new File(docsDir, "Sample_Evaluation_Report_EC1022.pdf");
        try (FileOutputStream fos = new FileOutputStream(pdfOut)) {
            generator.generateReport(report, analysis, fos);
        }
        System.out.println("Exported PDF to: " + pdfOut.getAbsolutePath());
    }
}
