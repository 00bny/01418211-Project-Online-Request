package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class DepartmentOfficerList {
    private ArrayList<DepartmentOfficer> departmentOfficers;

    public DepartmentOfficerList() {
        departmentOfficers = new ArrayList<>();
    }

    public void addDepartmentOfficer(String username, String password, String name, String date, String status, String profile, String role, UUID uuid, UUID facultyUuid, UUID departmentUuid, String email) {
        username = username.trim();
        password = password.trim();
        name = name.trim();
        status = status.trim();
        profile = profile.trim();
        role = role.trim();
        email = email.trim();
        if(!username.isEmpty() && !password.isEmpty() && !name.isEmpty() && !status.isEmpty() && !profile.isEmpty() && !role.isEmpty() && !email.isEmpty()) {
            DepartmentOfficer exist = findDepartmentOfficerByUuid(uuid);
            if(exist == null) {
                departmentOfficers.add(new DepartmentOfficer(username, password, name, date, status, profile, role, uuid, facultyUuid, departmentUuid, email));
            }
        }

    }

    public void addNewDepartmentOfficerObject(DepartmentOfficer departmentOfficer) {
        if(!departmentOfficers.contains(departmentOfficer) && departmentOfficer != null) {
            departmentOfficers.add(departmentOfficer);
        }
    }

    public DepartmentOfficer findDepartmentOfficerByUuid(UUID uuid) {
        for (DepartmentOfficer departmentOfficer : departmentOfficers) {
            if (departmentOfficer.isUuid(uuid)) {
                return departmentOfficer;
            }
        }
        return null;
    }

    public ArrayList<DepartmentOfficer> getDepartmentOfficers() {
        return departmentOfficers;
    }
}
