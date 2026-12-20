package lk.sliit.feedback.repository;

import lk.sliit.feedback.model.FeedbackSession;
import lk.sliit.feedback.model.SessionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedbackSessionRepository extends JpaRepository<FeedbackSession, Long> {
    List<FeedbackSession> findByStatus(SessionStatus status);
    List<FeedbackSession> findByLecturerId(Long lecturerId);
}
