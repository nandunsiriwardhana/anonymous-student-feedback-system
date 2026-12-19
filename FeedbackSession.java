package lk.sliit.feedback.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Feedback Session Entity.
 * Ties together a Module, Lecturer in Charge (LIC), and Semester period.
 */
@Entity
@Table(name = "feedback_sessions")
public class FeedbackSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "module_id")
    private Module module;

    @ManyToOne(optional = false)
    @JoinColumn(name = "lecturer_id")
    private LecturerInCharge lecturer;

    @Column(nullable = false)
    private String semester; // e.g. "2026 Semester 1"

    private LocalDate startDate;
    private LocalDate endDate;

    private int enrolledStudents = 40; // For calculating response rate (FR12)

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SessionStatus status = SessionStatus.DRAFT;

    private int minimumResponseThreshold = 5; // FR15 configurable threshold

    public FeedbackSession() {
    }

    public FeedbackSession(Module module, LecturerInCharge lecturer, String semester,
                           LocalDate startDate, LocalDate endDate, int enrolledStudents) {
        this.module = module;
        this.lecturer = lecturer;
        this.semester = semester;
        this.startDate = startDate;
        this.endDate = endDate;
        this.enrolledStudents = enrolledStudents;
        this.status = SessionStatus.DRAFT;
    }

    public boolean isOpen() {
        if (status != SessionStatus.OPEN) {
            return false;
        }
        LocalDate today = LocalDate.now();
        if (startDate != null && today.isBefore(startDate)) {
            return false;
        }
        if (endDate != null && today.isAfter(endDate)) {
            return false;
        }
        return true;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Module getModule() {
        return module;
    }

    public void setModule(Module module) {
        this.module = module;
    }

    public LecturerInCharge getLecturer() {
        return lecturer;
    }

    public void setLecturer(LecturerInCharge lecturer) {
        this.lecturer = lecturer;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public int getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(int enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    public SessionStatus getStatus() {
        return status;
    }

    public void setStatus(SessionStatus status) {
        this.status = status;
    }

    public int getMinimumResponseThreshold() {
        return minimumResponseThreshold;
    }

    public void setMinimumResponseThreshold(int minimumResponseThreshold) {
        this.minimumResponseThreshold = minimumResponseThreshold;
    }
}
