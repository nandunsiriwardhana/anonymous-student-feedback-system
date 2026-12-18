package lk.sliit.feedback.repository;

import lk.sliit.feedback.model.Report;
import lk.sliit.feedback.model.ReportStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
    Optional<Report> findBySessionId(Long sessionId);
    List<Report> findByStatus(ReportStatus status);
    List<Report> findByLecturerEmail(String lecturerEmail);
}
