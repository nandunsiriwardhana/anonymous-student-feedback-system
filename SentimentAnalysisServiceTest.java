package lk.sliit.feedback.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Keyword-based Sentiment Analysis Service (FR13).
 */
class SentimentAnalysisServiceTest {

    private SentimentAnalysisService sentimentService;

    @BeforeEach
    void setUp() {
        sentimentService = new SentimentAnalysisService();
    }

    @Test
    void testPositiveSentimentDetection() {
        String positiveComment = "Content delivery is clear and precise, very helpful and enjoyable experience.";
        String sentiment = sentimentService.analyzeSentiment(positiveComment);
        assertEquals("POSITIVE", sentiment);

        List<String> keywords = sentimentService.extractMatchedKeywords(positiveComment);
        assertTrue(keywords.contains("clear"));
        assertTrue(keywords.contains("helpful"));
    }

    @Test
    void testNegativeSentimentDetection() {
        String negativeComment = "Difficult to understand, bad pace and too heavy stress on students.";
        String sentiment = sentimentService.analyzeSentiment(negativeComment);
        assertEquals("NEGATIVE", sentiment);
    }

    @Test
    void testNeutralSentimentDetection() {
        String neutralComment = "No comments";
        String sentiment = sentimentService.analyzeSentiment(neutralComment);
        assertEquals("NEUTRAL", sentiment);
    }

    @Test
    void testKeywordFrequencyExtraction() {
        List<String> comments = List.of(
                "Good lecture, very useful module",
                "Useful module with good practicals",
                "The lecturer is good"
        );
        Map<String, Integer> freqs = sentimentService.extractKeywords(comments);
        assertTrue(freqs.containsKey("good"));
        assertTrue(freqs.get("good") >= 2);
    }
}
