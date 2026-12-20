package lk.sliit.feedback.dto;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Comprehensive Analysis Result DTO containing all computed metrics, distributions,
 * section scores, strengths/weaknesses, and text comment summaries.
 */
public class AnalysisResult {

    private Long sessionId;
    private String moduleCode;
    private String moduleName;
    private String lecturerName;
    private String lecturerEmail;
    private String semester;

    private int totalEnrolled;
    private int totalResponses;
    private double responseRate; // Percentage (e.g. 80.0%)
    private double overallScore; // Out of 5.0 or percentage

    private List<SectionSummary> sectionSummaries = new ArrayList<>();
    private List<QuestionStats> allQuestionStats = new ArrayList<>();

    private List<String> topStrengths = new ArrayList<>();
    private List<String> areasForImprovement = new ArrayList<>();

    private List<CommentSentiment> lecturerComments = new ArrayList<>();
    private List<CommentSentiment> moduleComments = new ArrayList<>();
    private Map<String, Integer> keywordFrequencies = new LinkedHashMap<>();

    public AnalysisResult() {
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public void setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
    }

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    public String getLecturerName() {
        return lecturerName;
    }

    public void setLecturerName(String lecturerName) {
        this.lecturerName = lecturerName;
    }

    public String getLecturerEmail() {
        return lecturerEmail;
    }

    public void setLecturerEmail(String lecturerEmail) {
        this.lecturerEmail = lecturerEmail;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public int getTotalEnrolled() {
        return totalEnrolled;
    }

    public void setTotalEnrolled(int totalEnrolled) {
        this.totalEnrolled = totalEnrolled;
    }

    public int getTotalResponses() {
        return totalResponses;
    }

    public void setTotalResponses(int totalResponses) {
        this.totalResponses = totalResponses;
    }

    public double getResponseRate() {
        return responseRate;
    }

    public void setResponseRate(double responseRate) {
        this.responseRate = responseRate;
    }

    public double getOverallScore() {
        return overallScore;
    }

    public void setOverallScore(double overallScore) {
        this.overallScore = overallScore;
    }

    public List<SectionSummary> getSectionSummaries() {
        return sectionSummaries;
    }

    public void setSectionSummaries(List<SectionSummary> sectionSummaries) {
        this.sectionSummaries = sectionSummaries;
    }

    public List<QuestionStats> getAllQuestionStats() {
        return allQuestionStats;
    }

    public void setAllQuestionStats(List<QuestionStats> allQuestionStats) {
        this.allQuestionStats = allQuestionStats;
    }

    public List<String> getTopStrengths() {
        return topStrengths;
    }

    public void setTopStrengths(List<String> topStrengths) {
        this.topStrengths = topStrengths;
    }

    public List<String> getAreasForImprovement() {
        return areasForImprovement;
    }

    public void setAreasForImprovement(List<String> areasForImprovement) {
        this.areasForImprovement = areasForImprovement;
    }

    public List<CommentSentiment> getLecturerComments() {
        return lecturerComments;
    }

    public void setLecturerComments(List<CommentSentiment> lecturerComments) {
        this.lecturerComments = lecturerComments;
    }

    public List<CommentSentiment> getModuleComments() {
        return moduleComments;
    }

    public void setModuleComments(List<CommentSentiment> moduleComments) {
        this.moduleComments = moduleComments;
    }

    public Map<String, Integer> getKeywordFrequencies() {
        return keywordFrequencies;
    }

    public void setKeywordFrequencies(Map<String, Integer> keywordFrequencies) {
        this.keywordFrequencies = keywordFrequencies;
    }
}
