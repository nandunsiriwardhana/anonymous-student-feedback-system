package lk.sliit.feedback.service;

import lk.sliit.feedback.dto.AnalysisResult;
import lk.sliit.feedback.dto.QuestionStats;
import lk.sliit.feedback.model.Answer;
import lk.sliit.feedback.model.FeedbackResponse;
import lk.sliit.feedback.model.FeedbackSession;
import lk.sliit.feedback.model.LecturerInCharge;
import lk.sliit.feedback.model.Module;
import lk.sliit.feedback.model.question.Question;
import lk.sliit.feedback.model.question.QuestionType;
import lk.sliit.feedback.model.question.RatingQuestion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests verifying descriptive statistics, mean, median, mode,
 * standard deviation, and section aggregations (FR11, FR12).
 */
class StandardAnalysisStrategyTest {

    private StandardAnalysisStrategy analysisStrategy;
    private SentimentAnalysisService sentimentService;
    private FeedbackSession testSession;

    @BeforeEach
    void setUp() {
        sentimentService = new SentimentAnalysisService();
        analysisStrategy = new StandardAnalysisStrategy(sentimentService);

        Module module = new Module("EC1022", "Electrical Systems", 3, "EEE");
        LecturerInCharge lic = new LecturerInCharge("lic1", "pass", "Prof. Test", "lic@sliit.lk", "EEE");
        testSession = new FeedbackSession(module, lic, "2026 Sem 1", LocalDate.now(), LocalDate.now().plusMonths(1), 50);
        testSession.setId(1L);
    }

    @Test
    void testStatisticalCalculationsOnRatingQuestions() {
        RatingQuestion q = new RatingQuestion("Explanations given by lecturer", "LECTURER_PART_A", 1, true,
                List.of("1) Best", "2) Good", "3) Fair", "4) Poor", "5) Bad"));
        q.setId(10L);

        List<FeedbackResponse> responses = new ArrayList<>();
        // In SLIIT form, 1 is best (converted to numeric score 5), 2 is good (score 4), etc.
        // Let's create responses: ten "1"s (score 5), five "2"s (score 4)
        for (int i = 0; i < 10; i++) {
            FeedbackResponse r = new FeedbackResponse(1L);
            r.addAnswer(new Answer(10L, q.getQuestionText(), QuestionType.RATING, "LECTURER_PART_A", "1"));
            responses.add(r);
        }
        for (int i = 0; i < 5; i++) {
            FeedbackResponse r = new FeedbackResponse(1L);
            r.addAnswer(new Answer(10L, q.getQuestionText(), QuestionType.RATING, "LECTURER_PART_A", "2"));
            responses.add(r);
        }

        AnalysisResult result = analysisStrategy.analyze(testSession, List.of(q), responses);

        assertEquals(15, result.getTotalResponses());
        assertEquals(30.0, result.getResponseRate()); // 15 / 50 * 100% = 30.0%

        QuestionStats stats = result.getAllQuestionStats().get(0);
        assertEquals(15, stats.getTotalResponses());
        // Mean score: (10*5 + 5*4) / 15 = 70 / 15 = 4.67
        assertEquals(4.67, stats.getMean());
        assertEquals(5.0, stats.getMode());
        assertEquals(5.0, stats.getMedian());
        assertTrue(stats.getStandardDeviation() > 0.0);

        // Check distribution
        assertNotNull(stats.getDistribution());
        assertEquals(66.7, stats.getDistribution().get("1"));
        assertEquals(33.3, stats.getDistribution().get("2"));
    }

    @Test
    void testEmptyResponsesHandledGracefully() {
        AnalysisResult result = analysisStrategy.analyze(testSession, List.of(), List.of());
        assertEquals(0, result.getTotalResponses());
        assertEquals(0.0, result.getResponseRate());
        assertEquals(0.0, result.getOverallScore());
    }
}
