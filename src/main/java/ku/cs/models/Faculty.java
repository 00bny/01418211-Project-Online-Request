package ku.cs.models;

import java.util.UUID;

public class Faculty {
    private UUID facultyUuid;
    private String facultyId;
    private String facultyName;

    public Faculty(UUID facultyUuid, String facultyId, String facultyName) {
        this.facultyUuid = facultyUuid;
        this.facultyId = facultyId;
        this.facultyName = facultyName;
    }

    public boolean isUuid(UUID uuid) {
        return this.facultyUuid.equals(uuid);
    }


    public UUID getFacultyUuid() {
        return facultyUuid;
    }

    public String getFacultyId() {
        return facultyId;
    }

    public String getFacultyName() {
        return facultyName;
    }
}
