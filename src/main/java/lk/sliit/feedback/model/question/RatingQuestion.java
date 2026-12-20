package lk.sliit.feedback.model.question;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import java.util.ArrayList;
import java.util.List;

/**
 * 1-5 Rating Question (Part A Likert Scale questions in SLIIT Feedback form).
 */
@Entity
@DiscriminatorValue("RATING")
public class RatingQuestion extends Question {

    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> optionLabels = new ArrayList<>();

    public RatingQuestion() {
        super();
    }

    public RatingQuestion(String questionText, String section, int orderNum, boolean mandatory, List<String> optionLabels) {
        super(questionText, section, orderNum, mandatory);
        if (optionLabels != null) {
            this.optionLabels = new ArrayList<>(optionLabels);
        }
    }

    @Override
    public QuestionType getType() {
        return QuestionType.RATING;
    }

    @Override
    public boolean isValidAnswer(String answer) {
        if (answer == null || answer.trim().isEmpty()) {
            return !isMandatory();
        }
        try {
            int val = Integer.parseInt(answer.trim());
            return val >= 1 && val <= 5;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    @Override
    public double calculateNumericScore(String answer) {
        if (answer == null || answer.trim().isEmpty()) {
            return 0.0;
        }
        try {
            int val = Integer.parseInt(answer.trim());
            // In SLIIT form, 1 is best (e.g. Strongly agree / Explains concepts and relates...)
            // To compute a conventional 5-point score where 5 is high: (6 - val) or direct rating 1..5
            // When calculating score: 1 -> 5, 2 -> 4, 3 -> 3, 4 -> 2, 5 -> 1
            return (val >= 1 && val <= 5) ? (6.0 - val) : 0.0;
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    public List<String> getOptionLabels() {
        return optionLabels;
    }

    public void setOptionLabels(List<String> optionLabels) {
        this.optionLabels = optionLabels;
    }
}
