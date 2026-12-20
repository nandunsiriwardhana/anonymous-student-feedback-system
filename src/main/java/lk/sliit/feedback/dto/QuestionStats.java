package lk.sliit.feedback.dto;

import lk.sliit.feedback.model.question.QuestionType;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Statistical analysis results for an individual question (FR11).
 * Computes: count, mean, median, mode, standard deviation, and percentage distribution.
 */
public class QuestionStats {

    private Long questionId;
    private String questionText;
    private String section;
    private QuestionType questionType;
    private int totalResponses;
    private double mean;
    private double median;
    private double mode;
    private double standardDeviation;
    // Maps option (e.g. "1", "2", "3", "4", "5" or "Yes", "No") to percentage (0.0 - 100.0)
    private Map<String, Double> distribution = new LinkedHashMap<>();
    private Map<String, Integer> rawCounts = new LinkedHashMap<>();

    public QuestionStats() {
    }

    public QuestionStats(Long questionId, String questionText, String section, QuestionType questionType) {
        this.questionId = questionId;
        this.questionText = questionText;
        this.section = section;
        this.questionType = questionType;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public QuestionType getQuestionType() {
        return questionType;
    }

    public void setQuestionType(QuestionType questionType) {
        this.questionType = questionType;
    }

    public int getTotalResponses() {
        return totalResponses;
    }

    public void setTotalResponses(int totalResponses) {
        this.totalResponses = totalResponses;
    }

    public double getMean() {
        return mean;
    }

    public void setMean(double mean) {
        this.mean = mean;
    }

    public double getMedian() {
        return median;
    }

    public void setMedian(double median) {
        this.median = median;
    }

    public double getMode() {
        return mode;
    }

    public void setMode(double mode) {
        this.mode = mode;
    }

    public double getStandardDeviation() {
        return standardDeviation;
    }

    public void setStandardDeviation(double standardDeviation) {
        this.standardDeviation = standardDeviation;
    }

    public Map<String, Double> getDistribution() {
        return distribution;
    }

    public void setDistribution(Map<String, Double> distribution) {
        this.distribution = distribution;
    }

    public Map<String, Integer> getRawCounts() {
        return rawCounts;
    }

    public void setRawCounts(Map<String, Integer> rawCounts) {
        this.rawCounts = rawCounts;
    }
}
