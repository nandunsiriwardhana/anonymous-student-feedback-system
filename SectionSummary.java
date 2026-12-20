package lk.sliit.feedback.dto;

import java.util.ArrayList;
import java.util.List;

/**
 * Summary statistics aggregated at the section level (FR12).
 */
public class SectionSummary {

    private String sectionKey;
    private String sectionTitle;
    private double averageScore;
    private List<QuestionStats> questions = new ArrayList<>();

    public SectionSummary() {
    }

    public SectionSummary(String sectionKey, String sectionTitle, double averageScore) {
        this.sectionKey = sectionKey;
        this.sectionTitle = sectionTitle;
        this.averageScore = averageScore;
    }

    public String getSectionKey() {
        return sectionKey;
    }

    public void setSectionKey(String sectionKey) {
        this.sectionKey = sectionKey;
    }

    public String getSectionTitle() {
        return sectionTitle;
    }

    public void setSectionTitle(String sectionTitle) {
        this.sectionTitle = sectionTitle;
    }

    public double getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(double averageScore) {
        this.averageScore = averageScore;
    }

    public List<QuestionStats> getQuestions() {
        return questions;
    }

    public void setQuestions(List<QuestionStats> questions) {
        this.questions = questions;
    }
}
