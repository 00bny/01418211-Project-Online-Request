package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class Student extends User {
    private String id;
    private UUID facultyUuid;
    private UUID departmentUuid;
    private String email;
    private UUID advisorUuid;

    public Student(String username, String password, String name, LocalDateTime date, String status, String profile, String role, UUID uuid, String id, UUID facultyUuid, UUID departmentUuid, String email, UUID advisorUuid) {
        super(username, password, name, date, status, profile, role, uuid);
        this.id = id;
        this.facultyUuid = facultyUuid;
        this.departmentUuid = departmentUuid;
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

    public UUID getFacultyUuid() {
        return facultyUuid;
    }

    public UUID getDepartmentUuid() {
        return departmentUuid;
    }

    public String getEmail() {
        return email;
    }

    public UUID getAdvisorUuid() {
        return advisorUuid;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setFacultyUuid(UUID facultyUuid) {
        this.facultyUuid = facultyUuid;
    }

    public void setDepartmentUuid(UUID departmentUuid) {
        this.departmentUuid = departmentUuid;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAdvisorUuid(UUID advisorUuid) {
        this.advisorUuid = advisorUuid;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", facultyUuid=" + facultyUuid +
                ", departmentUuid=" + departmentUuid +
                ", email='" + email + '\'' +
                ", advisorUuid=" + advisorUuid +
                '}';
    }
}