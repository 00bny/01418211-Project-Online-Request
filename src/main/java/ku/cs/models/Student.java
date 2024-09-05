package ku.cs.models;

public class Student extends User{
    private String id;
    private String faculty;
    private String department;
    private String email;
    private String advisorName;

    public Student(String name, String username, String password, String role, String id) {
        super(name, username, password, role);
        this.id = id;
        this.faculty = faculty;
        this.department = department;
        this.email = email;
    }

    public Student(String name, String id, String faculty, String department, String email, String advisorName) {
        super(name);
        this.id = id;
        this.faculty = faculty;
        this.department = department;
        this.email = email;
        this.advisorName = advisorName;
    }

    public boolean isId(String id) {
        return this.id.equals(id);
    }

    public String getId() {
        return id;
    }

    public boolean isFaculty(String faculty) { return this.faculty.equals(faculty); }

    public String getFaculty() {
        return faculty;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmail() {
        return email;
    }

    public String getAdvisorName() { return advisorName; }

    @Override
    public String toString() {
        return "{" +
                "id: '" + id + '\'' +
                ", faculty: " + faculty + '\'' +
                ", department: " + department + '\'' +
                ", email: " + email + '\'' +
                ", advisorname: " + advisorName + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj){
        if (obj instanceof Student) {
            Student s = (Student) obj;
            return id.equals(s.getId()) && this.faculty.equals(s.getName()) && this.department.equals(s.getDepartment()) && this.email.equals(s.getEmail()) && this.advisorName.equals(s.getAdvisorName());
        }
        return false;
    }
}
