package lk.sliit.feedback.model.question;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/**
 * Free-text Question for qualitative student comments (FR13).
 */
@Entity
@DiscriminatorValue("FREE_TEXT")
public class TextQuestion extends Question {

    public TextQuestion() {
        super();
    }

    public TextQuestion(String questionText, String section, int orderNum, boolean mandatory) {
        super(questionText, section, orderNum, mandatory);
    }

    @Override
    public QuestionType getType() {
        return QuestionType.FREE_TEXT;
    }

    @Override
    public boolean isValidAnswer(String answer) {
        if (answer == null || answer.trim().isEmpty()) {
            return !isMandatory();
        }
        return true;
    }

    @Override
    public double calculateNumericScore(String answer) {
        return 0.0;
    }
}
