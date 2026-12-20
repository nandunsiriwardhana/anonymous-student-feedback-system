package lk.sliit.feedback.model;

import jakarta.persistence.*;
import lk.sliit.feedback.model.question.QuestionType;

/**
 * Individual Answer submitted as part of a feedback response.
 */
@Entity
@Table(name = "feedback_answers")
public class Answer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long questionId;

    @Column(nullable = false, length = 1000)
    private String questionText;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuestionType questionType;

    @Column(nullable = false)
    private String section;

    @Column(length = 2000)
    private String responseValue; // e.g. "1", "90%", "Yes", or free-text comment

    public Answer() {
    }

    public Answer(Long questionId, String questionText, QuestionType questionType, String section, String responseValue) {
        this.questionId = questionId;
        this.questionText = questionText;
        this.questionType = questionType;
        this.section = section;
        this.responseValue = responseValue;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public QuestionType getQuestionType() {
        return questionType;
    }

    public void setQuestionType(QuestionType questionType) {
        this.questionType = questionType;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public String getResponseValue() {
        return responseValue;
    }

    public void setResponseValue(String responseValue) {
        this.responseValue = responseValue;
    }
}
