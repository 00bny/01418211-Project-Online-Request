package ku.cs.models;

import java.util.ArrayList;
import java.util.UUID;

public class DepartmentList {
    private ArrayList<Department> departments;

    public DepartmentList() {
        departments = new ArrayList<>();
    }

    public void addNewDepartment(UUID departmentUuid, String departmentId, String departmentName, UUID facultyUuid) {
        departmentId = departmentId.trim();
        departmentName = departmentName.trim();
        if (!departmentId.isEmpty() && !departmentName.isEmpty()) {
            Department exist = findDepartmentByUuid(departmentUuid);
            if (exist == null) {
                departments.add(new Department(departmentUuid, departmentId, departmentName, facultyUuid));
            }
        }
    }

    public Department findDepartmentByUuid(UUID departmentUuid) {
        for (Department department : departments) {
            if (department.isUuid(departmentUuid)) {
                return department;
            }
        }
        return null;
    }

    public Department findDepartmentByName(String name) {
        for (Department department : departments) {
            if (department.isDepartmentName(name)) {
                return department;
            }
        }
        return null;
    }

    public ArrayList<Department> getDepartments() {
        return departments;
    }
}
