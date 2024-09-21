package ku.cs.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class Student extends User {
    private String id;
    private String facultyId;
    private String departmentId;
    private String email;
    private UUID advisorUuid;
    private Advisor advisor;

//    public Student(String name, String username, String password, String role, String id, String advisorName) {
//        super(name, username, password, role);
//        this.id = id;
//        this.faculty = faculty;
//        this.department = department;
//        this.email = email;
//        this.advisorName = advisorName;
//    }


    public Student(String username, String password, String name, LocalDateTime date, String status, String profile, String role, UUID uuid, String id, String facultyId, String departmentId, String email, UUID advisorUuid) {
        super(username, password, name, date, status, profile, role, uuid);
        this.id = id;
        this.facultyId = facultyId;
        this.departmentId = departmentId;
        this.email = email;
        this.advisorUuid = advisorUuid;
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

    public String getFacultyId() {
        return facultyId;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public String getEmail() {
        return email;
    }

    public UUID getAdvisorUuid() {
        return advisorUuid;
    }

    public Advisor getAdvisor() {
        return advisor;
    }
}