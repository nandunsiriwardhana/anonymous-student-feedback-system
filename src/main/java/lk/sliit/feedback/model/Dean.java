package lk.sliit.feedback.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/**
 * Dean role entity.
 * Reviews pending reports and approves or rejects with comments.
 */
@Entity
@DiscriminatorValue("DEAN")
public class Dean extends User {

    private String faculty;

    public Dean() {
        super();
    }

    public Dean(String username, String passwordHash, String fullName, String email, String faculty) {
        super(username, passwordHash, fullName, email);
        this.faculty = faculty;
    }

    @Override
    public String getRoleName() {
        return "DEAN";
    }

    public String getFaculty() {
        return faculty;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }
}
