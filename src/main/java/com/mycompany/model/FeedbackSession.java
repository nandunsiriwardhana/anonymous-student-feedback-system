
package com.mycompany.model;

import java.time.LocalDate;

public class FeedbackSession {

    private String sessionId;
    private String moduleId;
    private String semesterId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String sessionStatus;
    private int minimumResponses;

    public FeedbackSession(String sessionId, String moduleId,
            String semesterId, LocalDate startDate, LocalDate endDate,
            String sessionStatus, int minimumResponses) {

        this.sessionId = sessionId;
        this.moduleId = moduleId;
        this.semesterId = semesterId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.sessionStatus = sessionStatus;
        this.minimumResponses = minimumResponses;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getModuleId() {
        return moduleId;
    }

    public String getSemesterId() {
        return semesterId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getSessionStatus() {
        return sessionStatus;
    }

    public int getMinimumResponses() {
        return minimumResponses;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public void setModuleId(String moduleId) {
        this.moduleId = moduleId;
    }

    public void setSemesterId(String semesterId) {
        this.semesterId = semesterId;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setSessionStatus(String sessionStatus) {
        this.sessionStatus = sessionStatus;
    }

    public void setMinimumResponses(int minimumResponses) {
        this.minimumResponses = minimumResponses;
    }
}
