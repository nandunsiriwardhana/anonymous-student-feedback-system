package lk.sliit.feedback.model.question;

import java.util.List;

/**
 * Design Pattern: Factory Pattern for Question Creation (Section 7.1 #3 & #4).
 * Decouples the creation logic of different question types.
 */
public class QuestionFactory {

    public static Question createQuestion(QuestionType type, String text, String section,
                                          int order, boolean mandatory, List<String> options) {
        switch (type) {
            case RATING:
                return new RatingQuestion(text, section, order, mandatory, options);
            case MULTIPLE_CHOICE:
                return new MultipleChoiceQuestion(text, section, order, mandatory, options);
            case YES_NO:
                return new YesNoQuestion(text, section, order, mandatory);
            case FREE_TEXT:
                return new TextQuestion(text, section, order, mandatory);
            default:
                throw new IllegalArgumentException("Unsupported question type: " + type);
        }
    }
}
