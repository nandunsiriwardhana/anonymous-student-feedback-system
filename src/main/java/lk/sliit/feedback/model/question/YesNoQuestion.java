package lk.sliit.feedback.model.question;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/**
 * Yes / No Question (Part B of Lecturer Evaluation in SLIIT form).
 */
@Entity
@DiscriminatorValue("YES_NO")
public class YesNoQuestion extends Question {

    public YesNoQuestion() {
        super();
    }

    public YesNoQuestion(String questionText, String section, int orderNum, boolean mandatory) {
        super(questionText, section, orderNum, mandatory);
    }

    @Override
    public QuestionType getType() {
        return QuestionType.YES_NO;
    }

    @Override
    public boolean isValidAnswer(String answer) {
        if (answer == null || answer.trim().isEmpty()) {
            return !isMandatory();
        }
        String clean = answer.trim().toLowerCase();
        return clean.equals("yes") || clean.equals("no");
    }

    @Override
    public double calculateNumericScore(String answer) {
        if (answer == null) return 0.0;
        return answer.trim().equalsIgnoreCase("yes") ? 5.0 : 1.0;
    }
}
