package ku.cs.models;

public class DepartmentOfficer extends User {
    private String faculty;
    private String department;
    private String email;

    public DepartmentOfficer(String name, String username, String password, String role, String faculty, String department, String email) {
        super(name, username, password, role);
        this.faculty = faculty;
        this.department = department;
        this.email = email;
    }

    public String getFaculty() { return faculty; }

    public String getDepartment() { return department; }

    public String getEmail() { return email; }

}
