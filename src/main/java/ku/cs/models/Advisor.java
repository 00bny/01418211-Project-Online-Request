package ku.cs.models;

import java.util.ArrayList;
import java.util.List;

public class Advisor extends User {
    private String faculty;
    private String department;
    private String email;

    public Advisor(String name, String username, String password, String role, String faculty, String department, String email) {
        super(name, username, password, role);
        this.faculty = faculty;
        this.department = department;
        this.email = email;
    }

    public String getFaculty() {
        return faculty;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmail() {
        return email;
    }

    List<Request> viewRequests = new ArrayList<>();
}
