package lk.sliit.feedback.repository;

import lk.sliit.feedback.model.FeedbackResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedbackResponseRepository extends JpaRepository<FeedbackResponse, Long> {
    List<FeedbackResponse> findBySessionId(Long sessionId);
    long countBySessionId(Long sessionId);
}
