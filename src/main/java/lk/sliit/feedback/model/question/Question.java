package lk.sliit.feedback.model.question;

import jakarta.persistence.*;

/**
 * Abstract Question class demonstrating OOP Abstraction and Inheritance (Section 7.1 #2).
 * Base class for all question types in the feedback form.
 */
@Entity
@Table(name = "questions")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "question_discriminator", discriminatorType = DiscriminatorType.STRING)
public abstract class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 1000)
    private String questionText;

    @Column(nullable = false)
    private String section; // "GENERAL", "LECTURER_PART_A", "LECTURER_PART_B", "LECTURER_COMMENTS", "MODULE_RATINGS", "MODULE_COMMENTS"

    private int orderNum;

    private boolean mandatory = true;

    private boolean active = true;

    public Question() {
    }

    public Question(String questionText, String section, int orderNum, boolean mandatory) {
        this.questionText = questionText;
        this.section = section;
        this.orderNum = orderNum;
        this.mandatory = mandatory;
        this.active = true;
    }

    /**
     * Polymorphic method to get the specific question type.
     */
    public abstract QuestionType getType();

    /**
     * Polymorphic method to validate whether the student's answer is syntactically/semantically valid.
     */
    public abstract boolean isValidAnswer(String answer);

    /**
     * Polymorphic calculation of numeric score contribution (1.0 to 5.0) where applicable.
     */
    public abstract double calculateNumericScore(String answer);

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public int getOrderNum() {
        return orderNum;
    }

    public void setOrderNum(int orderNum) {
        this.orderNum = orderNum;
    }

    public boolean isMandatory() {
        return mandatory;
    }

    public void setMandatory(boolean mandatory) {
        this.mandatory = mandatory;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
