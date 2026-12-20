package lk.sliit.feedback.dto;

import java.util.ArrayList;
import java.util.List;

/**
 * Sentiment analysis tag and extracted keywords for free-text comments (FR13).
 */
public class CommentSentiment {

    private String commentText;
    private String sentiment; // "POSITIVE", "NEGATIVE", "NEUTRAL"
    private List<String> matchedKeywords = new ArrayList<>();

    public CommentSentiment() {
    }

    public CommentSentiment(String commentText, String sentiment, List<String> matchedKeywords) {
        this.commentText = commentText;
        this.sentiment = sentiment;
        this.matchedKeywords = matchedKeywords != null ? matchedKeywords : new ArrayList<>();
    }

    public String getCommentText() {
        return commentText;
    }

    public void setCommentText(String commentText) {
        this.commentText = commentText;
    }

    public String getSentiment() {
        return sentiment;
    }

    public void setSentiment(String sentiment) {
        this.sentiment = sentiment;
    }

    public List<String> getMatchedKeywords() {
        return matchedKeywords;
    }

    public void setMatchedKeywords(List<String> matchedKeywords) {
        this.matchedKeywords = matchedKeywords;
    }
}
