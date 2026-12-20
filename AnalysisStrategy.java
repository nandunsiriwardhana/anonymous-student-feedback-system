package lk.sliit.feedback.service;

import lk.sliit.feedback.dto.AnalysisResult;
import lk.sliit.feedback.model.FeedbackResponse;
import lk.sliit.feedback.model.FeedbackSession;
import lk.sliit.feedback.model.question.Question;

import java.util.List;

/**
 * Strategy Pattern Interface for Feedback Analysis (Section 7.1 #3 & #4).
 * Allows interchangeable analysis algorithms (e.g. standard descriptive statistics, weighted grading, etc.).
 */
public interface AnalysisStrategy {

    /**
     * Executes statistical analysis on the collected anonymous responses for a session.
     *
     * @param session   The feedback session
     * @param questions Active questions for the session
     * @param responses Anonymous responses collected
     * @return Complete calculated AnalysisResult
     */
    AnalysisResult analyze(FeedbackSession session, List<Question> questions, List<FeedbackResponse> responses);
}
