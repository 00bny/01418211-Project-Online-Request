package ku.cs.models;

import java.util.UUID;

public class Department {
    private UUID departmentUuid;
    private String departmentId;
    private String departmentName;
    private UUID facultyUuid;

    public Department(UUID departmentUuid, String departmentId, String departmentName, UUID facultyUuid) {
        this.departmentUuid = departmentUuid;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.facultyUuid = facultyUuid;
    }

    public boolean isUuid(UUID uuid) {
        return this.departmentUuid.equals(uuid);
    }


    public UUID getDepartmentUuid() {
        return departmentUuid;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public UUID getFacultyUuid() {
        return facultyUuid;
    }
}
