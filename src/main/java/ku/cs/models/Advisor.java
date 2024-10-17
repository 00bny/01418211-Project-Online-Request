package ku.cs.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class Advisor extends User {
    private String id;
    private UUID facultyUuid;
    private UUID departmentUuid;
    private String email;

    public Advisor(String username, String password, String name, String date, String status, String profile, String role, UUID uuid, String id, UUID facultyUuId, UUID departmentUuid, String email) {
        super(username, password, name, date, status, profile, role, uuid);
        this.id = id;
        this.facultyUuid = facultyUuId;
        this.departmentUuid = departmentUuid;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public UUID getFacultyUuid() {
        return facultyUuid;
    }

    public void setFacultyUuid(UUID facultyUuid) {
        this.facultyUuid = facultyUuid;
    }

    public UUID getDepartmentUuid() {
        return departmentUuid;
    }

    public void setDepartmentUuid(UUID departmentUuid) {
        this.departmentUuid = departmentUuid;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
