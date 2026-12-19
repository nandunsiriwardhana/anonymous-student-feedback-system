package lk.sliit.feedback.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/**
 * Administrator role entity.
 * Can manage modules, lecturers, sessions, access codes, and view audit logs.
 */
@Entity
@DiscriminatorValue("ADMIN")
public class Administrator extends User {

    public Administrator() {
        super();
    }

    public Administrator(String username, String passwordHash, String fullName, String email) {
        super(username, passwordHash, fullName, email);
    }

    @Override
    public String getRoleName() {
        return "ADMIN";
    }
}
