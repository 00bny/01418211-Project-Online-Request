package ku.cs.models;

import java.util.UUID;

public class Faculty {
    private UUID facultyUuid;
    private String facultyId;
    private String facultyName;
    private int numDepartments;

    public Faculty(UUID facultyUuid, String facultyId, String facultyName) {
        this.facultyUuid = facultyUuid;
        this.facultyId = facultyId;
        this.facultyName = facultyName;
    }

    public boolean isUuid(UUID uuid) {
        return this.facultyUuid.equals(uuid);
    }

    public boolean isFacultyName(String facultyName) {
        return this.facultyName.equals(facultyName);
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

    public void setFacultyUuid(UUID facultyUuid) {
        this.facultyUuid = facultyUuid;
    }

    public void setFacultyId(String facultyId) {
        this.facultyId = facultyId;
    }

    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
    }

    public int getNumDepartments() {
        return numDepartments;
    }

    public void setNumDepartments(int numDepartments) {
        this.numDepartments = numDepartments;
    }

}
