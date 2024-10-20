package ku.cs.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class FacultyOfficer extends User {
    private UUID facultyUuid;
    private String email;

    public FacultyOfficer(String username, String password, String name, String date, String status, String profile, String role, UUID uuid, UUID facultyUuid, String email) {
        super(username, password, name, date, status, profile, role, uuid);
        this.facultyUuid = facultyUuid;
        this.email = email;
    }

    public UUID getFacultyUuid() { return facultyUuid; }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFacultyUuid(UUID facultyUuid) {
        this.facultyUuid = facultyUuid;
    }
}
