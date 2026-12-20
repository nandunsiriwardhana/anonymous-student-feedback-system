package lk.sliit.feedback.service;

import lk.sliit.feedback.model.Report;

/**
 * Notification Service Interface (Section 7.1 #4).
 * Hides email sending behind an abstraction, enabling unit testing and sandbox mocking (Section 15 FAQ).
 */
public interface NotificationService {

    /**
     * Dispatches the approved PDF report to the Lecturer in Charge (FR20).
     *
     * @param report Approved Report entity
     */
    void sendApprovedReportEmail(Report report);
}
