package lk.sliit.feedback.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Anonymous Student Feedback Response Entity.
 * 
 * Strict Anonymity Compliance (FR6, Section 6, Section 8):
 * - NO user ID / student number
 * - NO access code reference or foreign key
 * - NO IP address, user agent, or session tracking
 * - NO high-precision timestamp (stores submission date only)
 */
@Entity
@Table(name = "feedback_responses")
public class FeedbackResponse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long sessionId;

    // Only store date (no hours/minutes/seconds) to prevent timing correlation attacks
    private LocalDate submissionDate;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "response_id")
    private List<Answer> answers = new ArrayList<>();

    public FeedbackResponse() {
        this.submissionDate = LocalDate.now();
    }

    public FeedbackResponse(Long sessionId) {
        this.sessionId = sessionId;
        this.submissionDate = LocalDate.now();
    }

    public void addAnswer(Answer answer) {
        this.answers.add(answer);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public LocalDate getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(LocalDate submissionDate) {
        this.submissionDate = submissionDate;
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<Answer> answers) {
        this.answers = answers;
    }
}
