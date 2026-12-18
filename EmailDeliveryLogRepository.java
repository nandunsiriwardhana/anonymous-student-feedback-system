package lk.sliit.feedback.repository;

import lk.sliit.feedback.model.EmailDeliveryLog;
import lk.sliit.feedback.model.EmailStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmailDeliveryLogRepository extends JpaRepository<EmailDeliveryLog, Long> {
    List<EmailDeliveryLog> findByStatus(EmailStatus status);
    List<EmailDeliveryLog> findByReportId(Long reportId);
}
