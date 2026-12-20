package lk.sliit.feedback.service;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Keyword-based sentiment analysis service for student free-text comments (FR13).
 * Classifies comments into POSITIVE, NEGATIVE, or NEUTRAL using a domain-specific lexicon.
 */
@Service
public class SentimentAnalysisService {

    private static final Set<String> POSITIVE_WORDS = Set.of(
            "good", "great", "excellent", "clear", "enjoyable", "seamless", "helpful", "helpfull",
            "useful", "motivated", "best", "wonderful", "precise", "satisfactory", "well", "like",
            "interesting", "easy", "perfect", "appreciate", "understandable", "experience"
    );

    private static final Set<String> NEGATIVE_WORDS = Set.of(
            "poor", "difficult", "hard", "stress", "rush", "heavy", "bad", "slow",
            "boring", "confusing", "worst", "hate", "unfair", "lacking", "issue"
    );

    private static final Set<String> STOP_WORDS = Set.of(
            "the", "and", "is", "a", "an", "in", "to", "of", "for", "it", "was", "with",
            "this", "that", "on", "at", "by", "from", "be", "are", "as", "he", "she", "we", "my", "me"
    );

    /**
     * Evaluates sentiment of a single comment string.
     */
    public String analyzeSentiment(String comment) {
        if (comment == null || comment.trim().isEmpty() || comment.trim().equalsIgnoreCase("no")
                || comment.trim().equalsIgnoreCase("no comment") || comment.trim().equalsIgnoreCase("no comments")) {
            return "NEUTRAL";
        }

        String[] tokens = comment.toLowerCase().replaceAll("[^a-zA-Z0-9 ]", "").split("\\s+");
        int positiveScore = 0;
        int negativeScore = 0;

        for (String token : tokens) {
            if (POSITIVE_WORDS.contains(token)) {
                positiveScore++;
            }
            if (NEGATIVE_WORDS.contains(token)) {
                negativeScore++;
            }
        }

        if (positiveScore > negativeScore) {
            return "POSITIVE";
        } else if (negativeScore > positiveScore) {
            return "NEGATIVE";
        } else {
            return "NEUTRAL";
        }
    }

    /**
     * Extracts keyword frequencies from a list of comments, omitting common stop words.
     */
    public Map<String, Integer> extractKeywords(List<String> comments) {
        Map<String, Integer> freqMap = new LinkedHashMap<>();
        for (String comment : comments) {
            if (comment == null) continue;
            String[] tokens = comment.toLowerCase().replaceAll("[^a-zA-Z0-9 ]", "").split("\\s+");
            for (String token : tokens) {
                token = token.trim();
                if (token.length() > 2 && !STOP_WORDS.contains(token)) {
                    freqMap.put(token, freqMap.getOrDefault(token, 0) + 1);
                }
            }
        }
        // Sort descending by frequency using Java Streams (Section 7.1 #5)
        return freqMap.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(20)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }

    public List<String> extractMatchedKeywords(String comment) {
        if (comment == null) return Collections.emptyList();
        List<String> matched = new ArrayList<>();
        String[] tokens = comment.toLowerCase().replaceAll("[^a-zA-Z0-9 ]", "").split("\\s+");
        for (String token : tokens) {
            if (POSITIVE_WORDS.contains(token) || NEGATIVE_WORDS.contains(token)) {
                matched.add(token);
            }
        }
        return matched;
    }
}
