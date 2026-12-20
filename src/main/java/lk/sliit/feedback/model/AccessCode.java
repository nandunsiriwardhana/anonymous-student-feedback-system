package lk.sliit.feedback.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Single-use Access Code for anonymous authentication (Section 8 Anonymity Design).
 * Note: Stored in a separate table with NO relationship or foreign key to student responses!
 */
@Entity
@Table(name = "access_codes", indexes = {
    @Index(name = "idx_code", columnList = "code", unique = true)
})
public class AccessCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long sessionId;

    @Column(nullable = false, unique = true, length = 32)
    private String code;

    @Column(nullable = false)
    private boolean used = false;

    private LocalDateTime usedAt;

    public AccessCode() {
    }

    public AccessCode(Long sessionId, String code) {
        this.sessionId = sessionId;
        this.code = code;
        this.used = false;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public boolean isUsed() {
        return used;
    }

    public void setUsed(boolean used) {
        this.used = used;
    }

    public LocalDateTime getUsedAt() {
        return usedAt;
    }

    public void setUsedAt(LocalDateTime usedAt) {
        this.usedAt = usedAt;
    }
}
