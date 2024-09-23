package ku.cs.models;

public class Student extends User {
    private String id;
    private String faculty;
    private String department;
    private String email;
    private String advisorName;

    public Student(String name, String username, String password, String role, String id, String faculty, String department, String email, String advisorName) {
        super(name, username, password, role);
        this.id = id;
        this.faculty = faculty;
        this.department = department;
        this.email = email;
        this.advisorName = advisorName;
    }

    public boolean isId(String id) {
        return this.id.equals(id);
    }

    public boolean isUsername(String username) {
        return super.getUsername().equals(username);
    }

    public String getId() {
        return id;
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

    public String getAdvisorName() {
        return advisorName;
    }
}