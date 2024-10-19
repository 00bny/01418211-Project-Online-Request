package ku.cs.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class DepartmentOfficer extends User {
    private UUID facultyUuid;
    private UUID departmentUuid;
    private String email;

    public DepartmentOfficer(String username, String password, String name, String date, String status, String profile, String role, UUID uuid, UUID facultyUuid, UUID departmentUuid, String email) {
        super(username, password, name, date, status, profile, role, uuid);
        this.facultyUuid = facultyUuid;
        this.departmentUuid = departmentUuid;
        this.email = email;
    }

    public UUID getFacultyUuid() { return facultyUuid; }

    public UUID getDepartmentUuid() { return departmentUuid; }

    public String getEmail() { return email; }

    public void setFacultyUuid(UUID facultyUuid) {
        this.facultyUuid = facultyUuid;
    }

    public void setDepartmentUuid(UUID departmentUuid) {
        this.departmentUuid = departmentUuid;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
