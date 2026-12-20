package lk.sliit.feedback.repository;

import lk.sliit.feedback.model.AccessCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccessCodeRepository extends JpaRepository<AccessCode, Long> {
    Optional<AccessCode> findByCode(String code);
    List<AccessCode> findBySessionId(Long sessionId);
    long countBySessionIdAndUsed(Long sessionId, boolean used);
    long countBySessionId(Long sessionId);
}
