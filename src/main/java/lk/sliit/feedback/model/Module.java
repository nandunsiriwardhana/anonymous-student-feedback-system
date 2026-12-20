package lk.sliit.feedback.model;

import jakarta.persistence.*;

/**
 * Academic Course Module Entity.
 */
@Entity
@Table(name = "modules")
public class Module {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code; // e.g. "EC1022"

    @Column(nullable = false)
    private String name; // e.g. "Electrical Systems"

    private int credits; // e.g. 3

    private String department; // e.g. "Electrical and Electronics Engineering"

    public Module() {
    }

    public Module(String code, String name, int credits, String department) {
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.department = department;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
