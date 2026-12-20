package lk.sliit.feedback.model.question;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import java.util.ArrayList;
import java.util.List;

/**
 * Multiple Choice Question (e.g. Attendance percentages, Expected Grade, Workload).
 */
@Entity
@DiscriminatorValue("MULTIPLE_CHOICE")
public class MultipleChoiceQuestion extends Question {

    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> choices = new ArrayList<>();

    public MultipleChoiceQuestion() {
        super();
    }

    public MultipleChoiceQuestion(String questionText, String section, int orderNum, boolean mandatory, List<String> choices) {
        super(questionText, section, orderNum, mandatory);
        if (choices != null) {
            this.choices = new ArrayList<>(choices);
        }
    }

    @Override
    public QuestionType getType() {
        return QuestionType.MULTIPLE_CHOICE;
    }

    @Override
    public boolean isValidAnswer(String answer) {
        if (answer == null || answer.trim().isEmpty()) {
            return !isMandatory();
        }
        return choices.contains(answer.trim());
    }

    @Override
    public double calculateNumericScore(String answer) {
        return 0.0; // Categorical, does not contribute to numeric score
    }

    public List<String> getChoices() {
        return choices;
    }

    public void setChoices(List<String> choices) {
        this.choices = choices;
    }
}
