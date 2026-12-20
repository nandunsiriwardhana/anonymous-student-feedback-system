package lk.sliit.feedback.service;

import lk.sliit.feedback.dto.AnalysisResult;
import lk.sliit.feedback.dto.CommentSentiment;
import lk.sliit.feedback.dto.QuestionStats;
import lk.sliit.feedback.dto.SectionSummary;
import lk.sliit.feedback.model.Answer;
import lk.sliit.feedback.model.FeedbackResponse;
import lk.sliit.feedback.model.FeedbackSession;
import lk.sliit.feedback.model.question.Question;
import lk.sliit.feedback.model.question.QuestionType;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Standard implementation of AnalysisStrategy demonstrating Java Generics,
 * Collections, and Java Streams (Section 7.1 #5, FR11, FR12).
 *
 * Computes:
 * - Count, Mean, Median, Mode, Standard Deviation
 * - Rating distributions as percentages
 * - Section-level scores and overall score
 * - Response rate
 * - Top 3 strengths and Top 3 areas for improvement
 */
@Component
public class StandardAnalysisStrategy implements AnalysisStrategy {

    private final SentimentAnalysisService sentimentAnalysisService;

    public StandardAnalysisStrategy(SentimentAnalysisService sentimentAnalysisService) {
        this.sentimentAnalysisService = sentimentAnalysisService;
    }

    @Override
    public AnalysisResult analyze(FeedbackSession session, List<Question> questions, List<FeedbackResponse> responses) {
        AnalysisResult result = new AnalysisResult();

        result.setSessionId(session.getId());
        result.setModuleCode(session.getModule().getCode());
        result.setModuleName(session.getModule().getName());
        result.setLecturerName(session.getLecturer().getFullName());
        result.setLecturerEmail(session.getLecturer().getEmail());
        result.setSemester(session.getSemester());

        int totalResponses = responses.size();
        int totalEnrolled = session.getEnrolledStudents();
        result.setTotalResponses(totalResponses);
        result.setTotalEnrolled(totalEnrolled);

        double responseRate = (totalEnrolled > 0) ? ((double) totalResponses / totalEnrolled) * 100.0 : 0.0;
        result.setResponseRate(round(responseRate, 1));

        if (totalResponses == 0) {
            return result;
        }

        // Flatten all answers from all anonymous responses
        List<Answer> allAnswers = responses.stream()
                .flatMap(r -> r.getAnswers().stream())
                .collect(Collectors.toList());

        // Group answers by question ID
        Map<Long, List<Answer>> answersByQuestionId = allAnswers.stream()
                .collect(Collectors.groupingBy(Answer::getQuestionId));

        List<QuestionStats> statsList = new ArrayList<>();
        List<String> lecturerRawComments = new ArrayList<>();
        List<String> moduleRawComments = new ArrayList<>();

        for (Question q : questions) {
            List<Answer> qAnswers = answersByQuestionId.getOrDefault(q.getId(), Collections.emptyList());

            if (q.getType() == QuestionType.FREE_TEXT) {
                // Collect free-text comments
                for (Answer a : qAnswers) {
                    if (a.getResponseValue() != null && !a.getResponseValue().trim().isEmpty()) {
                        String commentText = a.getResponseValue().trim();
                        if (q.getSection().contains("LECTURER")) {
                            lecturerRawComments.add(commentText);
                        } else {
                            moduleRawComments.add(commentText);
                        }
                    }
                }
                continue;
            }

            // Calculate statistics for quantitative / multiple-choice / yes-no questions
            QuestionStats stats = calculateQuestionStats(q, qAnswers, totalResponses);
            statsList.add(stats);
        }

        result.setAllQuestionStats(statsList);

        // Group by Section and compute section-level summaries
        Map<String, List<QuestionStats>> sectionGrouped = statsList.stream()
                .collect(Collectors.groupingBy(QuestionStats::getSection));

        List<SectionSummary> sectionSummaries = new ArrayList<>();
        double totalNumericScoreSum = 0.0;
        int numericQuestionCount = 0;

        for (Map.Entry<String, List<QuestionStats>> entry : sectionGrouped.entrySet()) {
            String secKey = entry.getKey();
            List<QuestionStats> qInSec = entry.getValue();

            // Calculate section average score (only considering questions with a mean > 0)
            List<QuestionStats> scoredQuestions = qInSec.stream()
                    .filter(s -> s.getMean() > 0.0)
                    .collect(Collectors.toList());

            double secAvg = scoredQuestions.isEmpty() ? 0.0 :
                    scoredQuestions.stream().mapToDouble(QuestionStats::getMean).average().orElse(0.0);

            for (QuestionStats s : scoredQuestions) {
                totalNumericScoreSum += s.getMean();
                numericQuestionCount++;
            }

            SectionSummary summary = new SectionSummary(secKey, formatSectionTitle(secKey), round(secAvg, 2));
            summary.setQuestions(qInSec);
            sectionSummaries.add(summary);
        }

        result.setSectionSummaries(sectionSummaries);

        // Overall score (average across all rated questions, scaled out of 5.0)
        double overallScore = (numericQuestionCount > 0) ? (totalNumericScoreSum / numericQuestionCount) : 0.0;
        result.setOverallScore(round(overallScore, 2));

        // Identify Top 3 Strengths and Top 3 Areas for Improvement (FR14)
        List<QuestionStats> ratingStats = statsList.stream()
                .filter(s -> s.getQuestionType() == QuestionType.RATING && s.getMean() > 0)
                .sorted(Comparator.comparingDouble(QuestionStats::getMean).reversed())
                .collect(Collectors.toList());

        if (!ratingStats.isEmpty()) {
            List<String> strengths = ratingStats.stream()
                    .limit(3)
                    .map(s -> s.getQuestionText() + " (Avg: " + s.getMean() + "/5.0)")
                    .collect(Collectors.toList());
            result.setTopStrengths(strengths);

            List<QuestionStats> worstStats = new ArrayList<>(ratingStats);
            Collections.reverse(worstStats);
            List<String> improvementList = worstStats.stream()
                    .limit(3)
                    .map(s -> s.getQuestionText() + " (Avg: " + s.getMean() + "/5.0)")
                    .collect(Collectors.toList());
            result.setAreasForImprovement(improvementList);
        }

        // Process Free-text Sentiment & Keywords (FR13)
        List<CommentSentiment> lecturerComments = lecturerRawComments.stream()
                .map(c -> new CommentSentiment(c, sentimentAnalysisService.analyzeSentiment(c),
                        sentimentAnalysisService.extractMatchedKeywords(c)))
                .collect(Collectors.toList());
        result.setLecturerComments(lecturerComments);

        List<CommentSentiment> moduleComments = moduleRawComments.stream()
                .map(c -> new CommentSentiment(c, sentimentAnalysisService.analyzeSentiment(c),
                        sentimentAnalysisService.extractMatchedKeywords(c)))
                .collect(Collectors.toList());
        result.setModuleComments(moduleComments);

        List<String> combinedComments = new ArrayList<>(lecturerRawComments);
        combinedComments.addAll(moduleRawComments);
        result.setKeywordFrequencies(sentimentAnalysisService.extractKeywords(combinedComments));

        return result;
    }

    private QuestionStats calculateQuestionStats(Question q, List<Answer> answers, int totalResponses) {
        QuestionStats stats = new QuestionStats(q.getId(), q.getQuestionText(), q.getSection(), q.getType());
        stats.setTotalResponses(answers.size());

        Map<String, Integer> counts = new LinkedHashMap<>();
        List<Double> numericValues = new ArrayList<>();

        for (Answer a : answers) {
            String val = (a.getResponseValue() != null) ? a.getResponseValue().trim() : "";
            if (!val.isEmpty()) {
                counts.put(val, counts.getOrDefault(val, 0) + 1);

                if (q.getType() == QuestionType.RATING) {
                    try {
                        int num = Integer.parseInt(val);
                        // SLIIT rating scale: 1 is top/best, 5 is lowest
                        // For statistical mean where 5 is high: (6 - num) or direct rating value
                        numericValues.add((double) (6 - num));
                    } catch (NumberFormatException ignored) {
                    }
                } else if (q.getType() == QuestionType.YES_NO) {
                    if (val.equalsIgnoreCase("yes")) {
                        numericValues.add(5.0);
                    } else if (val.equalsIgnoreCase("no")) {
                        numericValues.add(1.0);
                    }
                }
            }
        }

        stats.setRawCounts(counts);

        // Calculate percentage distribution
        Map<String, Double> dist = new LinkedHashMap<>();
        int denom = answers.isEmpty() ? 1 : answers.size();
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            double pct = ((double) entry.getValue() / denom) * 100.0;
            dist.put(entry.getKey(), round(pct, 1));
        }
        stats.setDistribution(dist);

        // Compute Mean, Median, Mode, Standard Deviation using streams & math formulas
        if (!numericValues.isEmpty()) {
            double mean = numericValues.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
            stats.setMean(round(mean, 2));

            // Median
            List<Double> sorted = new ArrayList<>(numericValues);
            Collections.sort(sorted);
            double median;
            int n = sorted.size();
            if (n % 2 == 0) {
                median = (sorted.get(n / 2 - 1) + sorted.get(n / 2)) / 2.0;
            } else {
                median = sorted.get(n / 2);
            }
            stats.setMedian(round(median, 2));

            // Mode
            Map<Double, Long> valCounts = numericValues.stream()
                    .collect(Collectors.groupingBy(v -> v, Collectors.counting()));
            double mode = valCounts.entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse(mean);
            stats.setMode(round(mode, 2));

            // Standard Deviation
            double variance = numericValues.stream()
                    .mapToDouble(v -> Math.pow(v - mean, 2))
                    .average()
                    .orElse(0.0);
            stats.setStandardDeviation(round(Math.sqrt(variance), 2));
        }

        return stats;
    }

    private String formatSectionTitle(String sectionKey) {
        switch (sectionKey) {
            case "GENERAL":
                return "General Student Demographics & Workload";
            case "LECTURER_PART_A":
                return "Lecturer Evaluation - Part A (Rating Scale)";
            case "LECTURER_PART_B":
                return "Lecturer Evaluation - Part B (Yes/No)";
            case "MODULE_RATINGS":
                return "Course Materials, Resources & Labs";
            default:
                return sectionKey.replace("_", " ");
        }
    }

    private double round(double value, int places) {
        if (Double.isNaN(value) || Double.isInfinite(value)) return 0.0;
        long factor = (long) Math.pow(10, places);
        value = value * factor;
        long tmp = Math.round(value);
        return (double) tmp / factor;
    }
}
