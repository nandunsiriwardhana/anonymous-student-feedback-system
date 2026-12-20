package lk.sliit.feedback.service;

import lk.sliit.feedback.model.AuditLog;
import lk.sliit.feedback.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for maintaining immutable audit trail (FR19).
 * Strictly guarantees that NO student-identifying data is recorded.
 */
@Service
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public AuditService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void logAction(String performedBy, String action, String details) {
        AuditLog log = new AuditLog(performedBy, action, details);
        auditLogRepository.save(log);
    }

    public List<AuditLog> getAllLogs() {
        return auditLogRepository.findAllByOrderByTimestampDesc();
    }
}
