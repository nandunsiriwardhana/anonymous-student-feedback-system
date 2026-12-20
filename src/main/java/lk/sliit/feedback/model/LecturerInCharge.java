package lk.sliit.feedback.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/**
 * Lecturer In Charge (LIC) entity.
 * Has read-only access to their own approved reports, and receives approved reports via email.
 */
@Entity
@DiscriminatorValue("LIC")
public class LecturerInCharge extends User {

    private String department;

    public LecturerInCharge() {
        super();
    }

    public LecturerInCharge(String username, String passwordHash, String fullName, String email, String department) {
        super(username, passwordHash, fullName, email);
        this.department = department;
    }

    @Override
    public String getRoleName() {
        return "LIC";
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
